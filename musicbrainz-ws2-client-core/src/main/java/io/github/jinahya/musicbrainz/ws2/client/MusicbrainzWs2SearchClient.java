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

        ANNOTATION("annotation"),
        AREA("area"),
        ARTIST("artist"),
        CDSTUB("cdstub"),
        EVENT("event"),
        INSTRUMENT("instrument"),
        LABEL("label"),
        PLACE("place"),
        RECORDING("recording"),
        RELEASE("release"),
        RELEASE_GROUP("release-group"),
        SERIES("series"),
        TAG("tag"),
        URL("url"),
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

    default AnnotationList searchAnnotations(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.ANNOTATION, query, paging).getAnnotationList();
    }

    default AreaList searchAreas(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.AREA, query, paging).getAreaList();
    }

    default CdstubList searchCdstubs(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.CDSTUB, query, paging).getCdstubList();
    }

    default EventList searchEvents(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.EVENT, query, paging).getEventList();
    }

    default InstrumentList searchInstruments(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.INSTRUMENT, query, paging).getInstrumentList();
    }

    default LabelList searchLabels(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.LABEL, query, paging).getLabelList();
    }

    default PlaceList searchPlaces(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.PLACE, query, paging).getPlaceList();
    }

    default RecordingList searchRecordings(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.RECORDING, query, paging).getRecordingList();
    }

    default ReleaseList searchReleases(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.RELEASE, query, paging).getReleaseList();
    }

    default ReleaseGroupList searchReleaseGroups(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.RELEASE_GROUP, query, paging).getReleaseGroupList();
    }

    default SeriesList searchSeries(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.SERIES, query, paging).getSeriesList();
    }

    default TagList searchTags(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.TAG, query, paging).getTagList();
    }

    default UrlList searchUrls(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.URL, query, paging).getUrlList();
    }

    default WorkList searchWorks(final String query, final MusicbrainzWs2Paging paging) throws IOException {
        return search(SearchResource.WORK, query, paging).getWorkList();
    }
}
