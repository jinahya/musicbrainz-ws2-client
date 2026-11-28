package io.github.jinahya.musicbrainz.ws2.client.configuration;

import java.net.URI;
import java.time.Duration;

/**
 * Configuration of a MusicBrainz Web Service v2 client.
 *
 * <p>Only the application identity is required; everything else has a default that follows the
 * <a href="https://musicbrainz.org/doc/MusicBrainz_API/Rate_Limiting">MusicBrainz rate-limiting rules</a>.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API">MusicBrainz API</a>
 */
public interface MusicbrainzWs2ClientConfiguration {

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * The default base URI of the web service, which is {@value}.
     */
    String DEFAULT_BASE_URI = "https://musicbrainz.org/ws/2/";

    /**
     * The default minimum interval between two consecutive requests; MusicBrainz allows one request per second per
     * IP address.
     */
    Duration DEFAULT_REQUEST_INTERVAL = Duration.ofSeconds(1L);

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Returns the base URI of the web service. The default implementation returns {@link #DEFAULT_BASE_URI}.
     *
     * @return the base URI; never {@code null}.
     */
    default URI getBaseUri() {
        return URI.create(DEFAULT_BASE_URI);
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Returns the name of the application using this client, e.g. {@code MyAwesomeTagger}.
     *
     * @return the application name; never {@code null} nor blank.
     */
    String getApplicationName();

    /**
     * Returns the version of the application using this client, e.g. {@code 1.2.0}.
     *
     * @return the application version; never {@code null} nor blank.
     */
    String getApplicationVersion();

    /**
     * Returns contact information for the application, e.g. a URL or an email address.
     *
     * @return the contact information; never {@code null} nor blank.
     */
    String getApplicationContact();

    /**
     * Returns the value of the {@code User-Agent} header sent with every request. The default implementation
     * formats {@link #getApplicationName() name}, {@link #getApplicationVersion() version}, and
     * {@link #getApplicationContact() contact} as {@code Name/Version ( Contact )}, the form MusicBrainz asks for.
     *
     * @return the {@code User-Agent} value; never {@code null} nor blank.
     */
    default String getUserAgent() {
        return getApplicationName() + '/' + getApplicationVersion() + " ( " + getApplicationContact() + " )";
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Returns the minimum interval between two consecutive requests. The default implementation returns
     * {@link #DEFAULT_REQUEST_INTERVAL}.
     *
     * @return the minimum interval between requests; never {@code null} nor negative.
     */
    default Duration getRequestInterval() {
        return DEFAULT_REQUEST_INTERVAL;
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Returns the timeout for establishing a connection. The default implementation returns {@code null}.
     *
     * @return the connect timeout; {@code null} for the transport's default.
     */
    default Duration getConnectTimeout() {
        return null;
    }

    /**
     * Returns the timeout for reading from an established connection. The default implementation returns
     * {@code null}.
     *
     * @return the read timeout; {@code null} for the transport's default.
     */
    default Duration getReadTimeout() {
        return null;
    }

    /**
     * Returns the timeout for a whole request/response exchange. The default implementation returns {@code null}.
     *
     * @return the response timeout; {@code null} for the transport's default.
     */
    default Duration getResponseTimeout() {
        return null;
    }
}
