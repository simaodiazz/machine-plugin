package com.github.simaodiazz.machine.plugin.util;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@ApiStatus.Internal
public record BlockPosition(@NotNull UUID world, int x, int y, int z) {

    public long chunkKey() {
        return (x & 0x3FFFFFFL) << 38 | (y + 64 & 0xFFFL) << 26 | (z & 0x3FFFFFFL);
    }
}
