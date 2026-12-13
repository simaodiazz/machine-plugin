package com.github.simaodiazz.machine.plugin.util.sql;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@ApiStatus.Internal
public final class SqlResultSet implements AutoCloseable {

    private final ResultSet resultSet;

    public SqlResultSet(ResultSet resultSet) {
        this.resultSet = resultSet;
    }

    public <T> @NotNull T get(int index, Class<T> type) {
        try {
            return resultSet.getObject(index, type);
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
    }

    public <T> @NotNull T map(@NotNull RowMapper<T> mapper) {
        return mapper.map(this);
    }

    public <T> @NotNull List<T> mapAll(@NotNull RowMapper<T> mapper) {
        return mapper.mapAll(this);
    }

    public boolean next() {
        try {
            return resultSet.next();
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public void close() throws Exception {
        resultSet.close();
    }
}
