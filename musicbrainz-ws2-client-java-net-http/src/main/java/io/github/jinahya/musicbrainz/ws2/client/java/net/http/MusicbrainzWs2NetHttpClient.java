package io.github.jinahya.musicbrainz.ws2.client.java.net.http;

import io.github.jinahya.musicbrainz.ws2.client.AbstractMusicbrainzWs2Client;
import io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Objects;

/**
 * A client on {@link HttpClient java.net.http.HttpClient}.
 *
 * <p>{@link MusicbrainzWs2ClientConfiguration#getConnectTimeout() The connect timeout} applies to the
 * {@link HttpClient} this class creates, and {@link MusicbrainzWs2ClientConfiguration#getResponseTimeout() the response
 * timeout} to each request. {@link MusicbrainzWs2ClientConfiguration#getReadTimeout() The read timeout} is ignored;
 * {@link HttpClient} has no such setting.
 */
public class MusicbrainzWs2NetHttpClient extends AbstractMusicbrainzWs2Client {

    // ---------------------------------------------------------------------------------------------------- CONSTRUCTORS

    /**
     * Creates a new instance with the specified configuration, and a new {@link HttpClient} configured from it.
     *
     * @param configuration the configuration.
     */
    public MusicbrainzWs2NetHttpClient(final MusicbrainzWs2ClientConfiguration configuration) {
        this(configuration, newHttpClient(configuration));
    }

    /**
     * Creates a new instance with the specified configuration and HTTP client.
     *
     * @param configuration the configuration.
     * @param httpClient    the HTTP client.
     */
    public MusicbrainzWs2NetHttpClient(final MusicbrainzWs2ClientConfiguration configuration,
                                       final HttpClient httpClient) {
        super(configuration);
        this.httpClient = Objects.requireNonNull(httpClient, "httpClient is null");
    }

    private static HttpClient newHttpClient(final MusicbrainzWs2ClientConfiguration configuration) {
        final var builder = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL);
        final var connectTimeout = Objects.requireNonNull(configuration, "configuration is null").getConnectTimeout();
        if (connectTimeout != null) {
            builder.connectTimeout(connectTimeout);
        }
        return builder.build();
    }

    // -----------------------------------------------------------------------------------------------------------------

    @Override
    protected Response execute(final URI uri, final String userAgent) throws IOException {
        final var builder = HttpRequest.newBuilder(uri)
                .GET()
                .header("User-Agent", userAgent)
                .header("Accept", ACCEPT);
        final var responseTimeout = configuration.getResponseTimeout();
        if (responseTimeout != null) {
            builder.timeout(responseTimeout);
        }
        final HttpResponse<byte[]> response;
        try {
            response = httpClient.send(builder.build(), HttpResponse.BodyHandlers.ofByteArray());
        } catch (final InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted while executing " + uri);
        }
        return new Response(
                response.statusCode(),
                response.headers().firstValue("Content-Type").orElse(null),
                response.body()
        );
    }

    // -----------------------------------------------------------------------------------------------------------------

    private final HttpClient httpClient;
}
