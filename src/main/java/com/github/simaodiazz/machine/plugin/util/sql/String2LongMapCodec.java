package com.github.simaodiazz.machine.plugin.util.sql;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

@ApiStatus.Internal
public final class String2LongMapCodec {

    private String2LongMapCodec() {
    }

    // TODO
    public byte @NotNull [] encode(@NotNull Map<String, Long> map) {
        return null;
    }

    // TODO
    public @NotNull Map<String, Long> decode(byte @NotNull [] encoded) {
        return null;
    }
}
