package com.game.server.runnable;

import com.game.entity.Entities;
import com.game.entity.baby.Baby;
import com.game.server.GameRoll;

public class CreateEntityRunnable extends GameRoll implements Runnable{
    @Override
    public void run() {
        new Entities().summon();
        getEntities().forEach((entity) -> {
            if(entity instanceof Baby baby){
                getBabyList().add(baby);
            }
        });
    }
}
