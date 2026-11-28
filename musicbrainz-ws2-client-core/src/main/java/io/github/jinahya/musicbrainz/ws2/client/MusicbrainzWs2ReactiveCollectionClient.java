package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2CollectionClient.*;
import org.reactivestreams.Publisher;
import org.musicbrainz.mmd2.CollectionList;
import org.musicbrainz.mmd2.Metadata;

import java.util.Collection;
import java.util.UUID;

/**
 * A reactive client of the MusicBrainz Web Service v2 for reading collections, i.e. lists of entities kept by editors.
 *
 * <p>The reactive counterpart of {@link MusicbrainzWs2CollectionClient}; see {@link MusicbrainzWs2ReactiveSearchClient}
 * for the conventions of the publishers.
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
public interface MusicbrainzWs2ReactiveCollectionClient {

    // ------------------------------------------------------------------------------------------------------- entities

    // --------------------------------------------------------------------------------------------------------- lookup

    /**
     * Looks up the collection of the specified MBID, i.e. {@code GET /ws/2/collection/{mbid}}.
     *
     * @param mbid     the MBID of the collection.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the response; the collection is {@link Metadata#getCollection()}.
     */
    Publisher<Metadata> lookupCollection(UUID mbid, Collection<MusicbrainzWs2Include> includes);

    /**
     * Lists the entities of the specified type in the specified collection, i.e.
     * {@code GET /ws/2/collection/{mbid}/{entities}}.
     *
     * @param mbid     the MBID of the collection.
     * @param entity   the type of the entities.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the response; the entries are in the matching list, e.g. {@link Metadata#getReleaseList()}, within
     * {@link Metadata#getCollection()}.
     */
    Publisher<Metadata> browseCollectionContents(UUID mbid, CollectionEntity entity, Collection<MusicbrainzWs2Include> includes,
                                      MusicbrainzWs2Paging paging);

    // --------------------------------------------------------------------------------------------------------- browse

    /**
     * Browses the collections of the specified editor, i.e. {@code GET /ws/2/collection?editor={editor}}; only public
     * collections unless authenticated as that editor.
     *
     * @param editor   the name of the editor.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#USER_COLLECTIONS}; may be {@code null}
     *                 or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of collections.
     */
    Publisher<CollectionList> browseCollectionsByEditor(String editor, Collection<MusicbrainzWs2Include> includes,
                                             MusicbrainzWs2Paging paging);

    /**
     * Browses the collections containing the specified entity, i.e. {@code GET /ws/2/collection?{entity}={mbid}}.
     *
     * @param by       the type of the entity.
     * @param mbid     the MBID of the entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param paging   the limit and offset; {@code null} for the server's defaults.
     * @return a publisher of the list of collections.
     */
    Publisher<CollectionList> browseCollectionsContaining(CollectionsBy by, UUID mbid, Collection<MusicbrainzWs2Include> includes,
                                               MusicbrainzWs2Paging paging);
}
