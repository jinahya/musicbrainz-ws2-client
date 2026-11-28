package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2BrowseClient.*;
import org.reactivestreams.Publisher;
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

import java.util.Collection;
import java.util.UUID;

/**
 * A reactive client of the MusicBrainz Web Service v2 for browses, i.e.
 * {@code GET /ws/2/{entity}?{linked-entity}={mbid}&limit=...&offset=...&inc=...}, which list the entities linked to
 * another entity, e.g. the release groups of an artist.
 *
 * <p>The reactive counterpart of {@link MusicbrainzWs2BrowseClient}; see {@link MusicbrainzWs2ReactiveSearchClient}
 * for the conventions of the publishers.
 *
 * <p>In every method, {@code includes} may be {@code null} or empty for no {@code inc} parameter, {@code filter} may be
 * {@code null} for no {@code type} nor {@code status} parameter, and {@code paging} may be {@code null} for the
 * server's defaults. The order of entries is not specified by the server.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Browse">MusicBrainz API / Browse</a>
 */
public interface MusicbrainzWs2ReactiveBrowseClient {

    // ----------------------------------------------------------------------------------------------------- browse-by

    // -------------------------------------------------------------------------------------------------------- browse

    /**
     * Browses the entities linked to the specified entity.
     *
     * @param by       the browsed entity and the entity it is linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter, applicable to browsing releases and release groups; may be {@code null}.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the response; the entries are in the matching list, e.g. {@link Metadata#getReleaseGroupList()}, with
     * the total {@code count} and the {@code offset}.
     */
    Publisher<Metadata> browse(BrowseBy by, UUID mbid, Collection<MusicbrainzWs2Include> includes,
                    MusicbrainzWs2ReleaseFilter filter, MusicbrainzWs2Paging paging);

    /**
     * Browses the entities linked to the specified entity, with no filter.
     *
     * @param by       the browsed entity and the entity it is linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the response.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<Metadata> browse(final BrowseBy by, final UUID mbid, final Collection<MusicbrainzWs2Include> includes,
                            final MusicbrainzWs2Paging paging) {
        return browse(by, mbid, includes, null, paging);
    }

    /**
     * Browses the areas linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of areas, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<AreaList> browseAreas(final AreaBy by, final UUID mbid,
                                 final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getAreaList);
    }

    /**
     * Browses the artists linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of artists, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<ArtistList> browseArtists(final ArtistBy by, final UUID mbid,
                                     final Collection<MusicbrainzWs2Include> includes,
                                     final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getArtistList);
    }

    /**
     * Browses the events linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of events, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<EventList> browseEvents(final EventBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getEventList);
    }

    /**
     * Browses the instruments linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of instruments, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<InstrumentList> browseInstruments(final InstrumentBy by, final UUID mbid,
                                             final Collection<MusicbrainzWs2Include> includes,
                                             final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getInstrumentList);
    }

    /**
     * Browses the labels linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of labels, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<LabelList> browseLabels(final LabelBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getLabelList);
    }

    /**
     * Browses the places linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of places, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<PlaceList> browsePlaces(final PlaceBy by, final UUID mbid,
                                   final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getPlaceList);
    }

    /**
     * Browses the recordings linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of recordings, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<RecordingList> browseRecordings(final RecordingBy by, final UUID mbid,
                                           final Collection<MusicbrainzWs2Include> includes,
                                           final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getRecordingList);
    }

    /**
     * Browses the releases linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of releases, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<ReleaseList> browseReleases(final ReleaseBy by, final UUID mbid,
                                       final Collection<MusicbrainzWs2Include> includes,
                                       final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getReleaseList);
    }

    /**
     * Browses the releases linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter of releases or release groups; may be {@code null}.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of releases, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<ReleaseList> browseReleases(final ReleaseBy by, final UUID mbid,
                                       final Collection<MusicbrainzWs2Include> includes,
                                       final MusicbrainzWs2ReleaseFilter filter, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, filter, paging), Metadata::getReleaseList);
    }

    /**
     * Browses the release groups linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter of releases or release groups; may be {@code null}.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of release groups, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<ReleaseGroupList> browseReleaseGroups(final ReleaseGroupBy by, final UUID mbid,
                                                 final Collection<MusicbrainzWs2Include> includes,
                                                 final MusicbrainzWs2ReleaseFilter filter,
                                                 final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, filter, paging), Metadata::getReleaseGroupList);
    }

    /**
     * Browses the release groups linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of release groups, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<ReleaseGroupList> browseReleaseGroups(final ReleaseGroupBy by, final UUID mbid,
                                                 final Collection<MusicbrainzWs2Include> includes,
                                                 final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getReleaseGroupList);
    }

    /**
     * Browses the series linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of series, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<SeriesList> browseSeries(final SeriesBy by, final UUID mbid,
                                    final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getSeriesList);
    }

    /**
     * Browses the works linked to the specified entity.
     *
     * @param by       the entity the browsed entities are linked to.
     * @param mbid     the MBID of the linked entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of works, with the total {@code count} and the {@code offset}.
     * @see #browse(BrowseBy, UUID, Collection, MusicbrainzWs2ReleaseFilter, MusicbrainzWs2Paging)
     */
    default Publisher<WorkList> browseWorks(final WorkBy by, final UUID mbid,
                                 final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(browse(by, mbid, includes, paging), Metadata::getWorkList);
    }

    // ------------------------------------------------------------------------------------------------------- genres

    /**
     * Lists all genres, i.e. {@code GET /ws/2/genre/all}.
     *
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of genres, with the total {@code count} and the {@code offset}.
     */
    Publisher<GenreList> browseAllGenres(MusicbrainzWs2Paging paging);
}
