package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.configuration.DefaultMusicbrainzWs2ClientConfiguration;
import io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AbstractMusicbrainzWs2ClientTest {

    private static final MusicbrainzWs2ClientConfiguration CONFIGURATION =
            DefaultMusicbrainzWs2ClientConfiguration.builder()
                    .applicationName("App")
                    .applicationVersion("1.0")
                    .applicationContact("contact")
                    .requestInterval(Duration.ZERO)
                    .retryBackoff(Duration.ZERO)
                    .build();

    /**
     * A transport which records requests and returns a canned response.
     */
    private static final class FakeClient extends AbstractMusicbrainzWs2Client {

        FakeClient(final Response response) {
            super(CONFIGURATION);
            this.response = response;
        }

        @Override
        protected Response execute(final URI uri, final String userAgent) {
            uris.add(uri);
            userAgents.add(userAgent);
            return response;
        }

        private final Response response;

        final List<URI> uris = new ArrayList<>();

        final List<String> userAgents = new ArrayList<>();
    }

    private static byte[] resource(final String name) throws IOException {
        try (var stream = AbstractMusicbrainzWs2ClientTest.class.getResourceAsStream(name)) {
            return Objects.requireNonNull(stream, "no resource: " + name).readAllBytes();
        }
    }

    @Test
    void searchArtists__requestAndUnmarshal() throws IOException {
        final var client = new FakeClient(new AbstractMusicbrainzWs2Client.Response(
                200, "application/xml", resource("search-artist-nirvana.xml")));

        final var list = client.searchArtists("artist:nirvana AND country:US", MusicbrainzWs2Paging.of(5, 10L));

        assertEquals(
                URI.create("https://musicbrainz.org/ws/2/artist"
                           + "?query=artist%3Anirvana%20AND%20country%3AUS&limit=5&offset=10"),
                client.uris.get(0));
        assertEquals("App/1.0 ( contact )", client.userAgents.get(0));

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
        final var client = new FakeClient(new AbstractMusicbrainzWs2Client.Response(
                200, "application/xml", resource("search-artist-nirvana.xml")));
        client.search(MusicbrainzWs2SearchClient.SearchResource.RELEASE_GROUP, "nevermind", null);
        assertEquals(URI.create("https://musicbrainz.org/ws/2/release-group?query=nevermind"), client.uris.get(0));
    }

    @Test
    void search__503__throwsWithBody() {
        final var body = "{\"error\": \"The MusicBrainz web server is currently busy. Please try again later.\"}";
        final var client = new FakeClient(new AbstractMusicbrainzWs2Client.Response(
                503, "application/json", body.getBytes(StandardCharsets.UTF_8)));
        final var e = assertThrows(MusicbrainzWs2ResponseException.class,
                                   () -> client.searchArtists("nirvana", null));
        assertTrue(e.isServiceUnavailable());
        assertEquals("application/json", e.getContentType());
        assertEquals(body, e.getBody());
        assertEquals(1 + MusicbrainzWs2ClientConfiguration.DEFAULT_MAX_RETRIES, client.uris.size());
    }

    @Test
    void search__blankQuery__throws() {
        final var client = new FakeClient(null);
        assertThrows(IllegalArgumentException.class, () -> client.searchArtists(" ", null));
        assertTrue(client.uris.isEmpty());
    }
}
