package com.game.entity;

import com.game.entity.place.InLavaLiker;

@SuppressWarnings("all")
public class DivisionZeroEntity extends Entity implements InLavaLiker {
    public DivisionZeroEntity(double health, String id) {
        super(5, EntityType.DIVISION_ZERO, health, id);
    }

    @Override
    public void attack(Entity target, double critValue) {
        super.attack(target, 1 / 0);
    }
}
