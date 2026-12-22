package com.game.entity;

import com.game.entity.baby.BabyGrower;
import com.game.entity.func.Direction;
import com.game.entity.func.Move;
import com.game.entity.object.GameObject;
import com.game.func.CanAttack;
import com.game.func.Crit;
import com.game.func.ExceptionUtils;
import com.game.item.Food;
import com.game.item.Item;
import com.game.place.Place;
import com.game.registry.boot.Entities;
import com.game.server.GameRoll;
import com.game.util.RandomUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

@SuppressWarnings("unused")
public abstract class Entity implements CanAttack,Cloneable {
    private double health;
    private double armor;
    private double armorRate;
    private String id;
    private final EntityType type;
    private boolean isDead;
    private double damage;
    private final Crit crit = new Crit();
    private double critValue;
    //控制是否可以更改实体名字
    private boolean canChangeId = true;
    private static final Logger LOGGER = LoggerFactory.getLogger(Entity.class);
    private boolean isFirstSummon;
    private Move move;
    private static final String[] lootTable = new String[]{
            "apple",
            "normal_chestplate"
    };

    private static final BabyGrower BABY_GROWER = new BabyGrower();
    private Place place;
    private int index;
    private float fallHeight;
    private boolean canRecord;
    private final List<Property> properties = new ArrayList<>();
    private boolean hasDefaultProperty = false;
    private boolean copied = false;
    private boolean shouldAdd = true;

    public int getIndex() {
        return index;
    }

    public double getArmorRate() {
        return armorRate;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public Crit getCrit() {
        return crit;
    }

    public double getDamage() {
        return damage;
    }

    public Move getMove() {
        return move;
    }

    public void setMove(Move move) {
        this.move = move;
    }

    public Entity(int index, EntityType type, double health, String id) {
        setFirstSummon(true);
        this.type = type;
        this.index = index;
        setId(id);
        setHealth(health);
        setMove(new Move(0,0,0));
        ExceptionUtils.nullPointerExceptionTrigger(type);
    }

    public void addToPlace(Place place){
        place.addEntity(this);
        setPlace(place);
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
    }

    public void removeFromPlace(Place place){
        place.removeEntity(this);
    }

    public boolean isInPlace(Place place){
        return place.getEntities().contains(this);
    }

    public Item getLoot() {
        String lootId = lootTable[RandomUtil.getRandInt(0, lootTable.length - 1)];
        return switch (lootId){
            case "apple" -> Food.create(Food.FoodType.APPLE,lootId);
            case "normal_chestplate" -> Item.create(Item.ItemType.ARMOR,lootId);
            default -> null;
        };
    }

    public double getCritValue() {
        return crit.getCrit(damage, critValue);
    }

    public double getLiteralCritValue() {
        return critValue;
    }

    public void setCritValue(double critValue) {
        this.critValue = critValue;
    }

    public boolean isFirstSummon() {
        return isFirstSummon;
    }

    public void setFirstSummon(boolean firstSummon) {
        isFirstSummon = firstSummon;
    }

    public void setDamage(double damage) {
        this.damage = damage;
    }

    public enum EntityType {
        NULL,
        DEFAULT,
        COW,
        MAN,
        LOOT,
        KFC,
        MOUSE,
        RANDOM_ENTITY,
        DIVISION_ZERO,
        CHINESE,
        POSTER,
        POLICE,
        BABY
    }

    public static class Property{
        private final String id;
        private final Object value;
        public final Map<String,Property> properties = new HashMap<>();
        public Property(String id,Object value,Entity owner){
            this.id = id;
            this.value = value;
            addProperty(id,this);
        }

        public void addProperty(String id,Property property){
            properties.put(id,property);
        }
    }

    public double getHealth() {
        return Math.max(0.0, health);
    }

    public double getArmor() {
        return Math.max(0.0,armor);
    }

    public void setArmor(double armor) {
        this.armor = armor <= 0 ? 0 : armor;
    }

    public String getId() {
        return id;
    }

    public void setHealth(double health) {
        double originHealth = this.health;
        this.health = health <= 0 ? 0 : health;
        if (!isFirstSummon() && move != null) {
            LOGGER.info("{}的血量由{}变为{}，位置是{}", id, originHealth, this.health, this.move);
        } else if (originHealth == 0 && isFirstSummon()) {
            LOGGER.info("{}刚被生成，血量已由{}变为{}", id, originHealth, this.health);
            setFirstSummon(false);
        } else if (!isFirstSummon()) {
            LOGGER.info("{}的血量由{}变为{}", id, originHealth, this.health);
        }
    }

    public void setArmorRate(double armorRate) {
        this.armorRate = armorRate;
    }

    public void setId(String id) {
        if(!canChangeId){return;}
        this.id = id;
    }

    public static String[] getLootTable() {
        return lootTable.clone();
    }

    public static void logSummonInfo(Entity entity){
        StringBuilder infoBuilder = new StringBuilder();
        infoBuilder.append("生成了")
                .append(entity.id)
                .append(":[")
                .append("\n");
        for(Property property : entity.properties){
            infoBuilder.append("\t")
                    .append(property.id)
                    .append(":")
                    .append(property.value)
                    .append(",")
                    .append("\n");
        }
        infoBuilder.append("]");
        LOGGER.info(infoBuilder.toString());
    }

    public void die() {
        Runnable entityDieRunnable = () -> {
            LOGGER.info("{}死了", id);
            this.health = 0;
            isDead = true;
            Runnable lootSpawnRunnable = () -> {
                GameRoll.getEntities().remove(this);
                Objects.requireNonNull(summon(EntityType.LOOT, 5.0, id + "'s loot")).addToPlace(Entities.grassLand);
                LOGGER.debug("有实体死亡，当前实体列表为{}", GameRoll.getEntities());
            };
            Thread lootSpawnThread = new Thread(lootSpawnRunnable);
            lootSpawnThread.setName("Loot Spawn Thread");
            lootSpawnThread.start();
        };
        Thread entityDieThread = new Thread(entityDieRunnable);
        entityDieThread.setName("Entity Die Thread");
        entityDieThread.start();
    }

    public void doAttack(Entity target,double critValue,CanAttack canAttack){
        canAttack.attack(target,critValue);
    }

    /**
     * 调用 doAttack(Entity target,double critValue,CanAttack canAttack)进行攻击，
     * lambda中t代表目标，c代表暴击值
     * @param target 目标
     * @param critValue 暴击值
     */
    public void attack(Entity target, double critValue) {
        doAttack(target,critValue,(t,c) -> {
            double actualDamage = t.getArmor() <= c ? c - t.getArmor() : 0.0;
            if (t.getHealth() > 0) {
                LOGGER.info("{}攻击了{}扣除了{}点血量", this.getId(), t.getId(), actualDamage);
                t.setHealth(t.getHealth() - actualDamage);
            } else {
                LOGGER.warn("目标{}已死亡", t);
            }
        });
    }

    public void recordStartFallHeightWithCanRecord(float y){
        if(canRecord) {
            this.fallHeight = y;
        }
    }
    public void recordStartFallHeight(float y){
        this.fallHeight = y;
    }

    public boolean isCanRecord() {
        return canRecord;
    }

    public void setCanRecord(boolean canRecord) {
        this.canRecord = canRecord;
    }

    public float getFallHeight() {
        return fallHeight;
    }

    public static Entity summon(EntityType type, double health, String id) {
        try {
            return switch (type) {
                case NULL -> Entities.NULL_ENTITY.copy()
                        .health(health)
                        .id(id);
                case COW -> Entities.COW.copy()
                        .health(health)
                        .id(id);
                case MAN -> Entities.MAN.copy()
                        .health(health)
                        .id(id);
                case LOOT -> Entities.LOOT.copy()
                        .health(health)
                        .id(id);
                case KFC -> Entities.KFC_ENTITY.copy()
                        .health(health)
                        .id(id);
                case MOUSE -> Entities.MOUSE.copy()
                        .health(health)
                        .id(id);
                case RANDOM_ENTITY -> Entities.RANDOM_ENTITY.copy()
                        .health(health)
                        .id(id);
                case DIVISION_ZERO -> Entities.DIVISION_ZERO_ENTITY.copy()
                        .health(health)
                        .id(id);
                case CHINESE -> Entities.CHINESE.copy()
                        .health(health)
                        .id(id);
                case POSTER -> Entities.POSTER.copy()
                        .health(health)
                        .id(id);
                case POLICE -> Entities.POLICE.copy()
                        .health(health)
                        .id(id);
                case BABY -> Entities.BABY.copy()
                        .health(health)
                        .id(id);
                default -> new Cow(health, "实体生成出错").setCanChangeId(false);
            };
        } catch (Exception e) {
            LOGGER.error("{}生成失败", id, e);
            return null;
        }
    }

    public boolean isOnObject(){
        for(GameObject object : GameRoll.getObjects()){
            for(Entity entity : object.getEntityOn()) {
                if (this == entity) {
                    return true;
                }
            }
        }
        return false;
    }

    public void add(){
        if(!copied){
            throw new UnsupportedOperationException("添加实体前未经过拷贝");
        }
        logSummonInfo(this);
        GameRoll.addEntity(this);
    }

    public void move(Direction.Directions directions, String id) {
        move.move(directions,id);
    }

    @Override
    public String toString() {
        return id;
    }

    public EntityType getType() {
        return type;
    }

    public Entity setCanChangeId(boolean canChangeId) {
        this.canChangeId = canChangeId;
        return this;
    }

    public boolean isCanChangeId() {
        return canChangeId;
    }

    public void preAttack() {
        boolean needPreAttack = true;
        while (!this.isDead && needPreAttack) {
            try {
                attack(GameRoll.getEntities().get(RandomUtil.getRandInt(0, GameRoll.getEntities().size() - 1)), this.getCritValue());
                LOGGER.info("{}完成了一次初始行动", id);
                needPreAttack = false;
            } catch (Exception e) {
                LOGGER.error("实体初始行动异常", e);
                break;
            }
        }
    }

    public List<Property> getProperties() {
        return properties;
    }

    public Entity addProperty(Property property){
        if(!hasDefaultProperty){
            withDefaultProperty();
        }
        properties.add(property);
        return this;
    }

    public Entity withDefaultProperty(){
        properties.add(new Property("hp",health,this));
        if(this instanceof CanEquipArmor) {
            properties.add(new Property("armor", armor, this));
            properties.add(new Property("armor rate", armorRate, this));
        } else if (this instanceof LootEntity lootEntity) {
            lootEntity.setupLoot(properties);
        }
        hasDefaultProperty = true;
        return this;
    }

    public static BabyGrower getBabyGrower() {
        return BABY_GROWER;
    }

    public Entity copy(){
        copied = true;
        Entity newEntity = null;
        try{
            newEntity = (Entity) clone();
        } catch (CloneNotSupportedException e) {
            LOGGER.error("拷贝实体失败：",e);
        }
        return newEntity;
    }

    public void addCopy(){
        if(shouldAdd) {
            copy().add();
        }
    }

    public Entity health(double health){
        setHealth(health);
        return this;
    }

    public Entity id(String id){
        setId(id);
        return this;
    }

    public Entity noAdd(){
        shouldAdd = false;
        return this;
    }
}
