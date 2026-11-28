package io.github.jinahya.musicbrainz.ws2.client;

import org.musicbrainz.mmd2.AreaList;
import org.musicbrainz.mmd2.ArtistList;
import org.musicbrainz.mmd2.EventList;
import org.musicbrainz.mmd2.GenreList;
import org.musicbrainz.mmd2.InstrumentList;
import org.musicbrainz.mmd2.LabelList;
import org.musicbrainz.mmd2.Metadata;
import org.musicbrainz.mmd2.PlaceList;
import org.musicbrainz.mmd2.RecordingList;
import org.musicbrainz.mmd2.ReleaseGroupList;
import org.musicbrainz.mmd2.ReleaseList;
import org.musicbrainz.mmd2.SeriesList;
import org.musicbrainz.mmd2.WorkList;

import java.io.IOException;
import java.util.Collection;
import java.util.UUID;

/**
 * A client of the MusicBrainz Web Service v2 for browses, i.e.
 * {@code GET /ws/2/{entity}?{linked-entity}={mbid}&limit=...&offset=...&inc=...}, which list the entities linked to
 * another entity, e.g. the release groups of an artist.
 *
 * <p>In every method, {@code includes} may be {@code null} or empty for no {@code inc} parameter, {@code filter} may be
 * {@code null} for no {@code type} nor {@code status} parameter, and {@code paging} may be {@code null} for the
 * server's defaults. The order of entries is not specified by the server.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Browse">MusicBrainz API / Browse</a>
 */
public interface MusicbrainzWs2BrowseClient {

    // ----------------------------------------------------------------------------------------------------- browse-by

    /**
     * A combination of a browsed entity and the entity it is linked to, e.g. {@link ReleaseGroupBy#ARTIST} for
     * {@code GET /ws/2/release-group?artist={mbid}}. Each browsable entity has its own enum of the entities it can be
     * browsed by.
     */
    sealed interface BrowseBy {

        /**
         * Returns the path segment of the browsed entity, e.g. {@code release-group}.
         *
         * @return the path segment of the browsed entity.
         */
        String resource();

        /**
         * Returns the name of the query parameter of the linked entity, e.g. {@code artist}.
         *
         * @return the name of the query parameter of the linked entity.
         */
        String parameter();
    }

    enum AreaBy implements BrowseBy {
        COLLECTION("collection");

        AreaBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "area";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum ArtistBy implements BrowseBy {
        AREA("area"),
        COLLECTION("collection"),
        RECORDING("recording"),
        RELEASE("release"),
        RELEASE_GROUP("release-group"),
        WORK("work");

        ArtistBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "artist";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum EventBy implements BrowseBy {
        AREA("area"),
        ARTIST("artist"),
        COLLECTION("collection"),
        PLACE("place");

        EventBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "event";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum InstrumentBy implements BrowseBy {
        COLLECTION("collection");

        InstrumentBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "instrument";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum LabelBy implements BrowseBy {
        AREA("area"),
        COLLECTION("collection"),
        RELEASE("release");

        LabelBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "label";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum PlaceBy implements BrowseBy {
        AREA("area"),
        COLLECTION("collection");

        PlaceBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "place";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum RecordingBy implements BrowseBy {
        ARTIST("artist"),
        COLLECTION("collection"),
        RELEASE("release"),
        WORK("work");

        RecordingBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "recording";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum ReleaseBy implements BrowseBy {
        AREA("area"),
        ARTIST("artist"),
        COLLECTION("collection"),
        LABEL("label"),
        RECORDING("recording"),
        RELEASE_GROUP("release-group"),
        TRACK("track"),
        TRACK_ARTIST("track_artist");

        ReleaseBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "release";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum ReleaseGroupBy implements BrowseBy {
        ARTIST("artist"),
        COLLECTION("collection"),
        RELEASE("release");

        ReleaseGroupBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "release-group";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum SeriesBy implements BrowseBy {
        COLLECTION("collection");

        SeriesBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "series";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    enum WorkBy implements BrowseBy {
        ARTIST("artist"),
        COLLECTION("collection");

        WorkBy(final String parameter) {
            this.parameter = parameter;
        }

        @Override
        public String resource() {
            return "work";
        }

        @Override
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    // -------------------------------------------------------------------------------------------------------- browse

    /**
     * Browses the entities linked to the specified entity.
     *
     * @param by       the browsed entity and the entity it is linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter, applicable to browsing releases and release groups; may be {@code null}.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the response; the entries are in the matching list, e.g. {@link Metadata#getReleaseGroupList()}, with
     * the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    Metadata browse(BrowseBy by, UUID mbid, Collection<MusicbrainzWs2Include> includes,
                    MusicbrainzWs2ReleaseFilter filter, MusicbrainzWs2Paging paging)
            throws IOException;

    /**
     * Browses the entities linked to the specified entity, with no filter.
     *
     * @param by       the browsed entity and the entity it is linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the response.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Metadata browse(final BrowseBy by, final UUID mbid, final Collection<MusicbrainzWs2Include> includes,
                            final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, null, paging);
    }

    default AreaList browseAreas(final AreaBy by, final UUID mbid,
                                 final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getAreaList();
    }

    default ArtistList browseArtists(final ArtistBy by, final UUID mbid,
                                     final Collection<MusicbrainzWs2Include> includes,
                                     final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getArtistList();
    }

    default EventList browseEvents(final EventBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getEventList();
    }

    default InstrumentList browseInstruments(final InstrumentBy by, final UUID mbid,
                                             final Collection<MusicbrainzWs2Include> includes,
                                             final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getInstrumentList();
    }

    default LabelList browseLabels(final LabelBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getLabelList();
    }

    default PlaceList browsePlaces(final PlaceBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getPlaceList();
    }

    default RecordingList browseRecordings(final RecordingBy by, final UUID mbid,
                                           final Collection<MusicbrainzWs2Include> includes,
                                           final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getRecordingList();
    }

    default ReleaseList browseReleases(final ReleaseBy by, final UUID mbid,
                                       final Collection<MusicbrainzWs2Include> includes,
                                       final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getReleaseList();
    }

    default ReleaseList browseReleases(final ReleaseBy by, final UUID mbid,
                                       final Collection<MusicbrainzWs2Include> includes,
                                       final MusicbrainzWs2ReleaseFilter filter, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, filter, paging).getReleaseList();
    }

    default ReleaseGroupList browseReleaseGroups(final ReleaseGroupBy by, final UUID mbid,
                                                 final Collection<MusicbrainzWs2Include> includes,
                                                 final MusicbrainzWs2ReleaseFilter filter,
                                                 final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, filter, paging).getReleaseGroupList();
    }

    default ReleaseGroupList browseReleaseGroups(final ReleaseGroupBy by, final UUID mbid,
                                                 final Collection<MusicbrainzWs2Include> includes,
                                                 final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getReleaseGroupList();
    }

    default SeriesList browseSeries(final SeriesBy by, final UUID mbid,
                                    final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getSeriesList();
    }

    default WorkList browseWorks(final WorkBy by, final UUID mbid,
                                 final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getWorkList();
    }

    // ------------------------------------------------------------------------------------------------------- genres

    /**
     * Lists all genres, i.e. {@code GET /ws/2/genre/all}.
     *
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of genres, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    GenreList browseAllGenres(MusicbrainzWs2Paging paging) throws IOException;
}
