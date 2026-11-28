package io.github.jinahya.musicbrainz.ws2.client;

import org.musicbrainz.mmd2.CollectionList;
import org.musicbrainz.mmd2.Metadata;

import java.io.IOException;
import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

/**
 * A client of the MusicBrainz Web Service v2 for reading collections, i.e. lists of entities kept by editors.
 *
 * <p>Private collections, and the collections of the authenticated editor, need
 * {@link io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration#getAuthentication()
 * authentication}. Adding to and removing from collections is in {@link MusicbrainzWs2SubmissionClient}.
 *
 * <p>In every method, {@code includes} may be {@code null} or empty for no {@code inc} parameter, and {@code paging}
 * may be {@code null} for the server's defaults.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#collections">MusicBrainz API / Collections</a>
 */
public interface MusicbrainzWs2CollectionClient {

    // ------------------------------------------------------------------------------------------------------- entities

    /**
     * Types of entities a collection may contain; the path segments of {@code /ws/2/collection/{mbid}/{entities}}.
     */
    enum CollectionEntity {

        AREAS("areas"),
        ARTISTS("artists"),
        EVENTS("events"),
        INSTRUMENTS("instruments"),
        LABELS("labels"),
        PLACES("places"),
        RECORDINGS("recordings"),
        RELEASES("releases"),
        RELEASE_GROUPS("release-groups"),
        SERIES("series"),
        WORKS("works");

        CollectionEntity(final String path) {
            this.path = Objects.requireNonNull(path, "path is null");
        }

        /**
         * Returns the path segment of this entity type, e.g. {@code release-groups}.
         *
         * @return the path segment of this entity type.
         */
        public String path() {
            return path;
        }

        private final String path;
    }

    /**
     * Entities whose containing collections can be browsed, i.e. {@code GET /ws/2/collection?{entity}={mbid}}.
     */
    enum CollectionsBy {

        AREA("area"),
        ARTIST("artist"),
        EVENT("event"),
        LABEL("label"),
        PLACE("place"),
        RECORDING("recording"),
        RELEASE("release"),
        RELEASE_GROUP("release-group"),
        WORK("work");

        CollectionsBy(final String parameter) {
            this.parameter = Objects.requireNonNull(parameter, "parameter is null");
        }

        /**
         * Returns the name of the query parameter, e.g. {@code release-group}.
         *
         * @return the name of the query parameter.
         */
        public String parameter() {
            return parameter;
        }

        private final String parameter;
    }

    // --------------------------------------------------------------------------------------------------------- lookup

    /**
     * Looks up the collection of the specified MBID, i.e. {@code GET /ws/2/collection/{mbid}}.
     *
     * @param mbid     the MBID of the collection.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return the response; the collection is {@link Metadata#getCollection()}.
     * @throws IOException if an I/O error occurs, or the server responds with an error, e.g. {@code 404}.
     */
    Metadata lookupCollection(UUID mbid, Collection<MusicbrainzWs2Include> includes) throws IOException;

    /**
     * Lists the entities of the specified type in the specified collection, i.e.
     * {@code GET /ws/2/collection/{mbid}/{entities}}.
     *
     * @param mbid     the MBID of the collection.
     * @param entity   the type of the entities.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the response; the entries are in the matching list, e.g. {@link Metadata#getReleaseList()}, within
     * {@link Metadata#getCollection()}.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    Metadata browseCollectionContents(UUID mbid, CollectionEntity entity, Collection<MusicbrainzWs2Include> includes,
                                      MusicbrainzWs2Paging paging)
            throws IOException;

    // --------------------------------------------------------------------------------------------------------- browse

    /**
     * Browses the collections of the specified editor, i.e. {@code GET /ws/2/collection?editor={editor}}; only public
     * collections unless authenticated as that editor.
     *
     * @param editor   the name of the editor.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#USER_COLLECTIONS}; may be {@code null}
     *                 or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of collections.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    CollectionList browseCollectionsByEditor(String editor, Collection<MusicbrainzWs2Include> includes,
                                             MusicbrainzWs2Paging paging)
            throws IOException;

    /**
     * Browses the collections containing the specified entity, i.e. {@code GET /ws/2/collection?{entity}={mbid}}.
     *
     * @param by       the type of the entity.
     * @param mbid     the MBID of the entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return the list of collections.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    CollectionList browseCollectionsContaining(CollectionsBy by, UUID mbid, Collection<MusicbrainzWs2Include> includes,
                                               MusicbrainzWs2Paging paging)
            throws IOException;
}
