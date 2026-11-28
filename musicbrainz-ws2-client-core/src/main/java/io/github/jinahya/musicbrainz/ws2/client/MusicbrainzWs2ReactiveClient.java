package io.github.jinahya.musicbrainz.ws2.client;

/**
 * A reactive client of the MusicBrainz Web Service v2; the reactive counterpart of {@link MusicbrainzWs2Client}.
 *
 * @see MusicbrainzWs2ReactiveSearchClient
 */
public interface MusicbrainzWs2ReactiveClient
        extends MusicbrainzWs2ReactiveSearchClient,
                MusicbrainzWs2ReactiveLookupClient,
                MusicbrainzWs2ReactiveBrowseClient,
                MusicbrainzWs2ReactiveCollectionClient,
                MusicbrainzWs2ReactiveSubmissionClient {

}
