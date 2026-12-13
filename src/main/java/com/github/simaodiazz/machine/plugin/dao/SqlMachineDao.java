package com.github.simaodiazz.machine.plugin.dao;

import com.github.simaodiazz.machine.plugin.dao.mapper.sql.SqlDataAdapter;
import com.github.simaodiazz.machine.plugin.dao.model.Machine;
import com.github.simaodiazz.machine.plugin.dao.model.WireConnection;
import com.github.simaodiazz.machine.plugin.util.ExecutorServiceUtil;
import com.github.simaodiazz.machine.plugin.util.sql.SqlConnection;
import com.zaxxer.hikari.HikariDataSource;
import org.intellij.lang.annotations.Language;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;

@ApiStatus.Internal
public final class SqlMachineDao implements MachineDao {

    private static final class Queries {
        private static final @Language("SQL") String INSERT = """
                INSERT INTO machines
                """;
    }

    private final Map<Class<? extends WireConnection>, SqlDataAdapter<?>> adaptersRegistry;
    private final HikariDataSource dataSource;
    private final ExecutorService executorService;
    private final int timeoutInSeconds;
    private final Queue<Machine> queue;

    public SqlMachineDao(Map<Class<? extends WireConnection>, SqlDataAdapter<?>> adaptersRegistry, HikariDataSource dataSource, ExecutorService executorService, int timeoutInSeconds, Queue<Machine> queue) {
        this.adaptersRegistry = adaptersRegistry;
        this.dataSource = dataSource;
        this.executorService = executorService;
        this.timeoutInSeconds = timeoutInSeconds;
        this.queue = queue;
    }

    @Override
    public void save(@NotNull Machine machine) {
        SqlConnection.from(dataSource)
                .setAutoCommit(false)
                .statement(Queries.INSERT)
                    .setTimeout(timeoutInSeconds)
                .execute();
    }

    @Override
    public @NotNull CompletableFuture<Void> saveAsync(@NotNull Machine machine) {
        return CompletableFuture.runAsync(() -> save(machine), executorService);
    }

    @Override
    public void saveLater(@NotNull Machine machine) {

    }

    @Override
    public @NotNull CompletableFuture<Void> saveLaterAsync(@NotNull Machine machine) {
        return CompletableFuture.runAsync();
    }

    @Override
    public @Nullable Machine find(long id) {
        return null;
    }

    @Override
    public @NotNull CompletableFuture<Machine> findAsync(long id) {
        return null;
    }

    @Override
    public @Nullable @UnmodifiableView List<Machine> chunk(@NotNull Machine machine) {
        return List.of();
    }

    @Override
    public @NotNull CompletableFuture<@UnmodifiableView List<Machine>> chunkAsync(@NotNull Machine machine) {
        return null;
    }

    @Override
    public @Nullable @UnmodifiableView List<Machine> nearby(@NotNull Machine machine) {
        return List.of();
    }

    @Override
    public @NotNull CompletableFuture<@UnmodifiableView List<Machine>> nearbyAsync(@NotNull Machine machine) {
        return null;
    }

    @Override
    public void delete(long id) {

    }

    @Override
    public @NotNull CompletableFuture<Void> deleteAsync(long id) {
        return null;
    }

    static final class Builder {

        private HikariDataSource source;
        private final Map<Class<? extends WireConnection>, SqlDataAdapter<?>> adaptersRegistry = new HashMap<>();
        private ExecutorService executorService = ExecutorServiceUtil.fixedThreadPool();
        private int timeoutInSeconds = 30;
        private Supplier<Queue<Machine>> queueSupplier = ArrayDeque::new;

        public Builder() { }

        public Builder dataSource(@NotNull HikariDataSource source) {
            this.source = source;
            return this;
        }

        public Builder adapter(@NotNull Class<? extends WireConnection> type, SqlDataAdapter<?> adapter) {
            this.adaptersRegistry.put(type, adapter);
            return this;
        }

        public Builder executorService(@NotNull ExecutorService service) {
            this.executorService = service;
            return this;
        }

        // TODO

        public @NotNull MachineDao build() {
            final var queue = queueSupplier.get();
            return new SqlMachineDao(adaptersRegistry, source, executorService, timeoutInSeconds, queue);
        }
    }
}
