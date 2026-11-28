package io.github.jinahya.musicbrainz.ws2.client;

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

import java.io.IOException;
import java.util.Objects;

/**
 * A client of the MusicBrainz Web Service v2 for searches, i.e. {@code GET /ws/2/{resource}?query=...}.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API/Search">MusicBrainz API / Search</a>
 */
public interface MusicbrainzWs2SearchClient {

    /**
     * Resources that can be searched, i.e. {@code GET /ws/2/{resource}?query=...}.
     */
    enum SearchResource {

        /**
         * The {@code annotation} resource, i.e. {@code /ws/2/annotation?query=...}.
         */
        ANNOTATION("annotation"),
        /**
         * The {@code area} resource, i.e. {@code /ws/2/area?query=...}.
         */
        AREA("area"),
        /**
         * The {@code artist} resource, i.e. {@code /ws/2/artist?query=...}.
         */
        ARTIST("artist"),
        /**
         * The {@code cdstub} resource, i.e. {@code /ws/2/cdstub?query=...}.
         */
        CDSTUB("cdstub"),
        /**
         * The {@code event} resource, i.e. {@code /ws/2/event?query=...}.
         */
        EVENT("event"),
        /**
         * The {@code instrument} resource, i.e. {@code /ws/2/instrument?query=...}.
         */
        INSTRUMENT("instrument"),
        /**
         * The {@code label} resource, i.e. {@code /ws/2/label?query=...}.
         */
        LABEL("label"),
        /**
         * The {@code place} resource, i.e. {@code /ws/2/place?query=...}.
         */
        PLACE("place"),
        /**
         * The {@code recording} resource, i.e. {@code /ws/2/recording?query=...}.
         */
        RECORDING("recording"),
        /**
         * The {@code release} resource, i.e. {@code /ws/2/release?query=...}.
         */
        RELEASE("release"),
        /**
         * The {@code release-group} resource, i.e. {@code /ws/2/release-group?query=...}.
         */
        RELEASE_GROUP("release-group"),
        /**
         * The {@code series} resource, i.e. {@code /ws/2/series?query=...}.
         */
        SERIES("series"),
        /**
         * The {@code tag} resource, i.e. {@code /ws/2/tag?query=...}.
         */
        TAG("tag"),
        /**
         * The {@code url} resource, i.e. {@code /ws/2/url?query=...}.
         */
        URL("url"),
        /**
         * The {@code work} resource, i.e. {@code /ws/2/work?query=...}.
         */
        WORK("work");

        SearchResource(final String path) {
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
     * Searches the specified resource with the specified query.
     *
     * @param resource the resource to search.
     * @param query    the search query, in Lucene syntax, e.g. {@code artist:nirvana AND country:US}; must not be
     *                 {@code null} nor blank.
     * @param paging   the limit and offset; {@code null} for the server's defaults
     *                 ({@value MusicbrainzWs2Paging#DEFAULT_LIMIT} entries from offset {@code 0}).
     * @return the response; the matching list, e.g. {@link Metadata#getArtistList()}, carries the entries, the total
     * {@code count}, and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    Metadata search(SearchResource resource, String query, MusicbrainzWs2Paging paging) throws IOException;

    /**
     * Searches artists with the specified query.
     *
     * @param query  the search query, in Lucene syntax, e.g. {@code nirvana} or {@code artist:nirvana AND type:group};
     *               must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching artists, each with its MBID ({@code id}) and score ({@code ext:score}).
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default ArtistList searchArtists(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.ARTIST, query, paging).getArtistList();
    }

    /**
     * Searches annotations with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching annotations, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default AnnotationList searchAnnotations(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.ANNOTATION, query, paging).getAnnotationList();
    }

    /**
     * Searches areas with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching areas, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default AreaList searchAreas(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.AREA, query, paging).getAreaList();
    }

    /**
     * Searches cdstubs with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching cdstubs, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default CdstubList searchCdstubs(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.CDSTUB, query, paging).getCdstubList();
    }

    /**
     * Searches events with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching events, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default EventList searchEvents(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.EVENT, query, paging).getEventList();
    }

    /**
     * Searches instruments with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching instruments, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default InstrumentList searchInstruments(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.INSTRUMENT, query, paging).getInstrumentList();
    }

    /**
     * Searches labels with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching labels, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default LabelList searchLabels(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.LABEL, query, paging).getLabelList();
    }

    /**
     * Searches places with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching places, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default PlaceList searchPlaces(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.PLACE, query, paging).getPlaceList();
    }

    /**
     * Searches recordings with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching recordings, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default RecordingList searchRecordings(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.RECORDING, query, paging).getRecordingList();
    }

    /**
     * Searches releases with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching releases, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default ReleaseList searchReleases(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.RELEASE, query, paging).getReleaseList();
    }

    /**
     * Searches release groups with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching release groups, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default ReleaseGroupList searchReleaseGroups(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.RELEASE_GROUP, query, paging).getReleaseGroupList();
    }

    /**
     * Searches series with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching series, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default SeriesList searchSeries(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.SERIES, query, paging).getSeriesList();
    }

    /**
     * Searches tags with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching tags, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default TagList searchTags(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.TAG, query, paging).getTagList();
    }

    /**
     * Searches urls with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching urls, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default UrlList searchUrls(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.URL, query, paging).getUrlList();
    }

    /**
     * Searches works with the specified query.
     *
     * @param query  the search query, in Lucene syntax; must not be {@code null} nor blank.
     * @param paging the limit and offset; {@code null} for the server's defaults.
     * @return the list of matching works, with the total {@code count} and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, MusicbrainzWs2Paging)
     */
    default WorkList searchWorks(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.WORK, query, paging).getWorkList();
    }
}
