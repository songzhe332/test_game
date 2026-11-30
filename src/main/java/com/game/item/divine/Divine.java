package com.game.item.divine;

import com.game.item.EntityItem;
import com.game.item.entity.ItemEntity;

public class Divine extends EntityItem {
    private Level level;
    public Divine(String name, ItemEntity itemEntity,Level level) {
        super(name,itemEntity);
        this.level = level;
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
