package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2SearchClient.*;
import org.reactivestreams.Publisher;
import org.musicbrainz.mmd2.AnnotationList;
import org.musicbrainz.mmd2.AreaList;
import org.musicbrainz.mmd2.ArtistList;
import org.musicbrainz.mmd2.CdstubList;
import org.musicbrainz.mmd2.EventList;
import org.musicbrainz.mmd2.InstrumentList;
import org.musicbrainz.mmd2.LabelList;
import org.musicbrainz.mmd2.PlaceList;
import org.musicbrainz.mmd2.RecordingList;
import org.musicbrainz.mmd2.ReleaseGroupList;
import org.musicbrainz.mmd2.ReleaseList;
import org.musicbrainz.mmd2.SeriesList;
import org.musicbrainz.mmd2.TagList;
import org.musicbrainz.mmd2.UrlList;
import org.musicbrainz.mmd2.WorkList;
import org.musicbrainz.mmd2.Metadata;

/**
 * A reactive client of the MusicBrainz Web Service v2 for searches, i.e. {@code GET /ws/2/{resource}?query=...}; the
 * reactive counterpart of {@link MusicbrainzWs2SearchClient}.
 *
 * <p>Results are Reactive Streams {@link Publisher}s, which Reactor, RxJava, Mutiny, Kotlin coroutines, and others
 * consume directly; {@code org.reactivestreams.FlowAdapters} converts to and from {@link java.util.concurrent.Flow}.
 * An implementation may narrow the return types covariantly, e.g. to Reactor's {@code Mono}:
 * <pre>{@code
 * public class MyWebClient implements MusicbrainzWs2ReactiveSearchClient {
 *     @Override
 *     public Mono<Metadata> search(SearchResource resource, String query, MusicbrainzWs2Paging paging) { ... }
 *
 *     @Override
 *     public Mono<ArtistList> searchArtists(String query, MusicbrainzWs2Paging paging) {
 *         return search(SearchResource.ARTIST, query, paging).map(Metadata::getArtistList);
 *     }
 * }
 * }</pre>
 *
 * <p>Each publisher is cold, i.e. the request is sent when, and each time, it is subscribed, and emits at most one
 * item. Invalid arguments are thrown, not signalled; failures of the request, including
 * {@link MusicbrainzWs2ResponseException}s, are signalled with {@link org.reactivestreams.Subscriber#onError(Throwable)}.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API/Search">MusicBrainz API / Search</a>
 */
public interface MusicbrainzWs2ReactiveSearchClient {

    /**
     * Searches the specified resource with the specified query.
     *
     * @param resource the resource to search.
     * @param query    the search query, in Lucene syntax, e.g. {@code artist:nirvana AND country:US}; must not be
     *                 {@code null} nor blank.
     * @param paging   the limit and offset; {@code null} for the server's defaults
     *                 ({@value MusicbrainzWs2Paging#DEFAULT_LIMIT} entries from offset {@code 0}).
     * @return a publisher of the response; the matching list, e.g. {@link Metadata#getArtistList()}, carries the entries, the total
     * {@code count}, and the {@code offset}.
     */
    Publisher<Metadata> search(SearchResource resource, String query, MusicbrainzWs2Paging paging);

    /**
     * Searches artists with the specified query.
     *
     * @param query  the search query, in Lucene syntax, e.g. {@code nirvana} or {@code artist:nirvana AND type:group};
     *               must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching artists, each with its MBID ({@code id}) and score ({@code ext:score}).
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<ArtistList> searchArtists(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.ARTIST, query, paging), Metadata::getArtistList);
    }

    /**
     * Searches annotations with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching annotations, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<AnnotationList> searchAnnotations(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.ANNOTATION, query, paging), Metadata::getAnnotationList);
    }

    /**
     * Searches areas with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching areas, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<AreaList> searchAreas(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.AREA, query, paging), Metadata::getAreaList);
    }

    /**
     * Searches cdstubs with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching cdstubs, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<CdstubList> searchCdstubs(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.CDSTUB, query, paging), Metadata::getCdstubList);
    }

    /**
     * Searches events with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching events, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<EventList> searchEvents(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.EVENT, query, paging), Metadata::getEventList);
    }

    /**
     * Searches instruments with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching instruments, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<InstrumentList> searchInstruments(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.INSTRUMENT, query, paging), Metadata::getInstrumentList);
    }

    /**
     * Searches labels with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching labels, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<LabelList> searchLabels(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.LABEL, query, paging), Metadata::getLabelList);
    }

    /**
     * Searches places with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching places, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<PlaceList> searchPlaces(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.PLACE, query, paging), Metadata::getPlaceList);
    }

    /**
     * Searches recordings with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching recordings, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<RecordingList> searchRecordings(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.RECORDING, query, paging), Metadata::getRecordingList);
    }

    /**
     * Searches releases with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching releases, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<ReleaseList> searchReleases(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.RELEASE, query, paging), Metadata::getReleaseList);
    }

    /**
     * Searches release groups with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching release groups, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<ReleaseGroupList> searchReleaseGroups(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.RELEASE_GROUP, query, paging), Metadata::getReleaseGroupList);
    }

    /**
     * Searches series with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching series, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<SeriesList> searchSeries(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.SERIES, query, paging), Metadata::getSeriesList);
    }

    /**
     * Searches tags with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching tags, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<TagList> searchTags(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.TAG, query, paging), Metadata::getTagList);
    }

    /**
     * Searches urls with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching urls, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<UrlList> searchUrls(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.URL, query, paging), Metadata::getUrlList);
    }

    /**
     * Searches works with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of matching works, with the total {@code count} and the {@code offset}.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default Publisher<WorkList> searchWorks(final String query, final MusicbrainzWs2Paging paging) {
        return MusicbrainzWs2Publishers.map(search(SearchResource.WORK, query, paging), Metadata::getWorkList);
    }
}
