package com.game.item;

import com.game.item.entity.CommandRunnerEntity;

public class CommandRunner extends EntityItem{
    private final CommandRunnerEntity commandRunnerEntity = new CommandRunnerEntity(name);
    public CommandRunner(String name) {
        super(name);
    }

    @Override
    public CommandRunnerEntity getItemEntity() {
        return commandRunnerEntity;
    }
}
