package com.game.item;

import com.game.item.entity.ItemEntity;

public class EntityItem extends Item{
    private ItemEntity itemEntity;
    public EntityItem(String name) {
        super(ItemType.OTHER, name);
    }

    public ItemEntity getItemEntity() {
        return itemEntity;
    }

    public void setItemEntity(ItemEntity itemEntity) {
        this.itemEntity = itemEntity;
    }
}
