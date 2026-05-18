package org.tui4j.event.source;

import org.jline.keymap.BindingReader;
import org.jline.keymap.KeyMap;
import org.jline.utils.NonBlockingReader;
import org.tui4j.ShellEvent;
import org.tui4j.event.EventStream;
import org.tui4j.key.Key;

import java.util.Arrays;

public class KeyReader implements EventStream.Source {

    private final BindingReader reader;
    private final KeyMap<Key> bindings = new KeyMap<>();


    public KeyReader(final NonBlockingReader nonBlockingReader) {
        this.reader = new BindingReader(nonBlockingReader);
        this.initBindings();
    }

    private void initBindings() {
        Arrays.stream(Key.values())
                .forEach(key -> bindings.bind(key, key.value()));
    }

    @Override
    public ShellEvent poll() {
        return new ShellEvent.KeyHit(this.reader.readBinding(this.bindings));
    }
}
