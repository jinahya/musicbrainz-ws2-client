package io.github.jinahya.musicbrainz.ws2.client.test;

import com.sun.net.httpserver.HttpServer;
import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2Client;
import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2Paging;
import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2ResponseException;
import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2SearchClient;
import io.github.jinahya.musicbrainz.ws2.client.configuration.DefaultMusicbrainzWs2ClientConfiguration;
import io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Contract tests of a transport, run against a local HTTP server. A transport's test extends this class and
 * implements {@link #newClient(MusicbrainzWs2ClientConfiguration)}.
 *
 * <pre>{@code
 * class MyClientContractTest extends MusicbrainzWs2ClientContractTest {
 *     @Override
 *     protected MusicbrainzWs2Client newClient(MusicbrainzWs2ClientConfiguration configuration) {
 *         return new MyClient(configuration);
 *     }
 * }
 * }</pre>
 */
public abstract class MusicbrainzWs2ClientContractTest {

    /**
     * Creates a new instance; for subclasses.
     */
    protected MusicbrainzWs2ClientContractTest() {
        super();
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * A request the local server received.
     *
     * @param uri       the request URI, i.e. the path and the query, as sent.
     * @param userAgent the {@code User-Agent} header.
     * @param accept    the {@code Accept} header.
     */
    protected record RecordedRequest(String uri, String userAgent, String accept) {
    }

    /**
     * Reads the specified resource of this kit, e.g. {@code search-artist-nirvana.xml}.
     *
     * @param name the name of the resource, relative to this class.
     * @return the bytes of the resource.
     */
    protected static byte[] resource(final String name) {
        try (var stream = MusicbrainzWs2ClientContractTest.class.getResourceAsStream(name)) {
            return Objects.requireNonNull(stream, () -> "no resource: " + name).readAllBytes();
        } catch (final IOException ioe) {
            throw new UncheckedIOException(ioe);
        }
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Creates a new client, of the transport under test, with the specified configuration.
     *
     * @param configuration the configuration, pointing to the local server.
     * @return a new client.
     */
    protected abstract MusicbrainzWs2Client newClient(MusicbrainzWs2ClientConfiguration configuration);

    // --------------------------------------------------------------------------------------------------------- fixture

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/ws/2/", exchange -> {
            final var headers = exchange.getRequestHeaders();
            requests.add(new RecordedRequest(exchange.getRequestURI().toString(),
                                             headers.getFirst("User-Agent"), headers.getFirst("Accept")));
            final var queued = queuedResponses.poll();
            final var response = queued != null
                                 ? queued
                                 : new QueuedResponse(responseStatus, responseContentType, responseBody);
            exchange.getResponseHeaders().set("Content-Type", response.contentType());
            final var body = response.body();
            exchange.sendResponseHeaders(response.status(), body.length == 0 ? -1 : body.length);
            try (var out = exchange.getResponseBody()) {
                out.write(body);
            }
        });
        server.start();
    }

    @AfterEach
    void stopServer() {
        server.stop(0);
    }

    /**
     * Sets the response the local server sends to every request.
     *
     * @param status      the status code.
     * @param contentType the {@code Content-Type}.
     * @param body        the body.
     */
    protected void respond(final int status, final String contentType, final byte[] body) {
        responseStatus = status;
        responseContentType = Objects.requireNonNull(contentType, "contentType is null");
        responseBody = Objects.requireNonNull(body, "body is null");
    }

    /**
     * Queues a response the local server sends to the next request, before falling back to the one set with
     * {@link #respond(int, String, byte[])}.
     *
     * @param status      the status code.
     * @param contentType the {@code Content-Type}.
     * @param body        the body.
     */
    protected void respondOnce(final int status, final String contentType, final byte[] body) {
        queuedResponses.add(new QueuedResponse(status, Objects.requireNonNull(contentType, "contentType is null"),
                                               Objects.requireNonNull(body, "body is null")));
    }

    /**
     * Returns a configuration pointing to the local server, with no request interval and no retry backoff.
     *
     * @return a configuration pointing to the local server.
     */
    protected MusicbrainzWs2ClientConfiguration configuration() {
        return DefaultMusicbrainzWs2ClientConfiguration.builder()
                .baseUri(URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/ws/2/"))
                .applicationName("App")
                .applicationVersion("1.0")
                .applicationContact("contact")
                .requestInterval(Duration.ZERO)
                .retryBackoff(Duration.ZERO)
                .build();
    }

    /**
     * Returns the requests the local server received, in order.
     *
     * @return the requests the local server received.
     */
    protected List<RecordedRequest> requests() {
        return requests;
    }

    // ---------------------------------------------------------------------------------------------------------- search

    @Test
    void searchArtists__requestAndResponse() throws IOException {
        respond(200, "application/xml; charset=UTF-8", resource("search-artist-nirvana.xml"));

        final var list = newClient(configuration())
                .searchArtists("artist:nirvana AND country:US", MusicbrainzWs2Paging.of(5, 10L));

        assertEquals(1, requests.size());
        final var request = requests.get(0);
        assertEquals("/ws/2/artist?query=artist%3Anirvana%20AND%20country%3AUS&limit=5&offset=10", request.uri());
        assertEquals("App/1.0 ( contact )", request.userAgent());
        assertEquals("application/xml", request.accept());

        assertEquals(95, list.getCount().intValue());
        assertEquals(0, list.getOffset().intValue());
        assertEquals(5, list.getArtist().size());
        final var first = list.getArtist().get(0);
        assertEquals("5b11f4ce-a62d-471e-81fc-a69a8278c7da", first.getId());
        assertEquals("Nirvana", first.getName());
        assertEquals(100, first.getScore());
    }

    @Test
    void search__nullPaging__noLimitNorOffset() throws IOException {
        respond(200, "application/xml", resource("search-artist-nirvana.xml"));
        newClient(configuration()).search(MusicbrainzWs2SearchClient.SearchResource.RELEASE_GROUP, "nevermind", null);
        assertEquals("/ws/2/release-group?query=nevermind", requests.get(0).uri());
    }

    @Test
    void search__503__throwsWithBody() {
        final var body = "{\"error\": \"The MusicBrainz web server is currently busy. Please try again later.\"}";
        respond(503, "application/json", body.getBytes(StandardCharsets.UTF_8));
        final var e = assertThrows(MusicbrainzWs2ResponseException.class,
                                   () -> newClient(configuration()).searchArtists("nirvana", null));
        assertEquals(503, e.getStatusCode());
        assertTrue(e.isServiceUnavailable());
        assertEquals("application/json", e.getContentType());
        assertEquals(body, e.getBody());
        assertEquals(1 + MusicbrainzWs2ClientConfiguration.DEFAULT_MAX_RETRIES, requests.size());
    }

    @Test
    void search__503ThenOk__retried() throws IOException {
        respondOnce(503, "application/json", "{\"error\": \"busy\"}".getBytes(StandardCharsets.UTF_8));
        respond(200, "application/xml", resource("search-artist-nirvana.xml"));
        final var list = newClient(configuration()).searchArtists("nirvana", null);
        assertEquals(2, requests.size());
        assertEquals(95, list.getCount().intValue());
    }

    @Test
    void search__404__notRetried() {
        respond(404, "text/plain", "not found".getBytes(StandardCharsets.UTF_8));
        assertThrows(MusicbrainzWs2ResponseException.class,
                     () -> newClient(configuration()).searchArtists("nirvana", null));
        assertEquals(1, requests.size());
    }

    @Test
    void search__404WithoutBody__throwsWithEmptyBody() {
        respond(404, "text/plain", new byte[0]);
        final var e = assertThrows(MusicbrainzWs2ResponseException.class,
                                   () -> newClient(configuration()).searchArtists("nirvana", null));
        assertEquals(404, e.getStatusCode());
        assertEquals("", e.getBody());
    }

    @Test
    void search__blankQuery__throwsWithoutRequest() {
        final var client = newClient(configuration());
        assertThrows(IllegalArgumentException.class, () -> client.searchArtists(" ", null));
        assertTrue(requests.isEmpty());
    }

    // -----------------------------------------------------------------------------------------------------------------

    private HttpServer server;

    private final List<RecordedRequest> requests = new CopyOnWriteArrayList<>();

    private record QueuedResponse(int status, String contentType, byte[] body) {
    }

    private final Queue<QueuedResponse> queuedResponses = new ConcurrentLinkedQueue<>();

    private volatile int responseStatus = 200;

    private volatile String responseContentType = "application/xml";

    private volatile byte[] responseBody = new byte[0];
}
