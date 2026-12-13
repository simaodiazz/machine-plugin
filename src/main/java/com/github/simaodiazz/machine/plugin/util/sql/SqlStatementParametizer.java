package com.github.simaodiazz.machine.plugin.util.sql;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
@ApiStatus.Internal
public interface SqlStatementParametizer {

    void parametize(@NotNull SqlStatement statement);

}
