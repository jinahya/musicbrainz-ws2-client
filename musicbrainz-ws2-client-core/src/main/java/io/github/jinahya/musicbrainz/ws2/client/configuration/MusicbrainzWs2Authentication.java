package io.github.jinahya.musicbrainz.ws2.client.configuration;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * Authentication of an editor, needed for submissions, private collections, and {@code user-*} includes.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Authentication">MusicBrainz API / Authentication</a>
 * @see <a href="https://musicbrainz.org/doc/Development/OAuth2">OAuth2</a>
 */
public sealed interface MusicbrainzWs2Authentication {

    /**
     * HTTP Digest authentication with the editor's name and password.
     *
     * @param username the editor's name.
     * @param password the editor's password.
     */
    record Digest(String username, String password) implements MusicbrainzWs2Authentication {

        /**
         * Creates a new instance.
         */
        public Digest {
            Objects.requireNonNull(username, "username is null");
            Objects.requireNonNull(password, "password is null");
        }

        @Override
        public String toString() {
            return "Digest[username=" + username + ", password=****]";
        }
    }

    /**
     * OAuth2 bearer token authentication. The token is supplied for each request, so that a supplier may refresh it.
     *
     * @param token the supplier of the access token.
     */
    record Bearer(Supplier<String> token) implements MusicbrainzWs2Authentication {

        /**
         * Returns an instance of the specified fixed token.
         *
         * @param token the access token.
         * @return an instance of {@code token}.
         */
        public static Bearer of(final String token) {
            Objects.requireNonNull(token, "token is null");
            return new Bearer(() -> token);
        }

        /**
         * Creates a new instance.
         */
        public Bearer {
            Objects.requireNonNull(token, "token is null");
        }

        @Override
        public String toString() {
            return "Bearer[token=****]";
        }
    }
}
