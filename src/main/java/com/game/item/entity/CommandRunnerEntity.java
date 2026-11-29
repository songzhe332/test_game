package com.game.item.entity;

import java.util.function.Function;

public class CommandRunnerEntity extends ItemEntity implements Executable{
    public CommandRunnerEntity(String id) {
        super(id);
    }

    @Override
    public void execute(Function<?,?> func) {
        func.apply(null);
    }
}
