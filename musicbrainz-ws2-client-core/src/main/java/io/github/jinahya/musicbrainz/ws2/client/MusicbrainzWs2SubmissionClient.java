package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2CollectionClient.CollectionEntity;
import org.musicbrainz.mmd2.Metadata;

import java.io.IOException;
import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

/**
 * A client of the MusicBrainz Web Service v2 for submissions, i.e. writing tags, ratings, ISRCs, and barcodes, and
 * editing collections.
 *
 * <p>Every method needs
 * {@link io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration#getAuthentication()
 * authentication}, and sends the
 * {@link io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration#getSubmissionClient()
 * client} parameter.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Submitting_data">MusicBrainz API / Submitting data</a>
 */
public interface MusicbrainzWs2SubmissionClient {

    // ---------------------------------------------------------------------------------------------------------- post

    /**
     * Endpoints which accept an XML document, i.e. {@code POST /ws/2/{resource}?client=...}.
     */
    enum SubmissionResource {

        /**
         * The editor's tags of entities; {@code <user-tag-list>}s, with {@code vote} attributes of
         * {@code upvote}, {@code downvote}, or {@code withdraw}, within entity lists.
         */
        TAG("tag"),

        /**
         * The editor's ratings of entities; {@code <user-rating>}s, from {@code 0} to {@code 100}, within entity lists.
         */
        RATING("rating"),

        /**
         * ISRCs of recordings; {@code <isrc-list>}s within a {@code <recording-list>}.
         */
        RECORDING("recording"),

        /**
         * Barcodes of releases; {@code <barcode>}s within a {@code <release-list>}.
         */
        RELEASE("release");

        SubmissionResource(final String path) {
            this.path = Objects.requireNonNull(path, "path is null");
        }

        /**
         * Returns the path segment of this resource, e.g. {@code rating}.
         *
         * @return the path segment of this resource.
         */
        public String path() {
            return path;
        }

        private final String path;
    }

    /**
     * Submits the specified document to the specified resource.
     *
     * @param resource the resource.
     * @param metadata the document; its shape depends on {@code resource}.
     * @return the response, which reports the outcome, e.g. a {@code message} of {@code OK}.
     * @throws IOException if an I/O error occurs, or the server responds with an error, e.g. {@code 401}.
     */
    Metadata submit(SubmissionResource resource, Metadata metadata) throws IOException;

    // --------------------------------------------------------------------------------------------------- collections

    /**
     * Adds the specified entities to the specified collection, i.e.
     * {@code PUT /ws/2/collection/{collection}/{entities}/{mbid};{mbid}...?client=...}; at most 400 MBIDs per
     * request.
     *
     * @param collection the MBID of the collection; owned by the authenticated editor.
     * @param entity     the type of the entities, which must be the type of the collection.
     * @param mbids      the MBIDs of the entities.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    void addToCollection(UUID collection, CollectionEntity entity, Collection<UUID> mbids) throws IOException;

    /**
     * Removes the specified entities from the specified collection, i.e.
     * {@code DELETE /ws/2/collection/{collection}/{entities}/{mbid};{mbid}...?client=...}; at most 400 MBIDs per
     * request.
     *
     * @param collection the MBID of the collection; owned by the authenticated editor.
     * @param entity     the type of the entities.
     * @param mbids      the MBIDs of the entities.
     * @throws IOException if an I/O error occurs, or the server responds with an error.
     */
    void removeFromCollection(UUID collection, CollectionEntity entity, Collection<UUID> mbids) throws IOException;
}
