package com.github.simaodiazz.machine.plugin;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.logging.Level;
import java.util.logging.Logger;

@ApiStatus.Internal
public final class MachineLogger {

    interface LoggerSink {
        LoggerSink BLACK_HOLE = (_, _, _) -> { };

        void log(@NotNull Level level, @NotNull String message, @Nullable Throwable throwable);

        static @NotNull LoggerSink of(@NotNull Logger logger) {
            return logger::log;
        }
    }

    private static volatile LoggerSink sink;

    public static void setLogger(@NotNull Logger logger, boolean enabled) {
        sink = enabled ? LoggerSink.of(logger) : LoggerSink.BLACK_HOLE;
    }

    private static void log(@NotNull Level level, @NotNull String message, @Nullable Throwable throwable) {
        sink.log(level, message, throwable);
    }

    public static void info(@NotNull String message) {
        log(Level.INFO, message, null);
    }

    public static void warn(@NotNull String message) {
        log(Level.WARNING, message, null);
    }

    public static void error(@NotNull Throwable throwable) {
        final var message = throwable.getMessage();
        log(Level.SEVERE, message, throwable);
    }

    public static void error(@NotNull String message, @NotNull Throwable throwable) {
        log(Level.SEVERE, message, throwable);
    }
}
