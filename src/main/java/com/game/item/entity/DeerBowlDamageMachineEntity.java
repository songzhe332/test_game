package com.game.item.entity;

import com.game.server.GameRoll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeerBowlDamageMachineEntity extends DivineEntity{
    private static final Logger LOGGER = LoggerFactory.getLogger(DeerBowlDamageMachineEntity.class);
    private boolean broken;
    public DeerBowlDamageMachineEntity(String id) {
        super(id);
    }

    @Override
    public void exertPower() {
        if (!broken) {
            GameRoll.getEntities().forEach((entity -> {
                entity.setCanChangeId(true);
                entity.setId("deer bowl");
                if (Double.isFinite(entity.getHealth())) {
                    for (double i = entity.getHealth(); i >= -1; i--) {
                        entity.setHealth(i);
                    }
                }
                else{
                    entity.setHealth(0.0);
                }
            }));
            LOGGER.info("任何生灵都将化作鹿碗，并尽数凋零");
            this.broken = true;
            LOGGER.warn("神器已损毁");
        }
    }
}
