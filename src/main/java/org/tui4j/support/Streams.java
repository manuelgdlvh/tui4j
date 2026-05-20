package org.tui4j.support;

import java.util.Iterator;

import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class Streams {


    private Streams() {

    }

    public static <A, B, C> Stream<C> zip(
            Iterable<A> a,
            Iterable<B> b,
            BiFunction<A, B, C> zipper
    ) {

        Iterator<A> iteratorA = a.iterator();
        Iterator<B> iteratorB = b.iterator();

        Iterator<C> iteratorC = new Iterator<>() {
            @Override
            public boolean hasNext() {
                return iteratorA.hasNext() && iteratorB.hasNext();
            }

            @Override
            public C next() {
                return zipper.apply(iteratorA.next(), iteratorB.next());
            }
        };

        Spliterator<C> spliterator = Spliterators.spliteratorUnknownSize(
                iteratorC,
                Spliterator.ORDERED
        );

        return StreamSupport.stream(spliterator, false);
    }
}
