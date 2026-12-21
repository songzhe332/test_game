package com.game.server.runnable;

import com.game.item.Food;
import com.game.item.Item;
import com.game.server.GameRoll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateItemRunnable extends GameRoll implements Runnable{
    private static final Logger LOGGER = LoggerFactory.getLogger(CreateItemRunnable.class);
    @Override
    public void run() {
        try {
            getItems().add(Food.create(Food.FoodType.APPLE, "apple"));
            getItems().add(Food.create(Food.FoodType.GREAT_APPLE, "great apple"));
            getItems().add(Food.create(Food.FoodType.COKE, "coke"));
            getItems().add(Item.create(Item.ItemType.NULL, null));
        } catch (Exception e) {
            LOGGER.error("物品创建出现异常", e);
        } finally {
            LOGGER.info("当前物品列表为{}", getItems());
        }
    }
}
