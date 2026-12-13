package com.github.simaodiazz.machine.plugin.util;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@ApiStatus.Internal
public final class ExecutorServiceUtil {

    private ExecutorServiceUtil() {}

    public static @NotNull ExecutorService fixedThreadPool() {
        final int threads = Runtime.getRuntime().availableProcessors();
        return Executors.newFixedThreadPool(threads);
    }
}
