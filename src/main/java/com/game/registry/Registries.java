package com.game.registry;

import com.game.entity.Entity;

public class Registries {
    public static final Registry<Entity> ENTITIES = newRegistry();
    public static <T> Registry<T> newRegistry(){
        return new Registry<>();
    }
}
