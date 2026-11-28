package io.github.jinahya.musicbrainz.ws2.client;

import org.musicbrainz.mmd2.Artist;
import org.musicbrainz.mmd2.DefAreaElementInner;
import org.musicbrainz.mmd2.Event;
import org.musicbrainz.mmd2.Genre;
import org.musicbrainz.mmd2.Instrument;
import org.musicbrainz.mmd2.Isrc;
import org.musicbrainz.mmd2.Label;
import org.musicbrainz.mmd2.Metadata;
import org.musicbrainz.mmd2.Place;
import org.musicbrainz.mmd2.Recording;
import org.musicbrainz.mmd2.Release;
import org.musicbrainz.mmd2.ReleaseGroup;
import org.musicbrainz.mmd2.Series;
import org.musicbrainz.mmd2.Url;
import org.musicbrainz.mmd2.UrlList;
import org.musicbrainz.mmd2.Work;
import org.musicbrainz.mmd2.WorkList;

import java.io.IOException;
import java.net.URI;
import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

/**
 * A client of the MusicBrainz Web Service v2 for lookups, i.e. {@code GET /ws/2/{entity}/{mbid}?inc=...}, and lookups
 * by non-MBID identifiers ({@code discid}, {@code isrc}, {@code iswc}, and URLs).
 *
 * <p>In every method, {@code includes} may be {@code null} or empty for no {@code inc} parameter, and {@code filter}
 * may be {@code null} for no {@code type} nor {@code status} parameter.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Lookups">MusicBrainz API / Lookups</a>
 */
public interface MusicbrainzWs2LookupClient {

    // ------------------------------------------------------------------------------------------------------- by MBID

    /**
     * Entities which can be looked up by MBID, i.e. {@code GET /ws/2/{entity}/{mbid}}.
     */
    enum LookupResource {

        /**
         * The {@code area} entity, i.e. {@code /ws/2/area/{mbid}}.
         */
        AREA("area"),
        /**
         * The {@code artist} entity, i.e. {@code /ws/2/artist/{mbid}}.
         */
        ARTIST("artist"),
        /**
         * The {@code event} entity, i.e. {@code /ws/2/event/{mbid}}.
         */
        EVENT("event"),
        /**
         * The {@code genre} entity, i.e. {@code /ws/2/genre/{mbid}}.
         */
        GENRE("genre"),
        /**
         * The {@code instrument} entity, i.e. {@code /ws/2/instrument/{mbid}}.
         */
        INSTRUMENT("instrument"),
        /**
         * The {@code label} entity, i.e. {@code /ws/2/label/{mbid}}.
         */
        LABEL("label"),
        /**
         * The {@code place} entity, i.e. {@code /ws/2/place/{mbid}}.
         */
        PLACE("place"),
        /**
         * The {@code recording} entity, i.e. {@code /ws/2/recording/{mbid}}.
         */
        RECORDING("recording"),
        /**
         * The {@code release} entity, i.e. {@code /ws/2/release/{mbid}}.
         */
        RELEASE("release"),
        /**
         * The {@code release-group} entity, i.e. {@code /ws/2/release-group/{mbid}}.
         */
        RELEASE_GROUP("release-group"),
        /**
         * The {@code series} entity, i.e. {@code /ws/2/series/{mbid}}.
         */
        SERIES("series"),
        /**
         * The {@code url} entity, i.e. {@code /ws/2/url/{mbid}}.
         */
        URL("url"),
        /**
         * The {@code work} entity, i.e. {@code /ws/2/work/{mbid}}.
         */
        WORK("work");

        LookupResource(final String path) {
            this.path = Objects.requireNonNull(path, "path is null");
        }

        /**
         * Returns the path segment of this resource, e.g. {@code release-group}.
         *
         * @return the path segment of this resource.
         */
        public String path() {
            return path;
        }

        private final String path;
    }

    /**
     * Looks up the entity of the specified resource and MBID.
     *
     * @param resource the resource.
     * @param mbid     the MBID of the entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter of the included releases or release groups, applicable with
     *                 {@link MusicbrainzWs2Include#RELEASES} or {@link MusicbrainzWs2Include#RELEASE_GROUPS}; may be
     *                 {@code null}.
     * @return the response; the entity is in the matching property, e.g. {@link Metadata#getArtist()}.
     * @throws IOException if an I/O error occurs, or the server responds with an error, e.g. {@code 404}.
     */
    Metadata lookup(LookupResource resource, UUID mbid, Collection<MusicbrainzWs2Include> includes,
                    MusicbrainzWs2ReleaseFilter filter)
            throws IOException;

    /**
     * Looks up the entity of the specified resource and MBID, with no filter.
     *
     * @param resource the resource.
     * @param mbid     the MBID of the entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the response.
     * @throws IOException if an I/O error occurs, or the server responds with an error, e.g. {@code 404}.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Metadata lookup(final LookupResource resource, final UUID mbid,
                            final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(resource, mbid, includes, null);
    }

    /**
     * Looks up the area of the specified MBID.
     *
     * @param mbid     the MBID of the area.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the area.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default DefAreaElementInner lookupArea(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.AREA, mbid, includes).getArea();
    }

    /**
     * Looks up the artist of the specified MBID.
     *
     * @param mbid     the MBID of the artist.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the artist.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Artist lookupArtist(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.ARTIST, mbid, includes).getArtist();
    }

    /**
     * Looks up the artist of the specified MBID, filtering its included releases or release groups.
     *
     * @param mbid     the MBID of the artist.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#RELEASE_GROUPS}.
     * @param filter   the filter; may be {@code null}.
     * @return the artist.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    default Artist lookupArtist(final UUID mbid, final Collection<MusicbrainzWs2Include> includes,
                                final MusicbrainzWs2ReleaseFilter filter)
            throws IOException {
        return lookup(LookupResource.ARTIST, mbid, includes, filter).getArtist();
    }

    /**
     * Looks up the event of the specified MBID.
     *
     * @param mbid     the MBID of the event.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the event.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Event lookupEvent(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.EVENT, mbid, includes).getEvent();
    }

    /**
     * Looks up the genre of the specified MBID.
     *
     * @param mbid     the MBID of the genre.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the genre.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Genre lookupGenre(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.GENRE, mbid, includes).getGenre();
    }

    /**
     * Looks up the instrument of the specified MBID.
     *
     * @param mbid     the MBID of the instrument.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the instrument.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Instrument lookupInstrument(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.INSTRUMENT, mbid, includes).getInstrument();
    }

    /**
     * Looks up the label of the specified MBID.
     *
     * @param mbid     the MBID of the label.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the label.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Label lookupLabel(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.LABEL, mbid, includes).getLabel();
    }

    /**
     * Looks up the label of the specified MBID, filtering its included releases.
     *
     * @param mbid     the MBID of the label.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#RELEASES}.
     * @param filter   the filter; may be {@code null}.
     * @return the label.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    default Label lookupLabel(final UUID mbid, final Collection<MusicbrainzWs2Include> includes,
                              final MusicbrainzWs2ReleaseFilter filter)
            throws IOException {
        return lookup(LookupResource.LABEL, mbid, includes, filter).getLabel();
    }

    /**
     * Looks up the place of the specified MBID.
     *
     * @param mbid     the MBID of the place.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the place.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Place lookupPlace(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.PLACE, mbid, includes).getPlace();
    }

    /**
     * Looks up the recording of the specified MBID.
     *
     * @param mbid     the MBID of the recording.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the recording.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Recording lookupRecording(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.RECORDING, mbid, includes).getRecording();
    }

    /**
     * Looks up the release of the specified MBID.
     *
     * @param mbid     the MBID of the release.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the release.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Release lookupRelease(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.RELEASE, mbid, includes).getRelease();
    }

    /**
     * Looks up the release group of the specified MBID.
     *
     * @param mbid     the MBID of the release group.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the release group.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default ReleaseGroup lookupReleaseGroup(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.RELEASE_GROUP, mbid, includes).getReleaseGroup();
    }

    /**
     * Looks up the series of the specified MBID.
     *
     * @param mbid     the MBID of the series.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the series.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Series lookupSeries(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.SERIES, mbid, includes).getSeries();
    }

    /**
     * Looks up the url of the specified MBID.
     *
     * @param mbid     the MBID of the url.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the url.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Url lookupUrl(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.URL, mbid, includes).getUrl();
    }

    /**
     * Looks up the work of the specified MBID.
     *
     * @param mbid     the MBID of the work.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the work.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Work lookupWork(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(LookupResource.WORK, mbid, includes).getWork();
    }

    // ------------------------------------------------------------------------------------------------ by identifiers

    /**
     * Non-MBID identifiers which can be looked up, i.e. {@code GET /ws/2/{resource}/{identifier}}.
     */
    enum IdentifierResource {

        /**
         * A CD Disc ID, computed from a CD's table of contents.
         */
        DISCID("discid"),

        /**
         * An International Standard Recording Code.
         */
        ISRC("isrc"),

        /**
         * An International Standard Musical Work Code.
         */
        ISWC("iswc");

        IdentifierResource(final String path) {
            this.path = Objects.requireNonNull(path, "path is null");
        }

        /**
         * Returns the path segment of this resource, e.g. {@code isrc}.
         *
         * @return the path segment of this resource.
         */
        public String path() {
            return path;
        }

        private final String path;
    }

    /**
     * Looks up entities by the specified non-MBID identifier.
     *
     * @param resource   the resource.
     * @param identifier the identifier, e.g. an ISRC such as {@code USGF19942501}; must not be blank.
     * @param includes   the {@code inc} values; may be {@code null} or empty.
     * @return the response.
     * @throws IOException if an I/O error occurs, or the server responds with an error, e.g. {@code 404}.
     */
    Metadata lookup(IdentifierResource resource, String identifier, Collection<MusicbrainzWs2Include> includes)
            throws IOException;

    /**
     * Looks up releases, or a CD stub, by the specified Disc ID.
     *
     * @param discid   the Disc ID.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the response; either {@link Metadata#getDisc()}, with its releases, or {@link Metadata#getCdstub()}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    default Metadata lookupDiscid(final String discid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(IdentifierResource.DISCID, discid, includes);
    }

    /**
     * Looks up releases, or a CD stub, by the specified Disc ID, with the specified options.
     *
     * @param discid   the Disc ID; {@code "-"} to look up by {@link MusicbrainzWs2DiscidOptions#toc() the table of
     *                 contents} only.
     * @param options  the options; may be {@code null}.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the response; {@link Metadata#getDisc()}, {@link Metadata#getCdstub()}, or, for a fuzzy match on the
     * table of contents, {@link Metadata#getReleaseList()}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    Metadata lookupDiscid(String discid, MusicbrainzWs2DiscidOptions options,
                          Collection<MusicbrainzWs2Include> includes)
            throws IOException;

    /**
     * Looks up recordings by the specified ISRC.
     *
     * @param isrc     the ISRC.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the ISRC, with its recordings.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    default Isrc lookupIsrc(final String isrc, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(IdentifierResource.ISRC, isrc, includes).getIsrc();
    }

    /**
     * Looks up works by the specified ISWC.
     *
     * @param iswc     the ISWC, e.g. {@code T-101.690.320-9}.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the list of works of the ISWC.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    default WorkList lookupIswc(final String iswc, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        return lookup(IdentifierResource.ISWC, iswc, includes).getWorkList();
    }

    // ------------------------------------------------------------------------------------------------------- by URL

    /**
     * Looks up the URL entity of the specified resource, i.e. {@code GET /ws/2/url?resource={resource}}.
     *
     * @param resource the URL, e.g. {@code https://en.wikipedia.org/wiki/Nirvana_(band)}.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#ARTIST_RELS}; may be {@code null} or
     *                 empty.
     * @return the response; the entity is {@link Metadata#getUrl()}.
     * @throws IOException if an I/O error occurs, or the server responds with an error, e.g. {@code 404}.
     */
    Metadata lookupByResource(URI resource, Collection<MusicbrainzWs2Include> includes) throws IOException;

    /**
     * Looks up the URL entity of the specified resource.
     *
     * @param resource the URL.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the URL entity.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #lookupByResource(URI, Collection)
     */
    default Url lookupUrl(final URI resource, final Collection<MusicbrainzWs2Include> includes) throws IOException {
        return lookupByResource(resource, includes).getUrl();
    }

    /**
     * Looks up the URL entities of the specified resources, i.e.
     * {@code GET /ws/2/url?resource={resource}&resource={resource}...}; at most 100 resources per request.
     *
     * @param resources the URLs; between 1 and 100.
     * @param includes  the {@code inc} values; may be {@code null} or empty.
     * @return the list of URL entities which exist; resources unknown to MusicBrainz are omitted.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    UrlList lookupUrls(Collection<URI> resources, Collection<MusicbrainzWs2Include> includes) throws IOException;
}
