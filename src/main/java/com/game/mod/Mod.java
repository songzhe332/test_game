package com.game.mod;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public interface Mod {
    Logger LOGGER = LoggerFactory.getLogger(Mod.class);
    void onInit();
    default void tickModCommand(String baseCommand, List<String> args){
        switch (baseCommand) {
            case "trigger" -> LOGGER.info("命令已触发");
            case "wow" -> LOGGER.info("不错");
        }
    }
    default void registerCommand(String baseCommand,List<String> args){
        CommandRegistry.register(baseCommand,() -> tickModCommand(baseCommand,args));
    }
}
