package com.github.simaodiazz.machine.plugin.util.sql;

import org.jetbrains.annotations.ApiStatus;

import java.sql.PreparedStatement;
import java.sql.SQLException;

@ApiStatus.Internal
public final class SqlSimpleStatement extends SqlStatement {

    public SqlSimpleStatement(PreparedStatement statement) {
        super(statement);
    }

    @Override
    public void execute() {
        try {
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
