package com.github.simaodiazz.machine.plugin.util.sql;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.sql.PreparedStatement;
import java.sql.SQLException;

@ApiStatus.Internal
public abstract class SqlStatement implements AutoCloseable {

    private final PreparedStatement statement;

    public SqlStatement(PreparedStatement statement) {
        this.statement = statement;
    }

    public @NotNull SqlStatement set(int index, @NotNull Object val) {
        try {
            this.statement.setObject(index, val);
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
        return this;
    }

    public SqlStatement parametize(@NotNull SqlStatementParametizer parametizer) {
        parametizer.parametize(this);
        return this;
    }

    public SqlStatement setTimeout(int duration) {
        try {
            this.statement.setQueryTimeout(duration);
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
        return this;
    }

    public abstract void execute();

    @Override
    public void close() throws Exception {
        this.statement.close();
    }
}
