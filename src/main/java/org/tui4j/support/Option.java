package org.tui4j.support;


public sealed interface Option<T> {

    boolean isSome();

    boolean isNone();

    T orElse(final T value);

    T unwrap();


    record None<T>() implements Option<T> {
        private static final None<?> INSTANCE = new None<>();

        @SuppressWarnings("unchecked")
        private static <T> Option<T> instance() {
            return (Option<T>) INSTANCE;
        }

        @Override
        public boolean isSome() {
            return false;
        }

        @Override
        public boolean isNone() {
            return true;
        }

        @Override
        public T orElse(T value) {
            return value;
        }

        @Override
        public T unwrap() {
            throw new IllegalStateException();
        }
    }

    record Some<T>(T value) implements Option<T> {
        public Some {
            if (value == null) {
                throw new IllegalArgumentException("value cannot be null");
            }
        }

        @Override
        public boolean isSome() {
            return true;
        }

        @Override
        public boolean isNone() {
            return false;
        }

        @Override
        public T orElse(T value) {
            return this.value;
        }

        @Override
        public T unwrap() {
            return this.value;
        }
    }

    static <T> Option<T> some(final T value) {
        return value == null ? None.instance() : new Some<>(value);
    }

    static <T> Option<T> none() {
        return None.instance();
    }


}
