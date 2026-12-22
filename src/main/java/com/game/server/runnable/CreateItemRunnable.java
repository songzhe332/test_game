package com.game.server.runnable;

import com.game.item.Food;
import com.game.item.Item;
import com.game.server.GameRoll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateItemRunnable implements Runnable{
    private static final Logger LOGGER = LoggerFactory.getLogger(CreateItemRunnable.class);
    @Override
    public void run() {
        try {
            GameRoll.getItems().add(Food.create(Food.FoodType.APPLE, "apple"));
            GameRoll.getItems().add(Food.create(Food.FoodType.GREAT_APPLE, "great apple"));
            GameRoll.getItems().add(Food.create(Food.FoodType.COKE, "coke"));
            GameRoll.getItems().add(Item.create(Item.ItemType.NULL, null));
        } catch (Exception e) {
            LOGGER.error("物品创建出现异常", e);
        } finally {
            LOGGER.info("当前物品列表为{}", GameRoll.getItems());
        }
    }
}
