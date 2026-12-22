package com.game.registry;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Registry<T> {
    private final Map<String,T> registryMap = new HashMap<>();
    public T register(String id,T value){
        registryMap.putIfAbsent(id,value);
        return value;
    }

    public Collection<T> getValues() {
        return registryMap.values();
    }
}
