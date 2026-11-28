package io.github.jinahya.musicbrainz.ws2.client;

import org.musicbrainz.mmd2.ArtistList;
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
     * The minimum value of the {@code limit} parameter of a search, which is {@value}.
     */
    int MIN_SEARCH_LIMIT = 1;

    /**
     * The maximum value of the {@code limit} parameter of a search, which is {@value}.
     */
    int MAX_SEARCH_LIMIT = 100;

    /**
     * The value the server uses when the {@code limit} parameter of a search is omitted, which is {@value}.
     */
    int DEFAULT_SEARCH_LIMIT = 25;

    /**
     * Searches the specified resource with the specified query.
     *
     * @param resource the resource to search.
     * @param query    the search query, in Lucene syntax, e.g. {@code artist:nirvana AND country:US}; must not be
     *                 {@code null} nor blank.
     * @param limit    the maximum number of entries to return, between {@value #MIN_SEARCH_LIMIT} and
     *                 {@value #MAX_SEARCH_LIMIT}; {@code null} for the server's default
     *                 ({@value #DEFAULT_SEARCH_LIMIT}).
     * @param offset   the number of entries to skip; must not be negative; {@code null} for {@code 0}.
     * @return the response; the matching list, e.g. {@link Metadata#getArtistList()}, carries the entries, the total
     * {@code count}, and the {@code offset}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    Metadata search(SearchResource resource, String query, Integer limit, Integer offset) throws IOException;

    /**
     * Searches artists with the specified query.
     *
     * @param query  the search query, in Lucene syntax, e.g. {@code nirvana} or {@code artist:nirvana AND type:group};
     *               must not be {@code null} nor blank.
     * @param limit  the maximum number of entries to return, between {@value #MIN_SEARCH_LIMIT} and
     *               {@value #MAX_SEARCH_LIMIT}; {@code null} for the server's default ({@value #DEFAULT_SEARCH_LIMIT}).
     * @param offset the number of entries to skip; must not be negative; {@code null} for {@code 0}.
     * @return the list of matching artists, each with its MBID ({@code id}) and score ({@code ext:score}).
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     * @see #search(SearchResource, String, Integer, Integer)
     */
    default ArtistList searchArtists(final String query, final Integer limit, final Integer offset)
            throws IOException {
        return search(SearchResource.ARTIST, query, limit, offset).getArtistList();
    }
}
