package com.github.simaodiazz.machine.plugin.runtime;

import com.github.simaodiazz.machine.plugin.dao.model.Machine;
import org.jetbrains.annotations.NotNull;

public interface MachineRuntime {

    void active(@NotNull Machine machine);

    void deactivate(@NotNull Machine machine);

}
