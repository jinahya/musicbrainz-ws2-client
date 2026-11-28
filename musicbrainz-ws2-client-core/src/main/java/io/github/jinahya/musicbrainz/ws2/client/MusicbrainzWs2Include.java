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
    /**
     * {@code inc=artists}: The artists, e.g. of a recording or release.
     */
    ARTISTS("artists"),
    /**
     * {@code inc=collections}: The public collections containing the entity.
     */
    COLLECTIONS("collections"),
    /**
     * {@code inc=labels}: The labels, e.g. of a release.
     */
    LABELS("labels"),
    /**
     * {@code inc=recordings}: The recordings, e.g. of an artist or release.
     */
    RECORDINGS("recordings"),
    /**
     * {@code inc=releases}: The releases, e.g. of an artist, label, or recording; filterable by type and status.
     */
    RELEASES("releases"),
    /**
     * {@code inc=release-groups}: The release groups, e.g. of an artist or release; filterable by type.
     */
    RELEASE_GROUPS("release-groups"),
    /**
     * {@code inc=works}: The works, e.g. of an artist.
     */
    WORKS("works"),
    /**
     * {@code inc=user-collections}: The collections, including private ones, of the authenticated editor containing the entity.
     */
    USER_COLLECTIONS("user-collections"),

    // ---------------------------------------------------------------------------------------------------------- others
    /**
     * {@code inc=artist-credits}: The artist credits, i.e. the artists as credited.
     */
    ARTIST_CREDITS("artist-credits"),
    /**
     * {@code inc=discids}: The Disc IDs of the media of a release.
     */
    DISCIDS("discids"),
    /**
     * {@code inc=isrcs}: The ISRCs of recordings.
     */
    ISRCS("isrcs"),
    /**
     * {@code inc=media}: The media, e.g. CDs, of a release, with their track counts.
     */
    MEDIA("media"),
    /**
     * {@code inc=various-artists}: Releases where the artist appears as one of various artists, with {@link #RELEASES}.
     */
    VARIOUS_ARTISTS("various-artists"),

    // ------------------------------------------------------------------------------------------------------------ misc
    /**
     * {@code inc=aliases}: The aliases, e.g. alternative names and spellings.
     */
    ALIASES("aliases"),
    /**
     * {@code inc=annotation}: The annotation, i.e. free-form notes by editors.
     */
    ANNOTATION("annotation"),
    /**
     * {@code inc=genres}: The genres, with the counts of votes.
     */
    GENRES("genres"),
    /**
     * {@code inc=ratings}: The average rating and the count of votes.
     */
    RATINGS("ratings"),
    /**
     * {@code inc=tags}: The tags, with the counts of votes.
     */
    TAGS("tags"),
    /**
     * {@code inc=user-genres}: The genres the authenticated editor voted for.
     */
    USER_GENRES("user-genres"),
    /**
     * {@code inc=user-ratings}: The rating of the authenticated editor.
     */
    USER_RATINGS("user-ratings"),
    /**
     * {@code inc=user-tags}: The tags the authenticated editor voted for.
     */
    USER_TAGS("user-tags"),

    // --------------------------------------------------------------------------------------------------- relationships
    /**
     * {@code inc=area-rels}: the relationships to areas.
     */
    AREA_RELS("area-rels"),
    /**
     * {@code inc=artist-rels}: the relationships to artists.
     */
    ARTIST_RELS("artist-rels"),
    /**
     * {@code inc=event-rels}: the relationships to events.
     */
    EVENT_RELS("event-rels"),
    /**
     * {@code inc=genre-rels}: the relationships to genres.
     */
    GENRE_RELS("genre-rels"),
    /**
     * {@code inc=instrument-rels}: the relationships to instruments.
     */
    INSTRUMENT_RELS("instrument-rels"),
    /**
     * {@code inc=label-rels}: the relationships to labels.
     */
    LABEL_RELS("label-rels"),
    /**
     * {@code inc=place-rels}: the relationships to places.
     */
    PLACE_RELS("place-rels"),
    /**
     * {@code inc=recording-rels}: the relationships to recordings.
     */
    RECORDING_RELS("recording-rels"),
    /**
     * {@code inc=release-rels}: the relationships to releases.
     */
    RELEASE_RELS("release-rels"),
    /**
     * {@code inc=release-group-rels}: the relationships to release groups.
     */
    RELEASE_GROUP_RELS("release-group-rels"),
    /**
     * {@code inc=series-rels}: the relationships to series.
     */
    SERIES_RELS("series-rels"),
    /**
     * {@code inc=url-rels}: the relationships to urls.
     */
    URL_RELS("url-rels"),
    /**
     * {@code inc=work-rels}: the relationships to works.
     */
    WORK_RELS("work-rels"),
    /**
     * {@code inc=recording-level-rels}: The relationships of the recordings of a release, with {@link #RECORDINGS}.
     */
    RECORDING_LEVEL_RELS("recording-level-rels"),
    /**
     * {@code inc=release-group-level-rels}: The relationships of the release group of a release.
     */
    RELEASE_GROUP_LEVEL_RELS("release-group-level-rels"),
    /**
     * {@code inc=work-level-rels}: The relationships of the works of recordings, with {@link #WORK_RELS}.
     */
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
