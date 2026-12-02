package com.mod;

import com.game.mod.Mod;
import com.game.mod.ModBaseCommand;
import com.game.server.GameRoll;

import java.util.List;

public class CommandMod implements Mod {
    @ModBaseCommand
    private final String die = "die";

    @Override
    public void onInit() {

    }

    @Override
    public void tickModCommand(String baseCommand, List<String> args) {
        switch (baseCommand){
            case die -> {
                String entityId = args.get(0);
                GameRoll.getEntities().forEach(entity -> {
                    if(entity.getId().equals(entityId)){
                        entity.die();
                    }
                });
            }
        }
    }
}
