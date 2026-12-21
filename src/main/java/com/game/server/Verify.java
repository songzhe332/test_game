package com.game.server;

import com.game.client.Config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Verify {
    private static final Logger LOGGER = LoggerFactory.getLogger(Verify.class);
    private static int reTries = 0;
    /**
     * 进行校验，仅当content包含战斗的同时包含特定组合时通过校验
     * @param content 战前祝词
     * @return 是否通过校验
     */
    public boolean verifyFightWord(String content) {
        if (Config.NEED_VERIFY && content != null && isValidFightWord(content)) {
            LOGGER.info("成功接收到客户端传入的“{}”战前祝词，即将开始战斗", content);
            return true;
        } else if (Config.NEED_VERIFY && content == null && reTries < 3) {
            while (true) {
                LOGGER.warn("消息获取失败，即将重试");
                reTries += 1;
                if (reTries >= 3) {
                    LOGGER.warn("重试次数已达上限（{}次）", reTries);
                    return false;
                }
            }
        } else if (Config.NEED_VERIFY && content != null) {
            throw new NegativeClientException("客户端的战斗祝词不够有劲");
        } else if (!Config.NEED_VERIFY) {
            LOGGER.info("可直接开战");
            return true;
        } else {
            LOGGER.warn("校验未触发分支");
            return false;
        }
    }

    public boolean isValidFightWord(String word){
        return (word.contains("战斗") && (word.contains("强") || word.contains("good") || word.contains("好") || word.contains("爽")));
    }
}
