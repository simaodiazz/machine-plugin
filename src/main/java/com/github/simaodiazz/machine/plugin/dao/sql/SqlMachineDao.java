package com.github.simaodiazz.machine.plugin.dao.sql;

import com.github.simaodiazz.machine.plugin.dao.MachineDao;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public abstract class SqlMachineDao implements MachineDao {

    protected final MachineRuntimeDao runtimeDao;
    protected final WireConnectionDao wireConnectionDao;

    public SqlMachineDao(MachineRuntimeDao runtimeDao, WireConnectionDao wireConnectionDao) {
        this.runtimeDao = runtimeDao;
        this.wireConnectionDao = wireConnectionDao;
    }
}
