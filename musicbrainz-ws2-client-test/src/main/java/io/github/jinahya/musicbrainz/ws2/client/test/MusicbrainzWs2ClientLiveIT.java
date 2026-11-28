package io.github.jinahya.musicbrainz.ws2.client.test;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2Client;
import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2Paging;
import io.github.jinahya.musicbrainz.ws2.client.configuration.DefaultMusicbrainzWs2ClientConfiguration;
import io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration tests of a transport against the live MusicBrainz service. A transport's {@code *IT} extends this class
 * and implements {@link #newClient(MusicbrainzWs2ClientConfiguration)}. Run with {@code mvn verify -Plive}.
 *
 * <p>The {@code User-Agent} contact is taken from the {@value #CONTACT_PROPERTY} system property, if set.
 *
 * <p>MusicBrainz refuses requests with {@code 503} when it is busy or throttling; the client retries them, as
 * {@link MusicbrainzWs2ClientConfiguration#getMaxRetries() configured}; here, up to 5 times from 2 seconds.
 */
public abstract class MusicbrainzWs2ClientLiveIT {

    /**
     * Creates a new instance; for subclasses.
     */
    protected MusicbrainzWs2ClientLiveIT() {
        super();
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * The name of the system property for the contact in the {@code User-Agent}, which is {@value}.
     */
    public static final String CONTACT_PROPERTY = "musicbrainz.contact";

    /**
     * The MBID of the artist Nirvana (the US grunge band).
     */
    protected static final String NIRVANA_MBID = "5b11f4ce-a62d-471e-81fc-a69a8278c7da";


    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Creates a new client, of the transport under test, with the specified configuration.
     *
     * @param configuration the configuration, pointing to the live service.
     * @return a new client.
     */
    protected abstract MusicbrainzWs2Client newClient(MusicbrainzWs2ClientConfiguration configuration);

    /**
     * Returns the configuration for the live service.
     *
     * @return the configuration for the live service.
     */
    protected MusicbrainzWs2ClientConfiguration configuration() {
        return DefaultMusicbrainzWs2ClientConfiguration.builder()
                .applicationName("musicbrainz-ws2-client-it")
                .applicationVersion("0.0.1-SNAPSHOT")
                .applicationContact(System.getProperty(CONTACT_PROPERTY, "test"))
                .connectTimeout(Duration.ofSeconds(10L))
                .readTimeout(Duration.ofSeconds(30L))
                .responseTimeout(Duration.ofSeconds(30L))
                .maxRetries(5)
                .retryBackoff(Duration.ofSeconds(2L))
                .build();
    }

    @BeforeEach
    void createClient() {
        client = newClient(configuration());
    }

    // ---------------------------------------------------------------------------------------------------------- search

    @Test
    void searchArtists__firstPage() throws Exception {
        final var list = client.searchArtists("nirvana", MusicbrainzWs2Paging.first(5));
        assertEquals(0, list.getOffset().intValue());
        assertTrue(list.getCount().intValue() >= list.getArtist().size());
        assertFalse(list.getArtist().isEmpty());
        assertTrue(list.getArtist().stream().anyMatch(a -> NIRVANA_MBID.equals(a.getId())),
                   "no Nirvana (" + NIRVANA_MBID + ") on the first page");
    }

    @Test
    void searchArtists__secondPage() throws Exception {
        final var paging = MusicbrainzWs2Paging.first(5).next();
        final var list = client.searchArtists("nirvana", paging);
        assertEquals(5, list.getOffset().intValue());
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * The client under test, created before each test.
     */
    protected MusicbrainzWs2Client client;
}
