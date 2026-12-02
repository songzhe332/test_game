package com.game.mod;

import com.loader.scanner.ModScanner;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

public class ModUtils {
    private static final ModScanner MOD_SCANNER = new ModScanner();

    public static List<Class<?>> findAllMods(){
        return getModScanner().findAll("com.mod");
    }

    public void runModMethod(String methodName,Mod modInstance){
        ModUtils.findAllMods().forEach(mod -> {
            try {
                Method method = mod.getDeclaredMethod(methodName);
                method.setAccessible(true);
                method.invoke(modInstance);
            } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public static ModScanner getModScanner() {
        return MOD_SCANNER;
    }
}
