package com.github.simaodiazz.machine.plugin.runtime;

import com.github.simaodiazz.machine.plugin.dao.model.Machine;
import com.github.simaodiazz.machine.plugin.dao.model.MachineRuntimeState;
import org.jetbrains.annotations.NotNull;

public interface MachineRuntime<T extends MachineRuntimeState> {

    void active(@NotNull Machine machine);

    void deactivate(@NotNull Machine machine);

}
