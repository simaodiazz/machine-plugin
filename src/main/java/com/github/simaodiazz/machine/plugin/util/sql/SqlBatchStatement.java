package com.github.simaodiazz.machine.plugin.util.sql;

import org.jetbrains.annotations.ApiStatus;

import java.sql.PreparedStatement;
import java.sql.SQLException;

@ApiStatus.Internal
public final class SqlBatchStatement extends SqlStatement {

    public SqlBatchStatement(PreparedStatement statement) {
        super(statement);
    }

    public void add() {
        try {
            statement.addBatch();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void execute() {
        try {
            statement.executeBatch();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
