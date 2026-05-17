package org.tui4j.event;

import org.tui4j.Event;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class EventStream {

    private final List<Source> eventSources = new ArrayList<>();

    public void addSource(final EventStream.Source source) {
        this.eventSources.add(source);
    }

    @SuppressWarnings("preview")
    public Event poll() throws InterruptedException {

        try (var scope = StructuredTaskScope.open(
                StructuredTaskScope.Joiner.<Event>anySuccessfulResultOrThrow())) {
            for (Source source : this.eventSources) {
                scope.fork(source::poll);
            }

            return scope.join();
        }
    }


    @FunctionalInterface
    public interface Source {
        Event poll() throws InterruptedException;
    }


}
