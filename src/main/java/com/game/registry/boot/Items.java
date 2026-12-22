package com.game.registry.boot;

import com.game.factory.Factory;
import com.game.item.Apple;
import com.game.item.Coke;
import com.game.item.GreatApple;
import com.game.item.Item;
import com.game.registry.Registries;
import com.game.server.GameRoll;

public class Items implements Init{
    public static final Item APPLE = register(
            "apple",
            () -> new Apple("apple")
    );
    public static final Item GREAT_APPLE = register(
            "great apple",
            () -> new GreatApple("great apple")
    );
    public static final Item COKE = register(
            "coke",
            () -> new Coke("coke")
    );
    public static final Item NULL = register(
            null,
            () -> new Coke(null)
    );
    @Override
    public void init() {
        for(Item item : Registries.ITEMS.getValues()){
            GameRoll.addItem(item.copy());
        }
    }

    public void create(){
        init();
    }

    public static Item register(String id, Factory<Item> itemFactory){
        return Registries.ITEMS.register(id,itemFactory.create());
    }
}
