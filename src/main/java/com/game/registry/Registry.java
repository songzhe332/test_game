package com.game.registry;

import java.util.HashMap;
import java.util.Map;

public class Registry<T> {
    public final Map<String,T> registryMap = new HashMap<>();
    public T register(String id,T value){
        registryMap.putIfAbsent(id,value);
        return value;
    }
}
