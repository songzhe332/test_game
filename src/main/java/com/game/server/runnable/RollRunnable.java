package com.game.server.runnable;

import com.game.client.Config;
import com.game.entity.Entity;
import com.game.entity.baby.Baby;
import com.game.func.Command;
import com.game.item.Item;
import com.game.server.GameRoll;
import com.game.util.RandomUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class RollRunnable extends GameRoll implements Runnable{
    private static final Logger LOGGER = LoggerFactory.getLogger(RollRunnable.class);
    @Override
    public void run() {
        LOGGER.info("回合线程内实体列表目前为{},大小为{}", getEntities(), getEntities().size());
        while (true) {
            try {
                setPlayerControl(false);
                if (getRollCount() >= 999) {
                    try {
                        throw new RuntimeException("达到回合上限");
                    } catch (Exception e) {
                        LOGGER.error(e.getMessage(), e);
                        System.exit(-1);
                    }
                }
                getAchievements().get("首战").tryAchieve(getRollCount() <= 1);
                LOGGER.info("---第{}轮---", getRollCount());
                setRollCount(getRollCount() + 1);
                System.out.println("请输入预命令：");
                if(Config.isHeadlessMode() && !getFight().isAutoFight()) {
                    Scanner commandScanner = Config.INPUT_SCANNER;
                    String commandContent = commandScanner.nextLine();
                    COMMAND.handlePreCommand(commandContent + Command.COMMAND_END);
                }
                checkPlaceEffect();
                if ((getRollCount() % 2) == 0 && RandomUtil.getRandInt(0,5) == 0) {
                    tickBaby(getBabyList());
                }
                for (Baby baby : getBabyList()) {
                    switch (baby.getState()) {
                        case BABY -> {
                        }
                        case YOUNG -> baby.setHealth(20);
                        case TEENAGER -> baby.setHealth(30);
                        case ADULT -> baby.setHealth(40);
                        case OLD -> baby.setHealth(5);
                        case UNKNOWN -> baby.die();//普通未知，会死亡
                        default -> baby.setHealth(Double.NaN);//完全未知
                    }
                }
                tickGravity();
                tickFluid();
                tickDivine();
                tickObject();
                tickFall();
                detectDeath();
                if (!isAlreadySetAutoFight()) {
                    System.out.println("是否要开启自动战斗？");
                    getFight().setAutoFight(COMMAND.autoFightCommand());
                    setAlreadySetAutoFight(true);
                }
                if (!getFight().isAutoFight()) {
                    System.out.println("请选择要移动的实体");
                    try {
                        Entity chosen = COMMAND.chooseEntity();
                        COMMAND.scanMove(chosen, chosen.getId());
                    } catch (Exception e) {
                        LOGGER.warn("实体不存在", e);
                    }
                    System.out.println("请输入攻击者(输入exit退出)");
                    Entity attacker = COMMAND.chooseEntity();
                    setPlayerControl(attacker != null);

                    System.out.println("请输入攻击目标(输入exit退出)");
                    Entity target = COMMAND.chooseEntity();

                    doFight(attacker, target);
                } else {
                    doAutoFight();
                }
                LOGGER.info("目前实体列表为{}", getEntities());
                LOGGER.info("目前物品列表为{}", getItems());
                LOGGER.info("目前已死亡实体列表为{}", getDiedEntities());
                if(!Config.isHeadlessMode()){
                    break;
                }
                getItems().forEach(item -> getAchievements().get("你爆装备啦！").tryAchieve(isPlayerControl() && item.getType().equals(Item.ItemType.ARMOR)));
            } catch (Exception e) {
                LOGGER.error("循环出现异常", e);
            }
        }
    }
}
