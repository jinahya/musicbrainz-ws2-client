package io.github.jinahya.musicbrainz.ws2.client;

import java.io.IOException;

/**
 * Thrown when the server responds with a status other than {@code 200}.
 *
 * <p>Error bodies are not necessarily {@code mmd-2.0} XML; MusicBrainz sends, for example, a JSON body with a
 * {@code 503} when it throttles a request. Hence the body is kept as text.
 */
public class MusicbrainzWs2ResponseException extends IOException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a new instance.
     *
     * @param statusCode  the status code of the response.
     * @param contentType the {@code Content-Type} of the response; may be {@code null}.
     * @param body        the body of the response, as text; may be {@code null}.
     */
    public MusicbrainzWs2ResponseException(final int statusCode, final String contentType, final String body) {
        super("unexpected response; status: " + statusCode + ", content-type: " + contentType + ", body: " + body);
        this.statusCode = statusCode;
        this.contentType = contentType;
        this.body = body;
    }

    /**
     * Returns the status code of the response.
     *
     * @return the status code of the response.
     */
    public int getStatusCode() {
        return statusCode;
    }

    /**
     * Returns the {@code Content-Type} of the response.
     *
     * @return the {@code Content-Type} of the response; may be {@code null}.
     */
    public String getContentType() {
        return contentType;
    }

    /**
     * Returns the body of the response, as text.
     *
     * @return the body of the response; may be {@code null}.
     */
    public String getBody() {
        return body;
    }

    /**
     * Indicates whether the server refused the request because of rate limiting or load, i.e. the status is
     * {@code 503}, in which case the request may be retried later.
     *
     * @return {@code true} if the request may be retried later; {@code false} otherwise.
     */
    public boolean isServiceUnavailable() {
        return statusCode == 503;
    }

    /**
     * The status code of the response.
     */
    private final int statusCode;

    /**
     * The {@code Content-Type} of the response; may be {@code null}.
     */
    private final String contentType;

    /**
     * The body of the response, as text; may be {@code null}.
     */
    private final String body;
}
