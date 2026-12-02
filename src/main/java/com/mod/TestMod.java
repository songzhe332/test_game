package com.mod;

import com.game.mod.Mod;

public class TestMod implements Mod {
    @Override
    public void onInit() {
        System.out.println("test");
    }
}
