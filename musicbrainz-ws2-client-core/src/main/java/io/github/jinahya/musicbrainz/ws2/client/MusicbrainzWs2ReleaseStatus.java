package io.github.jinahya.musicbrainz.ws2.client;

import java.util.Objects;

/**
 * Release statuses, the values of the {@code status} parameter which filters releases in browses and in lookups with
 * {@link MusicbrainzWs2Include#RELEASES}.
 *
 * @see <a href="https://musicbrainz.org/doc/Release#Status">Release / Status</a>
 */
public enum MusicbrainzWs2ReleaseStatus {

    OFFICIAL("official"),
    PROMOTION("promotion"),
    BOOTLEG("bootleg"),
    PSEUDO_RELEASE("pseudo-release"),
    WITHDRAWN("withdrawn"),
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
