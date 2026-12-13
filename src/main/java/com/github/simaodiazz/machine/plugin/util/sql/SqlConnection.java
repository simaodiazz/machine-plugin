package com.github.simaodiazz.machine.plugin.util.sql;

import org.intellij.lang.annotations.Language;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@ApiStatus.Internal
public final class SqlConnection implements AutoCloseable {

    private final Connection connection;

    public SqlConnection(@NotNull Connection connection) {
        this.connection = connection;
    }

    public static @NotNull SqlConnection of(@NotNull Connection connection) {
        return new SqlConnection(connection);
    }

    public static @NotNull SqlConnection from(@NotNull DataSource source) {
        try {
            final Connection connection = source.getConnection();
            return new SqlConnection(connection);
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
    }

    public @NotNull SqlSimpleStatement statement(@NotNull @Language("SQL") String command) {
        try {
            final PreparedStatement statement = connection.prepareStatement(command);
            return new SqlSimpleStatement(statement);
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
    }

    public @NotNull SqlBatchStatement batch(@NotNull @Language("SQL") String command) {
        try {
            final PreparedStatement statement = connection.prepareStatement(command);
            return new SqlBatchStatement(statement);
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    public SqlConnection setAutoCommit(boolean commit) {
        try {
            connection.setAutoCommit(commit);
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
        return this;
    }

    public SqlConnection rollback() {

        return this;
    }

    public SqlConnection commit() {
        return this;
    }

    @Override
    public void close() throws Exception {
        connection.close();
    }
}
