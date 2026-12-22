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

import static com.game.server.GameRoll.COMMAND;

public class RollRunnable implements Runnable{
    private static final GameRoll GAME_ROLL = GameRoll.getInstance();
    private static final Logger LOGGER = LoggerFactory.getLogger(RollRunnable.class);
    @Override
    public void run() {
        LOGGER.info("回合线程内实体列表目前为{},大小为{}", GameRoll.getEntities(), GameRoll.getEntities().size());
        while (true) {
            try {
                GAME_ROLL.setPlayerControl(false);
                if (GameRoll.getRollCount() >= 999) {
                    try {
                        throw new RuntimeException("达到回合上限");
                    } catch (Exception e) {
                        LOGGER.error(e.getMessage(), e);
                        System.exit(-1);
                    }
                }
                GameRoll.getAchievements().get("首战").tryAchieve(GameRoll.getRollCount() <= 1);
                LOGGER.info("---第{}轮---", GameRoll.getRollCount());
                GameRoll.setRollCount(GameRoll.getRollCount() + 1);
                System.out.println("请输入预命令：");
                if(Config.isHeadlessMode() && !GameRoll.getFight().isAutoFight()) {
                    Scanner commandScanner = Config.INPUT_SCANNER;
                    String commandContent = commandScanner.nextLine();
                    COMMAND.handlePreCommand(commandContent + Command.COMMAND_END);
                }
                tick();
                if (!GAME_ROLL.isAlreadySetAutoFight()) {
                    System.out.println("是否要开启自动战斗？");
                    GameRoll.getFight().setAutoFight(COMMAND.autoFightCommand());
                    GAME_ROLL.setAlreadySetAutoFight(true);
                }
                if (!GameRoll.getFight().isAutoFight()) {
                    System.out.println("请选择要移动的实体");
                    try {
                        Entity chosen = COMMAND.chooseEntity();
                        COMMAND.scanMove(chosen, chosen.getId());
                    } catch (Exception e) {
                        LOGGER.warn("实体不存在", e);
                    }
                    System.out.println("请输入攻击者(输入exit退出)");
                    Entity attacker = COMMAND.chooseEntity();
                    GAME_ROLL.setPlayerControl(attacker != null);

                    System.out.println("请输入攻击目标(输入exit退出)");
                    Entity target = COMMAND.chooseEntity();

                    GAME_ROLL.doFight(attacker, target);
                } else {
                    GAME_ROLL.doAutoFight();
                }
                LOGGER.info("目前实体列表为{}", GameRoll.getEntities());
                LOGGER.info("目前物品列表为{}", GameRoll.getItems());
                LOGGER.info("目前已死亡实体列表为{}", GameRoll.getDiedEntities());
                if(!Config.isHeadlessMode()){
                    break;
                }
                GameRoll.getItems().forEach(item -> GameRoll.getAchievements().get("你爆装备啦！").tryAchieve(GAME_ROLL.isPlayerControl() && item.getType().equals(Item.ItemType.ARMOR)));
            } catch (Exception e) {
                LOGGER.error("循环出现异常", e);
            }
        }
    }

    public void tick(){
        GAME_ROLL.checkPlaceEffect();
        if ((GameRoll.getRollCount() % 2) == 0 && RandomUtil.getRandInt(0,5) == 0) {
            GAME_ROLL.tickBaby(GameRoll.getBabyList());
        }
        for (Baby baby : GameRoll.getBabyList()) {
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
        GAME_ROLL.tickGravity();
        GAME_ROLL.tickFluid();
        GAME_ROLL.tickDivine();
        GAME_ROLL.tickObject();
        GAME_ROLL.tickFall();
        GAME_ROLL.detectDeath();
    }
}
