package io.github.jinahya.musicbrainz.ws2.client;

import java.util.Objects;

/**
 * Release group types, the values of the {@code type} parameter which filters releases and release groups in browses
 * and in lookups with {@link MusicbrainzWs2Include#RELEASES} or {@link MusicbrainzWs2Include#RELEASE_GROUPS}.
 *
 * @see <a href="https://musicbrainz.org/doc/Release_Group/Type">Release Group / Type</a>
 */
public enum MusicbrainzWs2ReleaseType {

    // ------------------------------------------------------------------------------------------------------- primary
    ALBUM("album"),
    SINGLE("single"),
    EP("ep"),
    BROADCAST("broadcast"),
    OTHER("other"),

    // ----------------------------------------------------------------------------------------------------- secondary
    COMPILATION("compilation"),
    SOUNDTRACK("soundtrack"),
    SPOKENWORD("spokenword"),
    INTERVIEW("interview"),
    AUDIOBOOK("audiobook"),
    AUDIO_DRAMA("audio drama"),
    LIVE("live"),
    REMIX("remix"),
    DJ_MIX("dj-mix"),
    MIXTAPE_STREET("mixtape/street"),
    DEMO("demo"),
    FIELD_RECORDING("field recording");

    MusicbrainzWs2ReleaseType(final String value) {
        this.value = Objects.requireNonNull(value, "value is null");
    }

    /**
     * Returns the value of this constant as sent in the {@code type} parameter.
     *
     * @return the value of this constant.
     */
    public String value() {
        return value;
    }

    private final String value;
}
