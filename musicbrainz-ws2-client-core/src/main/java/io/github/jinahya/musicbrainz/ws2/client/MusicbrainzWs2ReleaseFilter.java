package io.github.jinahya.musicbrainz.ws2.client;

import java.util.Collection;
import java.util.Set;

/**
 * The {@code type} and {@code status} parameters which filter releases and release groups.
 *
 * @param types    the release group types; empty for no {@code type} parameter; never {@code null}.
 * @param statuses the release statuses; empty for no {@code status} parameter; never {@code null}.
 */
public record MusicbrainzWs2ReleaseFilter(Set<MusicbrainzWs2ReleaseType> types,
                                          Set<MusicbrainzWs2ReleaseStatus> statuses) {

    /**
     * Returns an instance of the specified types and statuses.
     *
     * @param types    the types; may be {@code null}.
     * @param statuses the statuses; may be {@code null}.
     * @return an instance of {@code types} and {@code statuses}.
     */
    public static MusicbrainzWs2ReleaseFilter of(final Collection<MusicbrainzWs2ReleaseType> types,
                                                 final Collection<MusicbrainzWs2ReleaseStatus> statuses) {
        return new MusicbrainzWs2ReleaseFilter(types == null ? Set.of() : Set.copyOf(types),
                                               statuses == null ? Set.of() : Set.copyOf(statuses));
    }

    /**
     * Returns an instance of the specified types and no statuses.
     *
     * @param types the types.
     * @return an instance of {@code types}.
     */
    public static MusicbrainzWs2ReleaseFilter ofTypes(final MusicbrainzWs2ReleaseType... types) {
        return of(Set.of(types), null);
    }

    /**
     * Returns an instance of the specified statuses and no types.
     *
     * @param statuses the statuses.
     * @return an instance of {@code statuses}.
     */
    public static MusicbrainzWs2ReleaseFilter ofStatuses(final MusicbrainzWs2ReleaseStatus... statuses) {
        return of(null, Set.of(statuses));
    }

    /**
     * Creates a new instance; the sets are copied.
     */
    public MusicbrainzWs2ReleaseFilter {
        types = Set.copyOf(types);
        statuses = Set.copyOf(statuses);
    }
}
