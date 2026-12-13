package com.github.simaodiazz.machine.plugin.dao.exception;

import org.jetbrains.annotations.NotNull;

public final class MachineDaoException extends RuntimeException {

    public MachineDaoException(@NotNull Throwable cause) {
        super(cause);
    }
}
