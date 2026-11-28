package io.github.jinahya.musicbrainz.ws2.client;

import java.util.Objects;

/**
 * Values of the {@code inc} parameter of lookups and browses, which add related information to a response.
 *
 * <p>Which values are allowed depends on the entity; the server responds with {@code 400} for a value it does not
 * accept. Values prefixed with {@code user-} need authentication.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Subqueries">MusicBrainz API / Subqueries</a>
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Relationships">MusicBrainz API / Relationships</a>
 */
public enum MusicbrainzWs2Include {

    // ------------------------------------------------------------------------------------------------------ subqueries
    ARTISTS("artists"),
    COLLECTIONS("collections"),
    LABELS("labels"),
    RECORDINGS("recordings"),
    RELEASES("releases"),
    RELEASE_GROUPS("release-groups"),
    WORKS("works"),
    USER_COLLECTIONS("user-collections"),

    // ---------------------------------------------------------------------------------------------------------- others
    ARTIST_CREDITS("artist-credits"),
    DISCIDS("discids"),
    ISRCS("isrcs"),
    MEDIA("media"),
    VARIOUS_ARTISTS("various-artists"),

    // ------------------------------------------------------------------------------------------------------------ misc
    ALIASES("aliases"),
    ANNOTATION("annotation"),
    GENRES("genres"),
    RATINGS("ratings"),
    TAGS("tags"),
    USER_GENRES("user-genres"),
    USER_RATINGS("user-ratings"),
    USER_TAGS("user-tags"),

    // --------------------------------------------------------------------------------------------------- relationships
    AREA_RELS("area-rels"),
    ARTIST_RELS("artist-rels"),
    EVENT_RELS("event-rels"),
    GENRE_RELS("genre-rels"),
    INSTRUMENT_RELS("instrument-rels"),
    LABEL_RELS("label-rels"),
    PLACE_RELS("place-rels"),
    RECORDING_RELS("recording-rels"),
    RELEASE_RELS("release-rels"),
    RELEASE_GROUP_RELS("release-group-rels"),
    SERIES_RELS("series-rels"),
    URL_RELS("url-rels"),
    WORK_RELS("work-rels"),
    RECORDING_LEVEL_RELS("recording-level-rels"),
    RELEASE_GROUP_LEVEL_RELS("release-group-level-rels"),
    WORK_LEVEL_RELS("work-level-rels");

    MusicbrainzWs2Include(final String value) {
        this.value = Objects.requireNonNull(value, "value is null");
    }

    /**
     * Returns the value of this constant as sent in the {@code inc} parameter, e.g. {@code release-groups}.
     *
     * @return the value of this constant.
     */
    public String value() {
        return value;
    }

    private final String value;
}
