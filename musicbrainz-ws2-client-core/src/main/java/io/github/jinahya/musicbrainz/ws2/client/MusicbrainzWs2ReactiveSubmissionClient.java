package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2SubmissionClient.*;
import org.reactivestreams.Publisher;
import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2CollectionClient.CollectionEntity;
import org.musicbrainz.mmd2.Metadata;

import java.util.Collection;
import java.util.UUID;

/**
 * A reactive client of the MusicBrainz Web Service v2 for submissions, i.e. writing tags, ratings, ISRCs, and barcodes, and
 * editing collections.
 *
 * <p>The reactive counterpart of {@link MusicbrainzWs2SubmissionClient}; see {@link MusicbrainzWs2ReactiveSearchClient}
 * for the conventions of the publishers.
 *
 * <p>Every method needs
 * {@link io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration#getAuthentication()
 * authentication}, and sends the
 * {@link io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration#getSubmissionClient()
 * client} parameter.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Submitting_data">MusicBrainz API / Submitting data</a>
 */
public interface MusicbrainzWs2ReactiveSubmissionClient {

    // ---------------------------------------------------------------------------------------------------------- post

    /**
     * Submits the specified document to the specified resource.
     *
     * @param resource the resource.
     * @param metadata the document; its shape depends on {@code resource}.
     * @return a publisher of the response, which reports the outcome, e.g. a {@code message} of {@code OK}.
     */
    Publisher<Metadata> submit(SubmissionResource resource, Metadata metadata);

    // --------------------------------------------------------------------------------------------------- collections

    /**
     * Adds the specified entities to the specified collection, i.e.
     * {@code PUT /ws/2/collection/{collection}/{entities}/{mbid};{mbid}...?client=...}; at most 400 MBIDs per
     * request.
     *
     * @param collection the MBID of the collection; owned by the authenticated editor.
     * @param entity     the type of the entities, which must be the type of the collection.
     * @param mbids      the MBIDs of the entities.
     * @return a publisher which completes, without items, when the request succeeds.
     */
    Publisher<Void> addToCollection(UUID collection, CollectionEntity entity, Collection<UUID> mbids);

    /**
     * Removes the specified entities from the specified collection, i.e.
     * {@code DELETE /ws/2/collection/{collection}/{entities}/{mbid};{mbid}...?client=...}; at most 400 MBIDs per
     * request.
     *
     * @param collection the MBID of the collection; owned by the authenticated editor.
     * @param entity     the type of the entities.
     * @param mbids      the MBIDs of the entities.
     * @return a publisher which completes, without items, when the request succeeds.
     */
    Publisher<Void> removeFromCollection(UUID collection, CollectionEntity entity, Collection<UUID> mbids);
}
