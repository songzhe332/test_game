package com.game.item;

import com.game.func.ExceptionUtils;
import com.game.item.equipment.Armor;
import com.game.server.GameRoll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class Item implements Cloneable{
    public static final Logger LOGGER = LoggerFactory.getLogger(Item.class);
    public final String name;
    private final ItemType type;

    public Item(ItemType type, String name) {
        this.name = name;
        this.type = type;
        ExceptionUtils.nullPointerExceptionTrigger(type);
    }

    public enum ItemType {
        ARMOR,
        NULL,
        OTHER
    }

    @Override
    public String toString() {
        return name;
    }

    public static <T> Item create(T type, String name) {
        if(type instanceof Food.FoodType){
            return Food.create((Food.FoodType) type,name);
        } else if (type instanceof ItemType itemType) {
            return switch (itemType){
                case ARMOR -> new Armor(name,5.0,2.0);
                case NULL -> new NullItem(name);
                default -> new Armor("物品创建失败",0.0,0.0);
            };
        }
        return create(ItemType.OTHER,name);
    }

    public static Food tryConvertToFood(Item item){
        try{
            return (Food)item;
        } catch (Exception _) {}
        return null;
    }

    public static void remove(Item item) {
        GameRoll.getItems().remove(item);
    }

    public ItemType getType() {
        return type;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public Item copy(){
        Item newItem = null;
        try{
            newItem = (Item) clone();
        } catch (CloneNotSupportedException e) {
            LOGGER.error("拷贝物品失败：",e);
        }
        return newItem;
    }
}
