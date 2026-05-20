package org.tui4j.support;

import java.util.function.Function;

public sealed interface Result<T, E extends Exception> {

    T unwrap() throws E;

    <U> Result<U, E> map(Function<T, U> fn);

    <U> Result<U, E> andThen(Function<T, Result<U, E>> fn);


    boolean isOk();

    boolean isErr();

    record Ok<T, E extends Exception>(T value) implements Result<T, E> {
        public Ok {
            if (value == null) {
                throw new IllegalArgumentException("value cannot be null");
            }
        }

        @Override
        public T unwrap() throws E {
            return this.value;
        }

        @Override
        public <U> Result<U, E> map(Function<T, U> fn) {
            return Result.ok(fn.apply(this.value));
        }

        @Override
        public <U> Result<U, E> andThen(Function<T, Result<U, E>> fn) {
            return fn.apply(this.value);
        }


        @Override
        public boolean isOk() {
            return true;
        }

        @Override
        public boolean isErr() {
            return false;
        }
    }

    record Err<T, E extends Exception>(E error) implements Result<T, E> {
        public Err {
            if (error == null) {
                throw new IllegalArgumentException("error cannot be null");
            }
        }

        @Override
        public T unwrap() throws E {
            throw this.error();
        }

        @Override
        public <U> Result<U, E> map(Function<T, U> fn) {
            return Result.err(this.error);
        }

        @Override
        public <U> Result<U, E> andThen(Function<T, Result<U, E>> fn) {
            return Result.err(this.error);
        }

        @Override
        public boolean isOk() {
            return false;
        }

        @Override
        public boolean isErr() {
            return true;
        }
    }

    record Void() {
        public static final Void INSTANCE = new Void();
    }


    static <T, E extends Exception> Result<T, E> ok(final T value) {
        return new Ok<>(value);
    }

    static <E extends Exception> Result<Void, E> empty() {
        return new Ok<>(Void.INSTANCE);
    }

    static <T, E extends Exception> Result<T, E> err(final E error) {
        return new Err<>(error);
    }


    @FunctionalInterface
    interface ThrowingSupplier<T, E extends Exception> {
        T execute() throws E;
    }

    @FunctionalInterface
    interface ThrowingVoidSupplier<E extends Exception> {
        void execute() throws E;
    }

    static <T, E extends Exception> Result<T, E> catching(
            final Class<E> eClass,
            final ThrowingSupplier<T, E> fn
    ) {
        try {
            return Result.ok(fn.execute());
        } catch (final Exception checkedException) {
            if (eClass.isInstance(checkedException)) {
                return Result.err(eClass.cast(checkedException));
            }

            throw new RuntimeException(checkedException);
        }
    }

    static <E extends Exception> Result<Result.Void, E> catching(
            final Class<E> eClass,
            final ThrowingVoidSupplier<E> fn
    ) {
        try {
            fn.execute();
            return Result.empty();
        } catch (final Exception exception) {
            if (eClass.isInstance(exception)) {
                return Result.err(eClass.cast(exception));
            }

            throw new RuntimeException(exception);
        }
    }

}