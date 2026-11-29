package com.game.item.entity;

import java.util.function.Function;

public interface Executable {
    void execute(Function<?,?> func);
}
