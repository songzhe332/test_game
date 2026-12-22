package com.game.registry;

import com.game.entity.Entity;
import com.game.item.Item;

public class Registries {
    public static final Registry<Entity> ENTITIES = newRegistry();
    public static final Registry<Item> ITEMS = newRegistry();
    public static <T> Registry<T> newRegistry(){
        return new Registry<>();
    }
}
