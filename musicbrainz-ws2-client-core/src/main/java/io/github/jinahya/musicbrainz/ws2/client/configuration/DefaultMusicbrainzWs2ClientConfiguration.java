package io.github.jinahya.musicbrainz.ws2.client.configuration;

import java.net.URI;
import java.time.Duration;
import java.util.Objects;

/**
 * An immutable implementation of {@link MusicbrainzWs2ClientConfiguration}, created with a {@link Builder}.
 *
 * <pre>{@code
 * var configuration = DefaultMusicbrainzWs2ClientConfiguration.builder()
 *         .applicationName("MyTagger")
 *         .applicationVersion("1.2.0")
 *         .applicationContact("https://example.com/mytagger")
 *         .connectTimeout(Duration.ofSeconds(5L))
 *         .build();
 * }</pre>
 */
public final class DefaultMusicbrainzWs2ClientConfiguration implements MusicbrainzWs2ClientConfiguration {

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * A builder of {@link DefaultMusicbrainzWs2ClientConfiguration}. {@link #applicationName(String) The name},
     * {@link #applicationVersion(String) version}, and {@link #applicationContact(String) contact} of the application
     * are required; everything else defaults as {@link MusicbrainzWs2ClientConfiguration} does.
     */
    public static final class Builder {

        private Builder() {
            super();
        }

        /**
         * Builds a configuration from the current state of this builder.
         *
         * @return a new configuration.
         * @throws NullPointerException     if the name, version, or contact of the application is not set.
         * @throws IllegalArgumentException if any value is invalid.
         */
        public DefaultMusicbrainzWs2ClientConfiguration build() {
            return new DefaultMusicbrainzWs2ClientConfiguration(this);
        }

        /**
         * Sets the base URI; a trailing {@code /} is appended if missing.
         *
         * @param baseUri the base URI; must be absolute.
         * @return this builder.
         */
        public Builder baseUri(final URI baseUri) {
            this.baseUri = baseUri;
            return this;
        }

        /**
         * Sets the application name.
         *
         * @param applicationName the application name; must not be blank.
         * @return this builder.
         */
        public Builder applicationName(final String applicationName) {
            this.applicationName = applicationName;
            return this;
        }

        /**
         * Sets the application version.
         *
         * @param applicationVersion the application version; must not be blank.
         * @return this builder.
         */
        public Builder applicationVersion(final String applicationVersion) {
            this.applicationVersion = applicationVersion;
            return this;
        }

        /**
         * Sets the application contact.
         *
         * @param applicationContact the application contact, e.g. a URL or an email address; must not be blank.
         * @return this builder.
         */
        public Builder applicationContact(final String applicationContact) {
            this.applicationContact = applicationContact;
            return this;
        }

        /**
         * Sets the authentication.
         *
         * @param authentication the authentication; {@code null} for none.
         * @return this builder.
         */
        public Builder authentication(final MusicbrainzWs2Authentication authentication) {
            this.authentication = authentication;
            return this;
        }

        /**
         * Sets the minimum interval between requests.
         *
         * @param requestInterval the interval; must not be negative.
         * @return this builder.
         */
        public Builder requestInterval(final Duration requestInterval) {
            this.requestInterval = requestInterval;
            return this;
        }

        /**
         * Sets the maximum number of retries of a request refused with {@code 503}.
         *
         * @param maxRetries the maximum number of retries; {@code 0} for no retries; must not be negative.
         * @return this builder.
         */
        public Builder maxRetries(final int maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * Sets the delay before the first retry; doubled for each subsequent retry.
         *
         * @param retryBackoff the delay; must not be negative.
         * @return this builder.
         */
        public Builder retryBackoff(final Duration retryBackoff) {
            this.retryBackoff = retryBackoff;
            return this;
        }

        /**
         * Sets the connect timeout.
         *
         * @param connectTimeout the timeout; must be positive; {@code null} for the transport's default.
         * @return this builder.
         */
        public Builder connectTimeout(final Duration connectTimeout) {
            this.connectTimeout = connectTimeout;
            return this;
        }

        /**
         * Sets the read timeout.
         *
         * @param readTimeout the timeout; must be positive; {@code null} for the transport's default.
         * @return this builder.
         */
        public Builder readTimeout(final Duration readTimeout) {
            this.readTimeout = readTimeout;
            return this;
        }

        /**
         * Sets the response timeout.
         *
         * @param responseTimeout the timeout; must be positive; {@code null} for the transport's default.
         * @return this builder.
         */
        public Builder responseTimeout(final Duration responseTimeout) {
            this.responseTimeout = responseTimeout;
            return this;
        }

        private URI baseUri = URI.create(DEFAULT_BASE_URI);

        private String applicationName;

        private String applicationVersion;

        private String applicationContact;

        private MusicbrainzWs2Authentication authentication;

        private Duration requestInterval = DEFAULT_REQUEST_INTERVAL;

        private int maxRetries = DEFAULT_MAX_RETRIES;

        private Duration retryBackoff = DEFAULT_RETRY_BACKOFF;

        private Duration connectTimeout;

        private Duration readTimeout;

        private Duration responseTimeout;
    }

    /**
     * Returns a new builder.
     *
     * @return a new builder.
     */
    public static Builder builder() {
        return new Builder();
    }

    // -----------------------------------------------------------------------------------------------------------------

    private static URI requireBaseUri(final URI baseUri) {
        Objects.requireNonNull(baseUri, "baseUri is null");
        if (!baseUri.isAbsolute()) {
            throw new IllegalArgumentException("baseUri(" + baseUri + ") is not absolute");
        }
        // without the trailing slash, URI#resolve(String) would replace the last segment, e.g. .../ws/2 -> .../ws/artist
        return baseUri.getPath() != null && baseUri.getPath().endsWith("/") ? baseUri : URI.create(baseUri + "/");
    }

    private static String requireNonBlank(final String value, final String name) {
        if (Objects.requireNonNull(value, () -> name + " is null").isBlank()) {
            throw new IllegalArgumentException(name + " is blank");
        }
        return value;
    }

    private static Duration requireNonNegative(final Duration value, final String name) {
        if (Objects.requireNonNull(value, () -> name + " is null").isNegative()) {
            throw new IllegalArgumentException(name + "(" + value + ") is negative");
        }
        return value;
    }

    private static Duration requirePositiveOrNull(final Duration value, final String name) {
        if (value != null && (value.isNegative() || value.isZero())) {
            throw new IllegalArgumentException(name + "(" + value + ") is not positive");
        }
        return value;
    }

    // ---------------------------------------------------------------------------------------------------- CONSTRUCTORS

    private DefaultMusicbrainzWs2ClientConfiguration(final Builder builder) {
        super();
        baseUri = requireBaseUri(builder.baseUri);
        applicationName = requireNonBlank(builder.applicationName, "applicationName");
        applicationVersion = requireNonBlank(builder.applicationVersion, "applicationVersion");
        applicationContact = requireNonBlank(builder.applicationContact, "applicationContact");
        authentication = builder.authentication;
        requestInterval = requireNonNegative(builder.requestInterval, "requestInterval");
        if (builder.maxRetries < 0) {
            throw new IllegalArgumentException("maxRetries(" + builder.maxRetries + ") is negative");
        }
        maxRetries = builder.maxRetries;
        retryBackoff = requireNonNegative(builder.retryBackoff, "retryBackoff");
        connectTimeout = requirePositiveOrNull(builder.connectTimeout, "connectTimeout");
        readTimeout = requirePositiveOrNull(builder.readTimeout, "readTimeout");
        responseTimeout = requirePositiveOrNull(builder.responseTimeout, "responseTimeout");
    }

    // ------------------------------------------------------------------------------------------------ java.lang.Object

    @Override
    public String toString() {
        return super.toString() + '{'
               + "baseUri=" + baseUri
               + ",applicationName=" + applicationName
               + ",applicationVersion=" + applicationVersion
               + ",applicationContact=" + applicationContact
               + ",authentication=" + authentication
               + ",requestInterval=" + requestInterval
               + ",maxRetries=" + maxRetries
               + ",retryBackoff=" + retryBackoff
               + ",connectTimeout=" + connectTimeout
               + ",readTimeout=" + readTimeout
               + ",responseTimeout=" + responseTimeout
               + '}';
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultMusicbrainzWs2ClientConfiguration that)) {
            return false;
        }
        return baseUri.equals(that.baseUri)
               && applicationName.equals(that.applicationName)
               && applicationVersion.equals(that.applicationVersion)
               && applicationContact.equals(that.applicationContact)
               && Objects.equals(authentication, that.authentication)
               && requestInterval.equals(that.requestInterval)
               && maxRetries == that.maxRetries
               && retryBackoff.equals(that.retryBackoff)
               && Objects.equals(connectTimeout, that.connectTimeout)
               && Objects.equals(readTimeout, that.readTimeout)
               && Objects.equals(responseTimeout, that.responseTimeout);
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseUri, applicationName, applicationVersion, applicationContact, authentication,
                            requestInterval,
                            maxRetries, retryBackoff, connectTimeout, readTimeout, responseTimeout);
    }

    // -----------------------------------------------------------------------------------------------------------------

    @Override
    public URI getBaseUri() {
        return baseUri;
    }

    @Override
    public String getApplicationName() {
        return applicationName;
    }

    @Override
    public String getApplicationVersion() {
        return applicationVersion;
    }

    @Override
    public String getApplicationContact() {
        return applicationContact;
    }

    @Override
    public MusicbrainzWs2Authentication getAuthentication() {
        return authentication;
    }

    @Override
    public Duration getRequestInterval() {
        return requestInterval;
    }

    @Override
    public int getMaxRetries() {
        return maxRetries;
    }

    @Override
    public Duration getRetryBackoff() {
        return retryBackoff;
    }

    @Override
    public Duration getConnectTimeout() {
        return connectTimeout;
    }

    @Override
    public Duration getReadTimeout() {
        return readTimeout;
    }

    @Override
    public Duration getResponseTimeout() {
        return responseTimeout;
    }

    // -----------------------------------------------------------------------------------------------------------------

    private final URI baseUri;

    private final String applicationName;

    private final String applicationVersion;

    private final String applicationContact;

    private final MusicbrainzWs2Authentication authentication;

    private final Duration requestInterval;

    private final int maxRetries;

    private final Duration retryBackoff;

    private final Duration connectTimeout;

    private final Duration readTimeout;

    private final Duration responseTimeout;
}
