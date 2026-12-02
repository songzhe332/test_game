package com.game.mod;

import java.util.HashMap;
import java.util.Map;

public interface CommandRegistry {
    Map<String,CommandFunction> commandMap = new HashMap<>();
    static void register(String commandName,CommandFunction function){
        commandMap.put(commandName,function);
    }
}
