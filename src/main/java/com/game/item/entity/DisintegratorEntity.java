package com.game.item.entity;

import com.game.registry.boot.Entities;
import com.game.entity.Entity;
import com.game.server.GameRoll;
import com.game.util.RandomUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DisintegratorEntity extends DivineEntity{
    private static final Logger LOGGER = LoggerFactory.getLogger(DisintegratorEntity.class);
    public DisintegratorEntity(String id) {
        super(id);
    }

    public void damageData(Entity target){
        //损毁坐标
        if(RandomUtil.getRandInt(1,2) == 1){
            target.getMove().setX(Float.NaN);
            target.getMove().setY(Float.NaN);
            target.getMove().setZ(Float.NaN);
        }
        else {
            target.getMove().setX((float) RandomUtil.getRandDouble(-999, 999));
            target.getMove().setY((float) RandomUtil.getRandDouble(-999, 999));
            target.getMove().setZ((float) RandomUtil.getRandDouble(-999, 999));
        }
        //损毁地点
        target.setPlace(RandomUtil.getRandInt(1,5) == 1 ? Entities.inLava : RandomUtil.getRandInt(1,10) == 1 ? Entities.sea : Entities.grassLand);
        //损毁血量
        target.setHealth(RandomUtil.getRandInt(1,2) == 1 ? Double.NaN : target.getHealth() + 520);
        LOGGER.info("已对世间万物进行损坏");
    }

    @Override
    public void exertPower() {
        GameRoll.getObjects().forEach(this::damageData);
        GameRoll.getEntities().forEach(this::damageData);
    }
}
