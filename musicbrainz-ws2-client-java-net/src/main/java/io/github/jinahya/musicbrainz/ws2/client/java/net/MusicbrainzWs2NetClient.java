package io.github.jinahya.musicbrainz.ws2.client.java.net;

import io.github.jinahya.musicbrainz.ws2.client.AbstractMusicbrainzWs2Client;
import io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

/**
 * A client on {@link HttpURLConnection java.net.HttpURLConnection}.
 *
 * <p>{@link MusicbrainzWs2ClientConfiguration#getConnectTimeout() The connect timeout} and
 * {@link MusicbrainzWs2ClientConfiguration#getReadTimeout() the read timeout} apply to each connection.
 * {@link MusicbrainzWs2ClientConfiguration#getResponseTimeout() The response timeout} is ignored;
 * {@link HttpURLConnection} has no such setting.
 */
public class MusicbrainzWs2NetClient extends AbstractMusicbrainzWs2Client {

    // ---------------------------------------------------------------------------------------------------- CONSTRUCTORS

    /**
     * Creates a new instance with the specified configuration.
     *
     * @param configuration the configuration.
     */
    public MusicbrainzWs2NetClient(final MusicbrainzWs2ClientConfiguration configuration) {
        super(configuration);
    }

    // -----------------------------------------------------------------------------------------------------------------

    @Override
    protected Response execute(final URI uri, final String userAgent) throws IOException {
        final var connection = openConnection(uri.toURL());
        try {
            connection.setRequestMethod("GET");
            connection.setInstanceFollowRedirects(true);
            connection.setUseCaches(false);
            connection.setRequestProperty("User-Agent", userAgent);
            connection.setRequestProperty("Accept", ACCEPT);
            setTimeout(configuration.getConnectTimeout(), connection::setConnectTimeout);
            setTimeout(configuration.getReadTimeout(), connection::setReadTimeout);
            final var statusCode = connection.getResponseCode();
            final byte[] body;
            try (var stream = statusCode < 400 ? connection.getInputStream() : connection.getErrorStream()) {
                body = readAllBytes(stream);
            }
            return new Response(statusCode, connection.getContentType(), body);
        } finally {
            connection.disconnect();
        }
    }

    /**
     * Opens a connection to the specified URL. Override, e.g., to use a {@link java.net.Proxy}.
     *
     * @param url the URL.
     * @return a connection to {@code url}.
     * @throws IOException if an I/O error occurs.
     */
    protected HttpURLConnection openConnection(final URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    // -----------------------------------------------------------------------------------------------------------------

    private static void setTimeout(final Duration timeout, final java.util.function.IntConsumer setter) {
        if (timeout == null) {
            return;
        }
        // 0 means infinite for HttpURLConnection; keep a positive duration positive.
        setter.accept((int) Math.min(Integer.MAX_VALUE, Math.max(1L, timeout.toMillis())));
    }

    private static byte[] readAllBytes(final InputStream stream) throws IOException {
        // getErrorStream() returns null when there is no body.
        return stream == null ? new byte[0] : stream.readAllBytes();
    }
}
