package com.game.entity.object.windfield;

import com.game.entity.Entity;
import com.game.entity.func.Direction;
import com.game.entity.object.GameObject;

public class WindField extends GameObject {
    public WindField() {
        super("wind_field");
    }

    @Override
    public void objectTick() {
        for(Entity entity : getEntityOn()){
            for(int i = 0;i < 10;i ++) {
                entity.move(Direction.Directions.UP, entity.getId());
            }
        }
    }
}
