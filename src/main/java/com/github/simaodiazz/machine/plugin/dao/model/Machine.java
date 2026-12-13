package com.github.simaodiazz.machine.plugin.dao.model;

import com.github.simaodiazz.machine.plugin.util.BlockPosition;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;

import java.util.List;
import java.util.UUID;

public record Machine(
        long id,
        @NotNull UUID owner,
        @NotNull String type,
        @NotNull @UnmodifiableView List<WireConnection> wireConnections,
        @NotNull MachineRuntimeState runtimeState,
        @NotNull BlockPosition position
) { }
