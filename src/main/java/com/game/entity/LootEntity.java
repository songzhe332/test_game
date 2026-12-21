package com.game.entity;

import com.game.item.Item;
import com.game.server.GameRoll;

import java.util.List;

public class LootEntity extends Entity {
    public LootEntity(double health, String id) {
        super(GameRoll.getEntities().size(), EntityType.LOOT, health, id);
    }

    @Override
    public void attack(Entity target, double critValue) {
        super.attack(target, critValue);
    }

    public void setupLoot(List<Property> lootProperties){
        Item lootInLoot = getLoot();
        GameRoll.getItems().add(lootInLoot);
        lootProperties.add(new Property("loots",lootInLoot,this));
    }
}
