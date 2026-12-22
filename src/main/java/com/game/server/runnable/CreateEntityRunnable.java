package com.game.server.runnable;

import com.game.registry.boot.Entities;
import com.game.entity.baby.Baby;
import com.game.server.GameRoll;

public class CreateEntityRunnable implements Runnable{
    @Override
    public void run() {
        Entities entities = new Entities();
        entities.summon();
        GameRoll.getEntities().forEach((entity) -> {
            if(entity instanceof Baby baby){
                GameRoll.getBabyList().add(baby);
            }
        });
    }
}
