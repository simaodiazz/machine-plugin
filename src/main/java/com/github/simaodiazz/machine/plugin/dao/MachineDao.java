package com.github.simaodiazz.machine.plugin.dao;

import com.github.simaodiazz.machine.plugin.dao.model.Machine;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@ApiStatus.Internal
public interface MachineDao {

    void save(@NotNull Machine machine);

    @NotNull CompletableFuture<Void> saveAsync(@NotNull Machine machine);

    void saveLater(@NotNull Machine machine);

    @NotNull CompletableFuture<Void> saveLaterAsync(@NotNull Machine machine);

    @Nullable Machine find(long id);

    @NotNull CompletableFuture<Machine> findAsync(long id);

    @Nullable @UnmodifiableView
    List<Machine> chunk(@NotNull Machine machine);

    @NotNull
    CompletableFuture<@UnmodifiableView List<Machine>> chunkAsync(@NotNull Machine machine);

    @Nullable @UnmodifiableView
    List<Machine> nearby(@NotNull Machine machine);

    @NotNull
    CompletableFuture<@UnmodifiableView List<Machine>> nearbyAsync(@NotNull Machine machine);

    void delete(long id);

    @NotNull
    CompletableFuture<Void> deleteAsync(long id);

}
