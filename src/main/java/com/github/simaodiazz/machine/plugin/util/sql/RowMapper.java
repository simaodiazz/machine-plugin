package com.github.simaodiazz.machine.plugin.util.sql;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;

import java.util.ArrayList;
import java.util.List;

@ApiStatus.Internal
public interface RowMapper<T> {

    T map(@NotNull SqlResultSet result);

    @NotNull @UnmodifiableView
    default List<T> mapAll(@NotNull SqlResultSet result) {
        List<T> list = new ArrayList<>();
        while (result.next()) {
            final T mapped = map(result);
            list.add(mapped);
        }
        return list;
    }
}
