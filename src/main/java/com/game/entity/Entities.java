package com.game.entity;

import com.game.entity.baby.Baby;
import com.game.entity.place.GrassLandLiker;
import com.game.entity.place.InLavaLiker;
import com.game.entity.place.SeaLiker;
import com.game.entity.poster.PacketPoster;
import com.game.factory.Factory;
import com.game.place.Place;
import com.game.place.Places;
import com.game.registry.Registries;
import com.game.server.GameRoll;
import com.game.util.RandomPool;
import com.game.util.RandomUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.game.server.GameRoll.getEntities;

public class Entities {
    private static final Logger LOGGER = LoggerFactory.getLogger(Entities.class);
    public static final Entity COW = register(
            "cow",
            () -> new Cow(115,"cow")
    )
            .withDefaultProperty()
            .save();
    public static Entity MAN = register(
            "man",
            () -> new Man(150,"man")
    )
            .withDefaultProperty()
            .save();
    public static final Entity NULL_ENTITY = register(
            "bruce",
            () -> new NullEntity(150,"bruce")
    )
            .withDefaultProperty()
            .save();
    public static final Entity KFC_ENTITY = register(
            "kfc entity",
            () -> new KFCEntity(200,"kfc entity")
    )
            .withDefaultProperty()
            .save();
    public static final Entity MOUSE = register(
            "mouse",
            () -> new Mouse(25,"mouse")
    )
            .withDefaultProperty()
            .save();
    public static final Entity RANDOM_ENTITY = register(
            "[随机实体]" + RandomPool.RandomEntity.getRandType().toString(),
            () -> new RandomPool.RandomEntity(RandomUtil.getRandDouble(0, 1000),"[随机实体]" + RandomPool.RandomEntity.getRandType().toString())
    )
            .withDefaultProperty()
            .save();
    public static final Entity DIVISION_ZERO_ENTITY = register(
            "jack",
            () -> new DivisionZeroEntity(20,"jack")
    )
            .withDefaultProperty()
            .save();
    public static final Entity CHINESE = register(
            "chinese",
            () -> new Chinese(100,"chinese")
    )
            .withDefaultProperty()
            .save();
    public static final Entity POSTER = register(
            "poster",
            () -> new PacketPoster(50,"poster")
    )
            .withDefaultProperty()
            .save();
    public static final Entity POLICE = register(
            "police",
            () -> new Police(100,"police")
    )
            .withDefaultProperty()
            .save();
    public static final Entity BABY = register(
            "john",
            () -> new Baby(Double.POSITIVE_INFINITY,"john",Entity.getBabyGrower())
    )
            .withDefaultProperty()
            .save();

    public static Place grassLand = new Place(Places.GRASS_LAND);
    public static Place inLava = new Place(Places.IN_LAVA);
    public static Place sea = new Place(Places.SEA);

    public static void initEntity() {
        for (Entity entity : GameRoll.getEntities()) {
            if(entity.getLiteralCritValue() == 0) {
                entity.setCritValue(10);
                entity.preAttack();
            }

            switch (entity) {
                case GrassLandLiker grassLandLiker -> entity.addToPlace(grassLand);
                case InLavaLiker inLavaLiker -> entity.addToPlace(inLava);
                case SeaLiker seaLiker -> entity.addToPlace(sea);
                default -> {}
            }
        }

        LOGGER.debug("实体列表目前为{},大小为{}", getEntities(), getEntities().size());
    }

    public static Entity register(String id, Factory<Entity> entityFactory){
        return Registries.ENTITIES.register(id,entityFactory.create());
    }

    public void summon() {
        try {
            initEntity();
        } catch (Exception e) {
            LOGGER.error("生成实体及初始化时出现异常", e);
        }
    }
}
