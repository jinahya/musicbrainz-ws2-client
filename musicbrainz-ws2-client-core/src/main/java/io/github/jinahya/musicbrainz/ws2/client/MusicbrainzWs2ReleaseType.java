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
    /**
     * {@code type=album}; Primary type: an album.
     */
    ALBUM("album"),
    /**
     * {@code type=single}; Primary type: a single.
     */
    SINGLE("single"),
    /**
     * {@code type=ep}; Primary type: an EP.
     */
    EP("ep"),
    /**
     * {@code type=broadcast}; Primary type: a broadcast, e.g. a podcast episode.
     */
    BROADCAST("broadcast"),
    /**
     * {@code type=other}; Primary type: anything else.
     */
    OTHER("other"),

    // ----------------------------------------------------------------------------------------------------- secondary
    /**
     * {@code type=compilation}; Secondary type: a compilation.
     */
    COMPILATION("compilation"),
    /**
     * {@code type=soundtrack}; Secondary type: a soundtrack.
     */
    SOUNDTRACK("soundtrack"),
    /**
     * {@code type=spokenword}; Secondary type: spoken word.
     */
    SPOKENWORD("spokenword"),
    /**
     * {@code type=interview}; Secondary type: an interview.
     */
    INTERVIEW("interview"),
    /**
     * {@code type=audiobook}; Secondary type: an audiobook.
     */
    AUDIOBOOK("audiobook"),
    /**
     * {@code type=audio drama}; Secondary type: an audio drama.
     */
    AUDIO_DRAMA("audio drama"),
    /**
     * {@code type=live}; Secondary type: a live recording.
     */
    LIVE("live"),
    /**
     * {@code type=remix}; Secondary type: a remix.
     */
    REMIX("remix"),
    /**
     * {@code type=dj-mix}; Secondary type: a DJ mix.
     */
    DJ_MIX("dj-mix"),
    /**
     * {@code type=mixtape/street}; Secondary type: a mixtape or street album.
     */
    MIXTAPE_STREET("mixtape/street"),
    /**
     * {@code type=demo}; Secondary type: a demo.
     */
    DEMO("demo"),
    /**
     * {@code type=field recording}; Secondary type: a field recording.
     */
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
