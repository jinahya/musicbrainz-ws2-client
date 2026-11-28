package io.github.jinahya.musicbrainz.ws2.client;

import io.github.jinahya.musicbrainz.ws2.client.configuration.MusicbrainzWs2ClientConfiguration;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import org.musicbrainz.mmd2.CollectionList;
import org.musicbrainz.mmd2.GenreList;
import org.musicbrainz.mmd2.Metadata;
import org.musicbrainz.mmd2.ObjectFactory;
import org.musicbrainz.mmd2.UrlList;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * An abstract client which does everything but the HTTP exchange itself: request URIs, the {@code User-Agent}, the
 * rate limit, status checking, and unmarshalling. A transport implements {@link #execute(URI, String)} only.
 */
public abstract class AbstractMusicbrainzWs2Client implements MusicbrainzWs2Client {

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * The {@code Accept} value of every request.
     */
    protected static final String ACCEPT = "application/xml";

    /**
     * A response of an HTTP exchange.
     *
     * @param statusCode  the status code.
     * @param contentType the {@code Content-Type}; may be {@code null}.
     * @param body        the body; never {@code null}.
     */
    protected record Response(int statusCode, String contentType, byte[] body) {

        /**
         * Creates a new instance.
         */
        public Response {
            Objects.requireNonNull(body, "body is null");
        }
    }

    // -----------------------------------------------------------------------------------------------------------------

    private static final class JaxbContextHolder {

        private static final JAXBContext INSTANCE;

        static {
            try {
                INSTANCE = JAXBContext.newInstance(ObjectFactory.class);
            } catch (final JAXBException jaxbe) {
                throw new ExceptionInInitializerError(jaxbe);
            }
        }

        private JaxbContextHolder() {
            throw new AssertionError("instantiation is not allowed");
        }
    }

    // ---------------------------------------------------------------------------------------------------- CONSTRUCTORS

    /**
     * Creates a new instance with the specified configuration.
     *
     * @param configuration the configuration.
     */
    protected AbstractMusicbrainzWs2Client(final MusicbrainzWs2ClientConfiguration configuration) {
        super();
        this.configuration = Objects.requireNonNull(configuration, "configuration is null");
    }

    // ---------------------------------------------------------------------------------------------------------- search

    @Override
    public Metadata search(final SearchResource resource, final String query, final MusicbrainzWs2Paging paging)
            throws IOException {
        Objects.requireNonNull(resource, "resource is null");
        if (Objects.requireNonNull(query, "query is null").isBlank()) {
            throw new IllegalArgumentException("query is blank");
        }
        final var parameters = new LinkedHashMap<String, Object>();
        parameters.put("query", query);
        if (paging != null) {
            parameters.put("limit", paging.limit());
            parameters.put("offset", paging.offset());
        }
        return get(resource.path(), parameters);
    }

    // ---------------------------------------------------------------------------------------------------------- lookup

    @Override
    public Metadata lookup(final LookupResource resource, final UUID mbid,
                           final Collection<MusicbrainzWs2Include> includes, final MusicbrainzWs2ReleaseFilter filter)
            throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public Metadata lookup(final IdentifierResource resource, final String identifier,
                           final Collection<MusicbrainzWs2Include> includes) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public Metadata lookupDiscid(final String discid, final MusicbrainzWs2DiscidOptions options,
                                 final Collection<MusicbrainzWs2Include> includes) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public Metadata lookupByResource(final URI resource, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public UrlList lookupUrls(final Collection<URI> resources, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    // ---------------------------------------------------------------------------------------------------------- browse

    @Override
    public Metadata browse(final BrowseBy by, final UUID mbid, final Collection<MusicbrainzWs2Include> includes,
                           final MusicbrainzWs2ReleaseFilter filter, final MusicbrainzWs2Paging paging)
            throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public GenreList browseAllGenres(final MusicbrainzWs2Paging paging) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    // ----------------------------------------------------------------------------------------------------- collection

    @Override
    public Metadata lookupCollection(final UUID mbid, final Collection<MusicbrainzWs2Include> includes)
            throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public Metadata browseCollectionContents(final UUID mbid, final CollectionEntity entity,
                                             final Collection<MusicbrainzWs2Include> includes,
                                             final MusicbrainzWs2Paging paging) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public CollectionList browseCollectionsByEditor(final String editor,
                                                    final Collection<MusicbrainzWs2Include> includes,
                                                    final MusicbrainzWs2Paging paging) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public CollectionList browseCollectionsContaining(final CollectionsBy by, final UUID mbid,
                                                      final Collection<MusicbrainzWs2Include> includes,
                                                      final MusicbrainzWs2Paging paging) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    // ----------------------------------------------------------------------------------------------------- submission

    @Override
    public Metadata submit(final SubmissionResource resource, final Metadata metadata) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public void addToCollection(final UUID collection, final CollectionEntity entity, final Collection<UUID> mbids)
            throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public void removeFromCollection(final UUID collection, final CollectionEntity entity,
                                     final Collection<UUID> mbids) throws IOException {
        throw new UnsupportedOperationException("not implemented yet");
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * Sends a {@code GET} request to the specified path, relative to {@link MusicbrainzWs2ClientConfiguration#getBaseUri()
     * the base URI}, with the specified query parameters, and returns the unmarshalled response.
     *
     * @param path       the path, e.g. {@code artist} or {@code artist/5b11f4ce-a62d-471e-81fc-a69a8278c7da}.
     * @param parameters the query parameters, in order.
     * @return the unmarshalled response.
     * @throws IOException if an I/O error occurs, or the server responds with a status other than {@code 200}.
     */
    protected Metadata get(final String path, final Map<String, ?> parameters) throws IOException {
        final var uri = uri(path, parameters);
        final var maxRetries = configuration.getMaxRetries();
        var backoff = configuration.getRetryBackoff();
        for (int retry = 0; ; retry++) {
            awaitRequestInterval();
            final var response = execute(uri, configuration.getUserAgent());
            if (response.statusCode() == 200) {
                return unmarshal(response.body());
            }
            final var exception = new MusicbrainzWs2ResponseException(
                    response.statusCode(),
                    response.contentType(),
                    new String(response.body(), StandardCharsets.UTF_8)
            );
            if (!exception.isServiceUnavailable() || retry >= maxRetries) {
                throw exception;
            }
            sleep(backoff);
            backoff = backoff.multipliedBy(2L);
        }
    }

    private static void sleep(final java.time.Duration duration) throws InterruptedIOException {
        if (duration.isZero()) {
            return;
        }
        try {
            Thread.sleep(duration.toMillis(), duration.toNanosPart() % 1_000_000);
        } catch (final InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted while backing off");
        }
    }

    /**
     * Executes a {@code GET} request to the specified URI, with the specified {@code User-Agent} and an {@code Accept}
     * of {@value #ACCEPT}, and returns the response, whatever its status is.
     *
     * @param uri       the request URI.
     * @param userAgent the {@code User-Agent} value.
     * @return the response.
     * @throws IOException if an I/O error occurs.
     */
    protected abstract Response execute(URI uri, String userAgent) throws IOException;

    // -----------------------------------------------------------------------------------------------------------------

    URI uri(final String path, final Map<String, ?> parameters) {
        final var base = configuration.getBaseUri().resolve(Objects.requireNonNull(path, "path is null"));
        if (parameters == null || parameters.isEmpty()) {
            return base;
        }
        return URI.create(base + "?" + parameters.entrySet().stream()
                .map(e -> encode(e.getKey()) + '=' + encode(String.valueOf(e.getValue())))
                .collect(Collectors.joining("&")));
    }

    private static String encode(final String value) {
        // URLEncoder encodes a space as '+'; use '%20', which is unambiguous in a Lucene query.
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }

    private synchronized void awaitRequestInterval() throws InterruptedIOException {
        final var interval = configuration.getRequestInterval().toNanos();
        var remaining = nextRequestNanos - System.nanoTime();
        try {
            while (remaining > 0L) {
                Thread.sleep(remaining / 1_000_000L, (int) (remaining % 1_000_000L));
                remaining = nextRequestNanos - System.nanoTime();
            }
        } catch (final InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted while waiting for the request interval");
        }
        nextRequestNanos = System.nanoTime() + interval;
    }

    private static Metadata unmarshal(final byte[] body) throws IOException {
        try {
            return (Metadata) JaxbContextHolder.INSTANCE.createUnmarshaller()
                    .unmarshal(new ByteArrayInputStream(body));
        } catch (final JAXBException jaxbe) {
            throw new IOException("failed to unmarshal the response", jaxbe);
        }
    }

    // -----------------------------------------------------------------------------------------------------------------

    /**
     * The configuration of this client.
     */
    protected final MusicbrainzWs2ClientConfiguration configuration;

    private long nextRequestNanos = System.nanoTime();
}
