package com.game.item.divine;

import com.game.item.EntityItem;
import com.game.item.entity.DeerBowlDamageMachineEntity;
import com.game.item.entity.DisintegratorEntity;
import com.game.item.entity.ItemEntity;

public class Divine extends EntityItem {
    private Level level;
    public Divine(String name, ItemEntity itemEntity,Level level) {
        super(name,itemEntity);
        this.level = level;
    }

    public static Divine get(DivineType type){
        return switch (type){
            case DEER_BOWL_DAMAGE_MACHINE -> new DeerBowlDamageMachine(type.name,new DeerBowlDamageMachineEntity(type.name));
            case DISINTEGRATOR -> new Disintegrator(type.name,new DisintegratorEntity(type.name));
        };
    }

    public enum DivineType{
        DEER_BOWL_DAMAGE_MACHINE("deer_bowl_damage_machine"),
        DISINTEGRATOR("disintegrator");
        final String name;
        DivineType(String name){
            this.name = name;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public enum Level{
        JUNK,
        NORMAL,
        HIGHLEVEL,
        EPIC,
        GALAXY
    }
}
