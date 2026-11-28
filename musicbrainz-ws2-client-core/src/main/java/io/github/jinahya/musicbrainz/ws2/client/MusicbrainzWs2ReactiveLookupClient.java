package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.MusicbrainzWs2LookupClient.*;
import org.reactivestreams.Publisher;
import org.musicbrainz.mmd2.Artist;
import org.musicbrainz.mmd2.DefAreaElementInner;
import org.musicbrainz.mmd2.Event;
import org.musicbrainz.mmd2.Genre;
import org.musicbrainz.mmd2.Instrument;
import org.musicbrainz.mmd2.Isrc;
import org.musicbrainz.mmd2.Label;
import org.musicbrainz.mmd2.Metadata;
import org.musicbrainz.mmd2.Place;
import org.musicbrainz.mmd2.Recording;
import org.musicbrainz.mmd2.Release;
import org.musicbrainz.mmd2.ReleaseGroup;
import org.musicbrainz.mmd2.Series;
import org.musicbrainz.mmd2.Url;
import org.musicbrainz.mmd2.UrlList;
import org.musicbrainz.mmd2.Work;
import org.musicbrainz.mmd2.WorkList;

import java.net.URI;
import java.util.Collection;
import java.util.UUID;

/**
 * A reactive client of the MusicBrainz Web Service v2 for lookups, i.e. {@code GET /ws/2/{entity}/{mbid}?inc=...}, and lookups
 * by non-MBID identifiers ({@code discid}, {@code isrc}, {@code iswc}, and URLs).
 *
 * <p>The reactive counterpart of {@link MusicbrainzWs2LookupClient}; see {@link MusicbrainzWs2ReactiveSearchClient}
 * for the conventions of the publishers.
 *
 * <p>In every method, {@code includes} may be {@code null} or empty for no {@code inc} parameter, and {@code filter}
 * may be {@code null} for no {@code type} nor {@code status} parameter.
 *
 * @see <a href="https://musicbrainz.org/doc/MusicBrainz_API#Lookups">MusicBrainz API / Lookups</a>
 */
public interface MusicbrainzWs2ReactiveLookupClient {

    // ------------------------------------------------------------------------------------------------------- by MBID

    /**
     * Looks up the entity of the specified resource and MBID.
     *
     * @param resource the resource.
     * @param mbid     the MBID of the entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @param filter   the filter of the included releases or release groups, applicable with
     *                 {@link MusicbrainzWs2Include#RELEASES} or {@link MusicbrainzWs2Include#RELEASE_GROUPS}; may be
     *                 {@code null}.
     * @return a publisher of the response; the entity is in the matching property, e.g. {@link Metadata#getArtist()}.
     */
    Publisher<Metadata> lookup(LookupResource resource, UUID mbid, Collection<MusicbrainzWs2Include> includes,
                    MusicbrainzWs2ReleaseFilter filter);

    /**
     * Looks up the entity of the specified resource and MBID, with no filter.
     *
     * @param resource the resource.
     * @param mbid     the MBID of the entity.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the response.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Metadata> lookup(final LookupResource resource, final UUID mbid,
                            final Collection<MusicbrainzWs2Include> includes) {
        return lookup(resource, mbid, includes, null);
    }

    /**
     * Looks up the area of the specified MBID.
     *
     * @param mbid     the MBID of the area.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the area.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<DefAreaElementInner> lookupArea(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.AREA, mbid, includes), Metadata::getArea);
    }

    /**
     * Looks up the artist of the specified MBID.
     *
     * @param mbid     the MBID of the artist.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the artist.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Artist> lookupArtist(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.ARTIST, mbid, includes), Metadata::getArtist);
    }

    /**
     * Looks up the artist of the specified MBID, filtering its included releases or release groups.
     *
     * @param mbid     the MBID of the artist.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#RELEASE_GROUPS}.
     * @param filter   the filter; may be {@code null}.
     * @return a publisher of the artist.
     */
    default Publisher<Artist> lookupArtist(final UUID mbid, final Collection<MusicbrainzWs2Include> includes,
                                final MusicbrainzWs2ReleaseFilter filter) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.ARTIST, mbid, includes, filter), Metadata::getArtist);
    }

    /**
     * Looks up the event of the specified MBID.
     *
     * @param mbid     the MBID of the event.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the event.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Event> lookupEvent(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.EVENT, mbid, includes), Metadata::getEvent);
    }

    /**
     * Looks up the genre of the specified MBID.
     *
     * @param mbid     the MBID of the genre.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the genre.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Genre> lookupGenre(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.GENRE, mbid, includes), Metadata::getGenre);
    }

    /**
     * Looks up the instrument of the specified MBID.
     *
     * @param mbid     the MBID of the instrument.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the instrument.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Instrument> lookupInstrument(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.INSTRUMENT, mbid, includes), Metadata::getInstrument);
    }

    /**
     * Looks up the label of the specified MBID.
     *
     * @param mbid     the MBID of the label.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the label.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Label> lookupLabel(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.LABEL, mbid, includes), Metadata::getLabel);
    }

    /**
     * Looks up the label of the specified MBID, filtering its included releases.
     *
     * @param mbid     the MBID of the label.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#RELEASES}.
     * @param filter   the filter; may be {@code null}.
     * @return a publisher of the label.
     */
    default Publisher<Label> lookupLabel(final UUID mbid, final Collection<MusicbrainzWs2Include> includes,
                              final MusicbrainzWs2ReleaseFilter filter) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.LABEL, mbid, includes, filter), Metadata::getLabel);
    }

    /**
     * Looks up the place of the specified MBID.
     *
     * @param mbid     the MBID of the place.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the place.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Place> lookupPlace(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.PLACE, mbid, includes), Metadata::getPlace);
    }

    /**
     * Looks up the recording of the specified MBID.
     *
     * @param mbid     the MBID of the recording.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the recording.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Recording> lookupRecording(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.RECORDING, mbid, includes), Metadata::getRecording);
    }

    /**
     * Looks up the release of the specified MBID.
     *
     * @param mbid     the MBID of the release.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the release.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Release> lookupRelease(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.RELEASE, mbid, includes), Metadata::getRelease);
    }

    /**
     * Looks up the release group of the specified MBID.
     *
     * @param mbid     the MBID of the release group.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the release group.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<ReleaseGroup> lookupReleaseGroup(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.RELEASE_GROUP, mbid, includes), Metadata::getReleaseGroup);
    }

    /**
     * Looks up the series of the specified MBID.
     *
     * @param mbid     the MBID of the series.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the series.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Series> lookupSeries(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.SERIES, mbid, includes), Metadata::getSeries);
    }

    /**
     * Looks up the url of the specified MBID.
     *
     * @param mbid     the MBID of the url.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the url.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Url> lookupUrl(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.URL, mbid, includes), Metadata::getUrl);
    }

    /**
     * Looks up the work of the specified MBID.
     *
     * @param mbid     the MBID of the work.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the work.
     * @see #lookup(LookupResource, UUID, Collection, MusicbrainzWs2ReleaseFilter)
     */
    default Publisher<Work> lookupWork(final UUID mbid, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(LookupResource.WORK, mbid, includes), Metadata::getWork);
    }

    // ------------------------------------------------------------------------------------------------ by identifiers

    /**
     * Looks up entities by the specified non-MBID identifier.
     *
     * @param resource   the resource.
     * @param identifier the identifier, e.g. an ISRC such as {@code USGF19942501}; must not be blank.
     * @param includes   the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the response.
     */
    Publisher<Metadata> lookup(IdentifierResource resource, String identifier, Collection<MusicbrainzWs2Include> includes);

    /**
     * Looks up releases, or a CD stub, by the specified Disc ID.
     *
     * @param discid   the Disc ID.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the response; either {@link Metadata#getDisc()}, with its releases, or {@link Metadata#getCdstub()}.
     */
    default Publisher<Metadata> lookupDiscid(final String discid, final Collection<MusicbrainzWs2Include> includes) {
        return lookup(IdentifierResource.DISCID, discid, includes);
    }

    /**
     * Looks up releases, or a CD stub, by the specified Disc ID, with the specified options.
     *
     * @param discid   the Disc ID; {@code "-"} to look up by {@link MusicbrainzWs2DiscidOptions#toc() the table of
     *                 contents} only.
     * @param options  the options; may be {@code null}.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the response; {@link Metadata#getDisc()}, {@link Metadata#getCdstub()}, or, for a fuzzy match on the
     * table of contents, {@link Metadata#getReleaseList()}.
     */
    Publisher<Metadata> lookupDiscid(String discid, MusicbrainzWs2DiscidOptions options,
                          Collection<MusicbrainzWs2Include> includes);

    /**
     * Looks up recordings by the specified ISRC.
     *
     * @param isrc     the ISRC.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the ISRC, with its recordings.
     */
    default Publisher<Isrc> lookupIsrc(final String isrc, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(IdentifierResource.ISRC, isrc, includes), Metadata::getIsrc);
    }

    /**
     * Looks up works by the specified ISWC.
     *
     * @param iswc     the ISWC, e.g. {@code T-101.690.320-9}.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the list of works of the ISWC.
     */
    default Publisher<WorkList> lookupIswc(final String iswc, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookup(IdentifierResource.ISWC, iswc, includes), Metadata::getWorkList);
    }

    // ------------------------------------------------------------------------------------------------------- by URL

    /**
     * Looks up the URL entity of the specified resource, i.e. {@code GET /ws/2/url?resource={resource}}.
     *
     * @param resource the URL, e.g. {@code https://en.wikipedia.org/wiki/Nirvana_(band)}.
     * @param includes the {@code inc} values, e.g. {@link MusicbrainzWs2Include#ARTIST_RELS}; may be {@code null} or
     *                 empty.
     * @return a publisher of the response; the entity is {@link Metadata#getUrl()}.
     */
    Publisher<Metadata> lookupByResource(URI resource, Collection<MusicbrainzWs2Include> includes);

    /**
     * Looks up the URL entity of the specified resource.
     *
     * @param resource the URL.
     * @param includes the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the URL entity.
     * @see #lookupByResource(URI, Collection)
     */
    default Publisher<Url> lookupUrl(final URI resource, final Collection<MusicbrainzWs2Include> includes) {
        return MusicbrainzWs2Publishers.map(lookupByResource(resource, includes), Metadata::getUrl);
    }

    /**
     * Looks up the URL entities of the specified resources, i.e.
     * {@code GET /ws/2/url?resource={resource}&resource={resource}...}; at most 100 resources per request.
     *
     * @param resources the URLs; between 1 and 100.
     * @param includes  the {@code inc} values; may be {@code null} or empty.
     * @return a publisher of the list of URL entities which exist; resources unknown to MusicBrainz are omitted.
     */
    Publisher<UrlList> lookupUrls(Collection<URI> resources, Collection<MusicbrainzWs2Include> includes);
}
