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

    /**
     * The entities which {@code area} entities can be browsed by, i.e. {@code /ws/2/area?{entity}={mbid}}.
     */
    enum AreaBy implements BrowseBy {
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/area?collection={mbid}}.
         */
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

    /**
     * The entities which {@code artist} entities can be browsed by, i.e. {@code /ws/2/artist?{entity}={mbid}}.
     */
    enum ArtistBy implements BrowseBy {
        /**
         * By the linked {@code area}, i.e. {@code /ws/2/artist?area={mbid}}.
         */
        AREA("area"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/artist?collection={mbid}}.
         */
        COLLECTION("collection"),
        /**
         * By the linked {@code recording}, i.e. {@code /ws/2/artist?recording={mbid}}.
         */
        RECORDING("recording"),
        /**
         * By the linked {@code release}, i.e. {@code /ws/2/artist?release={mbid}}.
         */
        RELEASE("release"),
        /**
         * By the linked {@code release-group}, i.e. {@code /ws/2/artist?release-group={mbid}}.
         */
        RELEASE_GROUP("release-group"),
        /**
         * By the linked {@code work}, i.e. {@code /ws/2/artist?work={mbid}}.
         */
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

    /**
     * The entities which {@code event} entities can be browsed by, i.e. {@code /ws/2/event?{entity}={mbid}}.
     */
    enum EventBy implements BrowseBy {
        /**
         * By the linked {@code area}, i.e. {@code /ws/2/event?area={mbid}}.
         */
        AREA("area"),
        /**
         * By the linked {@code artist}, i.e. {@code /ws/2/event?artist={mbid}}.
         */
        ARTIST("artist"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/event?collection={mbid}}.
         */
        COLLECTION("collection"),
        /**
         * By the linked {@code place}, i.e. {@code /ws/2/event?place={mbid}}.
         */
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

    /**
     * The entities which {@code instrument} entities can be browsed by, i.e. {@code /ws/2/instrument?{entity}={mbid}}.
     */
    enum InstrumentBy implements BrowseBy {
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/instrument?collection={mbid}}.
         */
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

    /**
     * The entities which {@code label} entities can be browsed by, i.e. {@code /ws/2/label?{entity}={mbid}}.
     */
    enum LabelBy implements BrowseBy {
        /**
         * By the linked {@code area}, i.e. {@code /ws/2/label?area={mbid}}.
         */
        AREA("area"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/label?collection={mbid}}.
         */
        COLLECTION("collection"),
        /**
         * By the linked {@code release}, i.e. {@code /ws/2/label?release={mbid}}.
         */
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

    /**
     * The entities which {@code place} entities can be browsed by, i.e. {@code /ws/2/place?{entity}={mbid}}.
     */
    enum PlaceBy implements BrowseBy {
        /**
         * By the linked {@code area}, i.e. {@code /ws/2/place?area={mbid}}.
         */
        AREA("area"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/place?collection={mbid}}.
         */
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

    /**
     * The entities which {@code recording} entities can be browsed by, i.e. {@code /ws/2/recording?{entity}={mbid}}.
     */
    enum RecordingBy implements BrowseBy {
        /**
         * By the linked {@code artist}, i.e. {@code /ws/2/recording?artist={mbid}}.
         */
        ARTIST("artist"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/recording?collection={mbid}}.
         */
        COLLECTION("collection"),
        /**
         * By the linked {@code release}, i.e. {@code /ws/2/recording?release={mbid}}.
         */
        RELEASE("release"),
        /**
         * By the linked {@code work}, i.e. {@code /ws/2/recording?work={mbid}}.
         */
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

    /**
     * The entities which {@code release} entities can be browsed by, i.e. {@code /ws/2/release?{entity}={mbid}}.
     */
    enum ReleaseBy implements BrowseBy {
        /**
         * By the linked {@code area}, i.e. {@code /ws/2/release?area={mbid}}.
         */
        AREA("area"),
        /**
         * By the linked {@code artist}, i.e. {@code /ws/2/release?artist={mbid}}.
         */
        ARTIST("artist"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/release?collection={mbid}}.
         */
        COLLECTION("collection"),
        /**
         * By the linked {@code label}, i.e. {@code /ws/2/release?label={mbid}}.
         */
        LABEL("label"),
        /**
         * By the linked {@code recording}, i.e. {@code /ws/2/release?recording={mbid}}.
         */
        RECORDING("recording"),
        /**
         * By the linked {@code release-group}, i.e. {@code /ws/2/release?release-group={mbid}}.
         */
        RELEASE_GROUP("release-group"),
        /**
         * By the linked {@code track}, i.e. {@code /ws/2/release?track={mbid}}.
         */
        TRACK("track"),
        /**
         * By the linked {@code track_artist}, i.e. {@code /ws/2/release?track_artist={mbid}}.
         */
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

    /**
     * The entities which {@code release-group} entities can be browsed by, i.e. {@code /ws/2/release-group?{entity}={mbid}}.
     */
    enum ReleaseGroupBy implements BrowseBy {
        /**
         * By the linked {@code artist}, i.e. {@code /ws/2/release-group?artist={mbid}}.
         */
        ARTIST("artist"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/release-group?collection={mbid}}.
         */
        COLLECTION("collection"),
        /**
         * By the linked {@code release}, i.e. {@code /ws/2/release-group?release={mbid}}.
         */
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

    /**
     * The entities which {@code series} entities can be browsed by, i.e. {@code /ws/2/series?{entity}={mbid}}.
     */
    enum SeriesBy implements BrowseBy {
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/series?collection={mbid}}.
         */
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

    /**
     * The entities which {@code work} entities can be browsed by, i.e. {@code /ws/2/work?{entity}={mbid}}.
     */
    enum WorkBy implements BrowseBy {
        /**
         * By the linked {@code artist}, i.e. {@code /ws/2/work?artist={mbid}}.
         */
        ARTIST("artist"),
        /**
         * By the linked {@code collection}, i.e. {@code /ws/2/work?collection={mbid}}.
         */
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

    /**
     * Browses the areas linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of areas, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default AreaList browseAreas(final AreaBy by, final UUID mbid,
                                 final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getAreaList();
    }

    /**
     * Browses the artists linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of artists, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default ArtistList browseArtists(final ArtistBy by, final UUID mbid,
                                     final Collection<MusicbrainzWs2Include> includes,
                                     final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getArtistList();
    }

    /**
     * Browses the events linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of events, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default EventList browseEvents(final EventBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getEventList();
    }

    /**
     * Browses the instruments linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of instruments, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default InstrumentList browseInstruments(final InstrumentBy by, final UUID mbid,
                                             final Collection<MusicbrainzWs2Include> includes,
                                             final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getInstrumentList();
    }

    /**
     * Browses the labels linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of labels, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default LabelList browseLabels(final LabelBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getLabelList();
    }

    /**
     * Browses the places linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of places, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default PlaceList browsePlaces(final PlaceBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getPlaceList();
    }

    /**
     * Browses the recordings linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of recordings, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default RecordingList browseRecordings(final RecordingBy by, final UUID mbid,
                                           final Collection<MusicbrainzWs2Include> includes,
                                           final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getRecordingList();
    }

    /**
     * Browses the releases linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of releases, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default ReleaseList browseReleases(final ReleaseBy by, final UUID mbid,
                                       final Collection<MusicbrainzWs2Include> includes,
                                       final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getReleaseList();
    }

    /**
     * Browses the releases linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter of releases or release groups; may be {@code null}.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of releases, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default ReleaseList browseReleases(final ReleaseBy by, final UUID mbid,
                                       final Collection<MusicbrainzWs2Include> includes,
                                       final MusicbrainzWs2ReleaseFilter filter, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, filter, paging).getReleaseList();
    }

    /**
     * Browses the release groups linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter of releases or release groups; may be {@code null}.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of release groups, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default ReleaseGroupList browseReleaseGroups(final ReleaseGroupBy by, final UUID mbid,
                                                 final Collection<MusicbrainzWs2Include> includes,
                                                 final MusicbrainzWs2ReleaseFilter filter,
                                                 final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, filter, paging).getReleaseGroupList();
    }

    /**
     * Browses the release groups linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of release groups, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default ReleaseGroupList browseReleaseGroups(final ReleaseGroupBy by, final UUID mbid,
                                                 final Collection<MusicbrainzWs2Include> includes,
                                                 final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getReleaseGroupList();
    }

    /**
     * Browses the series linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of series, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default SeriesList browseSeries(final SeriesBy by, final UUID mbid,
                                    final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging)
            throws IOException {
        return browse(by, mbid, includes, paging).getSeriesList();
    }

    /**
     * Browses the works linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of works, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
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
