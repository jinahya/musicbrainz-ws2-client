package io.github.jinahya.musicbrainz.ws2.client;

import org.junit.jupiter.api.Test;


import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.reactivestreams.FlowAdapters;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import java.util.concurrent.SubmissionPublisher;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class MusicbrainzWs2PublishersTest {

    private static <T> CompletableFuture<List<T>> collect(final Publisher<T> publisher) {
        final var future = new CompletableFuture<List<T>>();
        final var items = new java.util.ArrayList<T>();
        publisher.subscribe(new Subscriber<>() {
            @Override
            public void onSubscribe(final Subscription subscription) {
                subscription.request(Long.MAX_VALUE);
            }

            @Override
            public void onNext(final T item) {
                items.add(item);
            }

            @Override
            public void onError(final Throwable throwable) {
                future.completeExceptionally(throwable);
            }

            @Override
            public void onComplete() {
                future.complete(items);
            }
        });
        return future;
    }

    @Test
    void map__mapsItems() throws Exception {
        try (var source = new SubmissionPublisher<Integer>()) {
            final var future = collect(MusicbrainzWs2Publishers.map(FlowAdapters.toPublisher(source), i -> "#" + i));
            source.submit(1);
            source.submit(2);
            source.close();
            assertEquals(List.of("#1", "#2"), future.get(5L, TimeUnit.SECONDS));
        }
    }

    @Test
    void map__mapperThrows__signalsError() throws Exception {
        try (var source = new SubmissionPublisher<Integer>()) {
            final var future = collect(MusicbrainzWs2Publishers.<Integer, String>map(FlowAdapters.toPublisher(source), i -> {
                throw new IllegalStateException("boom");
            }));
            source.submit(1);
            final var e = org.junit.jupiter.api.Assertions.assertThrows(
                    java.util.concurrent.ExecutionException.class, () -> future.get(5L, TimeUnit.SECONDS));
            assertInstanceOf(IllegalStateException.class, e.getCause());
        }
    }

    @Test
    void map__mapperReturnsNull__signalsNpe() throws Exception {
        try (var source = new SubmissionPublisher<Integer>()) {
            final var future = collect(MusicbrainzWs2Publishers.<Integer, String>map(FlowAdapters.toPublisher(source), i -> null));
            source.submit(1);
            final var e = org.junit.jupiter.api.Assertions.assertThrows(
                    java.util.concurrent.ExecutionException.class, () -> future.get(5L, TimeUnit.SECONDS));
            assertInstanceOf(NullPointerException.class, e.getCause());
        }
    }
}
