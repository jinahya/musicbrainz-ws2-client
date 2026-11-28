package io.github.jinahya.musicbrainz.ws2.client.configuration;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DefaultMusicbrainzWs2ClientConfigurationTest {

    private static DefaultMusicbrainzWs2ClientConfiguration.Builder valid() {
        return DefaultMusicbrainzWs2ClientConfiguration.builder()
                .applicationName("MyTagger")
                .applicationVersion("1.2.0")
                .applicationContact("https://example.com/mytagger");
    }

    @Test
    void build__defaults() {
        final var configuration = valid().build();
        assertEquals(URI.create(MusicbrainzWs2ClientConfiguration.DEFAULT_BASE_URI), configuration.getBaseUri());
        assertEquals(MusicbrainzWs2ClientConfiguration.DEFAULT_REQUEST_INTERVAL, configuration.getRequestInterval());
        assertEquals("MyTagger/1.2.0 ( https://example.com/mytagger )", configuration.getUserAgent());
        assertEquals(MusicbrainzWs2ClientConfiguration.DEFAULT_MAX_RETRIES, configuration.getMaxRetries());
        assertEquals(MusicbrainzWs2ClientConfiguration.DEFAULT_RETRY_BACKOFF, configuration.getRetryBackoff());
        assertNull(configuration.getConnectTimeout());
        assertNull(configuration.getReadTimeout());
        assertNull(configuration.getResponseTimeout());
        assertEquals(configuration, valid().build());
        assertEquals(configuration.hashCode(), valid().build().hashCode());
    }

    @Test
    void build__missingOrBlankApplication__throws() {
        assertThrows(NullPointerException.class, () -> valid().applicationName(null).build());
        assertThrows(IllegalArgumentException.class, () -> valid().applicationVersion(" ").build());
        assertThrows(NullPointerException.class,
                     () -> DefaultMusicbrainzWs2ClientConfiguration.builder().build());
    }

    @Test
    void build__baseUriWithoutTrailingSlash__appended() {
        final var configuration = valid().baseUri(URI.create("http://localhost:5000/ws/2")).build();
        assertEquals(URI.create("http://localhost:5000/ws/2/"), configuration.getBaseUri());
        assertEquals(URI.create("http://localhost:5000/ws/2/artist"), configuration.getBaseUri().resolve("artist"));
    }

    @Test
    void build__relativeBaseUri__throws() {
        assertThrows(IllegalArgumentException.class, () -> valid().baseUri(URI.create("/ws/2/")).build());
    }

    @Test
    void build__invalidDurations__throws() {
        assertThrows(IllegalArgumentException.class, () -> valid().requestInterval(Duration.ofMillis(-1L)).build());
        assertThrows(NullPointerException.class, () -> valid().requestInterval(null).build());
        assertThrows(IllegalArgumentException.class, () -> valid().connectTimeout(Duration.ZERO).build());
        assertThrows(IllegalArgumentException.class, () -> valid().readTimeout(Duration.ofSeconds(-1L)).build());
        assertEquals(Duration.ZERO, valid().requestInterval(Duration.ZERO).build().getRequestInterval());
        assertThrows(IllegalArgumentException.class, () -> valid().maxRetries(-1).build());
        assertThrows(IllegalArgumentException.class, () -> valid().retryBackoff(Duration.ofMillis(-1L)).build());
        assertThrows(NullPointerException.class, () -> valid().retryBackoff(null).build());
        assertEquals(0, valid().maxRetries(0).build().getMaxRetries());
    }
}
