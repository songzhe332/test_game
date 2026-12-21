package com.game.server.runnable;

import com.game.entity.Entities;
import com.game.entity.baby.Baby;
import com.game.server.GameRoll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateEntityRunnable extends GameRoll implements Runnable{
    private static final Logger LOGGER = LoggerFactory.getLogger(CreateEntityRunnable.class);
    @Override
    public void run() {
        new Entities().summon();
        getEntities().forEach((entity) -> {
            if(entity instanceof Baby baby){
                getBabyList().add(baby);
            }
        });
        try {
            Runnable rollRunnable = new RollRunnable();
            Thread rollThread = new Thread(rollRunnable,"Roll Thread");
            rollThread.start();
        } catch (Exception e) {
            LOGGER.error("回合线程发生如下异常：", e);
        }
    }
}
