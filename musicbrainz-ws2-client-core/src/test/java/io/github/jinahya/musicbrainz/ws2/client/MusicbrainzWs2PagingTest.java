package io.github.jinahya.musicbrainz.ws2.client;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MusicbrainzWs2PagingTest {

    @Test
    void first__defaults() {
        assertEquals(MusicbrainzWs2Paging.of(25, 0L), MusicbrainzWs2Paging.first());
    }

    @Test
    void new__invalidLimit__throws() {
        assertThrows(IllegalArgumentException.class, () -> MusicbrainzWs2Paging.of(0, 0L));
        assertThrows(IllegalArgumentException.class, () -> MusicbrainzWs2Paging.of(101, 0L));
    }

    @Test
    void new__negativeOffset__throws() {
        assertThrows(IllegalArgumentException.class, () -> MusicbrainzWs2Paging.of(1, -1L));
    }

    @Test
    void ofPage__offsetIsPageTimesSize() {
        assertEquals(MusicbrainzWs2Paging.of(20, 60L), MusicbrainzWs2Paging.ofPage(3, 20));
        assertThrows(IllegalArgumentException.class, () -> MusicbrainzWs2Paging.ofPage(-1, 20));
    }

    @Test
    void next_previous() {
        final var paging = MusicbrainzWs2Paging.of(10, 5L);
        assertEquals(MusicbrainzWs2Paging.of(10, 15L), paging.next());
        assertEquals(MusicbrainzWs2Paging.of(10, 0L), paging.previous());
    }
}
