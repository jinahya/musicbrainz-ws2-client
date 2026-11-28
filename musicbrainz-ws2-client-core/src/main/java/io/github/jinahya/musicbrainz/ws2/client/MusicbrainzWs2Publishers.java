package io.github.jinahya.musicbrainz.ws2.client;

import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

import java.util.Objects;
import java.util.function.Function;

/**
 * Minimal {@link Publisher} operators, so that this module needs no reactive library.
 */
final class MusicbrainzWs2Publishers {

    /**
     * Returns a publisher which emits the items of the specified publisher mapped with the specified function. If the
     * function throws, or returns {@code null}, the upstream subscription is cancelled and the error is signalled.
     *
     * @param source the source publisher.
     * @param mapper the function.
     * @param <T>    source item type parameter.
     * @param <R>    result item type parameter.
     * @return a publisher of mapped items.
     */
    static <T, R> Publisher<R> map(final Publisher<? extends T> source,
                                   final Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(source, "source is null");
        Objects.requireNonNull(mapper, "mapper is null");
        return subscriber -> {
            Objects.requireNonNull(subscriber, "subscriber is null");
            source.subscribe(new Subscriber<T>() {

                @Override
                public void onSubscribe(final Subscription subscription) {
                    this.subscription = subscription;
                    subscriber.onSubscribe(subscription);
                }

                @Override
                public void onNext(final T item) {
                    if (done) {
                        return;
                    }
                    final R mapped;
                    try {
                        mapped = Objects.requireNonNull(mapper.apply(item), "mapper returned null");
                    } catch (final Throwable t) {
                        done = true;
                        subscription.cancel();
                        subscriber.onError(t);
                        return;
                    }
                    subscriber.onNext(mapped);
                }

                @Override
                public void onError(final Throwable throwable) {
                    if (done) {
                        return;
                    }
                    done = true;
                    subscriber.onError(throwable);
                }

                @Override
                public void onComplete() {
                    if (done) {
                        return;
                    }
                    done = true;
                    subscriber.onComplete();
                }

                private Subscription subscription;

                private boolean done;
            });
        };
    }

    private MusicbrainzWs2Publishers() {
        throw new AssertionError("instantiation is not allowed");
    }
}
