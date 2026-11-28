package io.github.jinahya.musicbrainz.ws2.client.java.net.http;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2Client;
import io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration;
import io.github.jinahya.musicbrainz.ws2.client.test.MusicbrainzWs2ClientContractTest;

class MusicbrainzWs2NetHttpClientContractTest extends MusicbrainzWs2ClientContractTest {

    @Override
    protected MusicbrainzWs2Client newClient(final MusicbrainzWs2ClientConfiguration configuration) {
        return new MusicbrainzWs2NetHttpClient(configuration);
    }
}
