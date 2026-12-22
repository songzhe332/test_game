package com.game.server.runnable;

import com.game.entity.Entities;
import com.game.entity.baby.Baby;
import com.game.server.GameRoll;

public class CreateEntityRunnable implements Runnable{
    @Override
    public void run() {
        new Entities().summon();
        GameRoll.getEntities().forEach((entity) -> {
            if(entity instanceof Baby baby){
                GameRoll.getBabyList().add(baby);
            }
        });
    }
}
