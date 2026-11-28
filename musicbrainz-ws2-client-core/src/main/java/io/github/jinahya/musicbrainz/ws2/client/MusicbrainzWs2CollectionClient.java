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

        /**
         * The {@code areas}, i.e. {@code /ws/2/collection/{mbid}/areas}.
         */
        AREAS("areas"),
        /**
         * The {@code artists}, i.e. {@code /ws/2/collection/{mbid}/artists}.
         */
        ARTISTS("artists"),
        /**
         * The {@code events}, i.e. {@code /ws/2/collection/{mbid}/events}.
         */
        EVENTS("events"),
        /**
         * The {@code instruments}, i.e. {@code /ws/2/collection/{mbid}/instruments}.
         */
        INSTRUMENTS("instruments"),
        /**
         * The {@code labels}, i.e. {@code /ws/2/collection/{mbid}/labels}.
         */
        LABELS("labels"),
        /**
         * The {@code places}, i.e. {@code /ws/2/collection/{mbid}/places}.
         */
        PLACES("places"),
        /**
         * The {@code recordings}, i.e. {@code /ws/2/collection/{mbid}/recordings}.
         */
        RECORDINGS("recordings"),
        /**
         * The {@code releases}, i.e. {@code /ws/2/collection/{mbid}/releases}.
         */
        RELEASES("releases"),
        /**
         * The {@code release-groups}, i.e. {@code /ws/2/collection/{mbid}/release-groups}.
         */
        RELEASE_GROUPS("release-groups"),
        /**
         * The {@code series}, i.e. {@code /ws/2/collection/{mbid}/series}.
         */
        SERIES("series"),
        /**
         * The {@code works}, i.e. {@code /ws/2/collection/{mbid}/works}.
         */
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

        /**
         * Collections containing the {@code area}, i.e. {@code /ws/2/collection?area={mbid}}.
         */
        AREA("area"),
        /**
         * Collections containing the {@code artist}, i.e. {@code /ws/2/collection?artist={mbid}}.
         */
        ARTIST("artist"),
        /**
         * Collections containing the {@code event}, i.e. {@code /ws/2/collection?event={mbid}}.
         */
        EVENT("event"),
        /**
         * Collections containing the {@code label}, i.e. {@code /ws/2/collection?label={mbid}}.
         */
        LABEL("label"),
        /**
         * Collections containing the {@code place}, i.e. {@code /ws/2/collection?place={mbid}}.
         */
        PLACE("place"),
        /**
         * Collections containing the {@code recording}, i.e. {@code /ws/2/collection?recording={mbid}}.
         */
        RECORDING("recording"),
        /**
         * Collections containing the {@code release}, i.e. {@code /ws/2/collection?release={mbid}}.
         */
        RELEASE("release"),
        /**
         * Collections containing the {@code release-group}, i.e. {@code /ws/2/collection?release-group={mbid}}.
         */
        RELEASE_GROUP("release-group"),
        /**
         * Collections containing the {@code work}, i.e. {@code /ws/2/collection?work={mbid}}.
         */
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
