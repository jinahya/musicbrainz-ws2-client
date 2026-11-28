package io.github.jinahya.musicbrainz.ws2.client;

import java.util.Objects;

/**
 * Release statuses, the values of the {@code status} parameter which filters releases in browses and in lookups with
 * {@link MusicbrainzWs2Include#RELEASES}.
 *
 * @see <a href="https://musicbrainz.org/doc/Release#Status">Release / Status</a>
 */
public enum MusicbrainzWs2ReleaseStatus {

    /**
     * {@code status=official}; Released officially by the artist or label.
     */
    OFFICIAL("official"),
    /**
     * {@code status=promotion}; Released for promotion, e.g. to radio.
     */
    PROMOTION("promotion"),
    /**
     * {@code status=bootleg}; Released unofficially.
     */
    BOOTLEG("bootleg"),
    /**
     * {@code status=pseudo-release}; An alternate version, e.g. a translation or transliteration of track listings.
     */
    PSEUDO_RELEASE("pseudo-release"),
    /**
     * {@code status=withdrawn}; Released, then withdrawn by the artist or label.
     */
    WITHDRAWN("withdrawn"),
    /**
     * {@code status=cancelled}; Planned, but never released.
     */
    CANCELLED("cancelled");

    MusicbrainzWs2ReleaseStatus(final String value) {
        this.value = Objects.requireNonNull(value, "value is null");
    }

    /**
     * Returns the value of this constant as sent in the {@code status} parameter.
     *
     * @return the value of this constant.
     */
    public String value() {
        return value;
    }

    private final String value;
}
