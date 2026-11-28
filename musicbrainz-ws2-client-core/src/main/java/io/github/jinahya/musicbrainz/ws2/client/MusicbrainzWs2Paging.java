package io.github.jinahya.musicbrainz.ws2.client;

/**
 * The {@code limit} and {@code offset} parameters of searches and browses.
 *
 * <p>MusicBrainz paginates by offset only; there are no page numbers, cursors, or sort parameters. The types follow
 * those of platform abstractions (e.g. Spring Data's {@code Pageable#getPageSize()}, an {@code int}, and
 * {@code Pageable#getOffset()}, a {@code long}) so that mapping from them needs no narrowing of the offset.
 *
 * @param limit  the maximum number of entries to return, between {@value #MIN_LIMIT} and {@value #MAX_LIMIT}.
 * @param offset the number of entries to skip; never negative.
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Paging">MusicBrainz API / Paging</a>
 */
public record MusicbrainzWs2Paging(int limit, long offset) {

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * The minimum value of {@link #limit()}, which is {@value}.
     */
    public static final int MIN_LIMIT = 1;

    /**
     * The maximum value of {@link #limit()}, which is {@value}.
     */
    public static final int MAX_LIMIT = 100;

    /**
     * The value the server uses when {@code limit} is omitted, which is {@value}.
     */
    public static final int DEFAULT_LIMIT = 25;

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Returns an instance of the specified limit and offset.
     *
     * @param limit  the limit.
     * @param offset the offset.
     * @return an instance of {@code limit} and {@code offset}.
     * @throws IllegalArgumentException if {@code limit} is out of range, or {@code offset} is negative.
     */
    public static MusicbrainzWs2Paging of(final int limit, final long offset) {
        return new MusicbrainzWs2Paging(limit, offset);
    }

    /**
     * Returns an instance of the first page of the specified size.
     *
     * @param limit the limit.
     * @return an instance of {@code limit} and offset {@code 0}.
     * @throws IllegalArgumentException if {@code limit} is out of range.
     */
    public static MusicbrainzWs2Paging first(final int limit) {
        return of(limit, 0L);
    }

    /**
     * Returns an instance of the first page of {@link #DEFAULT_LIMIT the server's default size}.
     *
     * @return an instance of limit {@value #DEFAULT_LIMIT} and offset {@code 0}.
     */
    public static MusicbrainzWs2Paging first() {
        return first(DEFAULT_LIMIT);
    }

    /**
     * Returns an instance of the specified zero-based page number and page size, i.e. of limit {@code size} and
     * offset {@code page * size}; for mapping from page-based abstractions such as Spring Data's {@code Pageable}.
     *
     * @param page the zero-based page number; never negative.
     * @param size the page size.
     * @return an instance of limit {@code size} and offset {@code page * size}.
     * @throws IllegalArgumentException if {@code page} is negative, or {@code size} is out of range.
     */
    public static MusicbrainzWs2Paging ofPage(final int page, final int size) {
        if (page < 0) {
            throw new IllegalArgumentException("page(" + page + ") is negative");
        }
        return of(size, (long) page * size);
    }

    // ---------------------------------------------------------------------------------------------------- CONSTRUCTORS

    /**
     * Creates a new instance.
     *
     * @param limit  the limit.
     * @param offset the offset.
     * @throws IllegalArgumentException if {@code limit} is out of range, or {@code offset} is negative.
     */
    public MusicbrainzWs2Paging {
        if (limit < MIN_LIMIT || limit > MAX_LIMIT) {
            throw new IllegalArgumentException(
                    "limit(" + limit + ") is not between " + MIN_LIMIT + " and " + MAX_LIMIT);
        }
        if (offset < 0L) {
            throw new IllegalArgumentException("offset(" + offset + ") is negative");
        }
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Returns an instance of the next page, i.e. of the same limit and offset {@code offset + limit}.
     *
     * @return an instance of the next page.
     */
    public MusicbrainzWs2Paging next() {
        return of(limit, Math.addExact(offset, limit));
    }

    /**
     * Returns an instance of the previous page, i.e. of the same limit and offset {@code max(0, offset - limit)}.
     *
     * @return an instance of the previous page.
     */
    public MusicbrainzWs2Paging previous() {
        return of(limit, Math.max(0L, offset - limit));
    }

    /**
     * Returns an instance of the same offset and the specified limit.
     *
     * @param limit the new limit.
     * @return an instance of {@code limit} and the same offset.
     * @throws IllegalArgumentException if {@code limit} is out of range.
     */
    public MusicbrainzWs2Paging withLimit(final int limit) {
        return of(limit, offset);
    }

    /**
     * Returns an instance of the same limit and the specified offset.
     *
     * @param offset the new offset.
     * @return an instance of the same limit and {@code offset}.
     * @throws IllegalArgumentException if {@code offset} is negative.
     */
    public MusicbrainzWs2Paging withOffset(final long offset) {
        return of(limit, offset);
    }
}
