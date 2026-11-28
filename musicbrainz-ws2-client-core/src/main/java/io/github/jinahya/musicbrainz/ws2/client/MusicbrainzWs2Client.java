package io.github.jinahya.musicbrainz.ws2.client;

/**
 * A client of the MusicBrainz Web Service v2, combining {@link MusicbrainzWs2SearchClient searches},
 * {@link MusicbrainzWs2LookupClient lookups}, and {@link MusicbrainzWs2BrowseClient browses}.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API">MusicBrainz API</a>
 */
public interface MusicbrainzWs2Client
        extends MusicbrainzWs2SearchClient,
                MusicbrainzWs2LookupClient,
                MusicbrainzWs2BrowseClient {

}
