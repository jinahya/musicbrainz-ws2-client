package io.github.jinahya.musicbrainz.ws2.client;

/**
 * Options of a Disc ID lookup.
 *
 * @param toc             the table of contents, for a fuzzy match when the Disc ID itself is unknown; may be
 *                        {@code null}. To look up by the table of contents only, pass {@code "-"} as the Disc ID.
 * @param cdstubs         {@code false} to exclude CD stubs from the result ({@code cdstubs=no}); {@code null} for the
 *                        server's default, which includes them.
 * @param allMediaFormats {@code true} to match media of every format, not only CDs ({@code media-format=all}).
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#discid">MusicBrainz API / discid</a>
 */
public record MusicbrainzWs2DiscidOptions(String toc, Boolean cdstubs, boolean allMediaFormats) {

    /**
     * Options with a fuzzy match on the specified table of contents.
     *
     * @param toc the table of contents.
     * @return options with {@code toc}.
     */
    public static MusicbrainzWs2DiscidOptions ofToc(final String toc) {
        return new MusicbrainzWs2DiscidOptions(toc, null, false);
    }
}
