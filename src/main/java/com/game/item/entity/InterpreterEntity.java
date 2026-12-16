package com.game.item.entity;

import com.game.item.Coke;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InterpreterEntity extends ItemEntity{
    private static final Logger LOGGER = LoggerFactory.getLogger(InterpreterEntity.class);
    public InterpreterEntity(String id) {
        super(id);
    }

    public <T> void interpret(T target){
        switch (target) {
            case Boolean _ -> LOGGER.info("这是布尔");
            case Coke _ -> LOGGER.info("这个可以喝");
            case null -> LOGGER.warn("哔哔哔哔哔哔哔~~~~~~");
            default -> {
            }
        }
    }
}
