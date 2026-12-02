package com.loader;

import com.game.mod.Mod;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ModLoader {
    public static void main(String[] args) throws ClassNotFoundException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, InstantiationException {
        ModLoader loader = new ModLoader();
        List<Class<?>> classes = loader.getAllModClasses("com.mod");
        loader.init(classes);
    }

    public Class<?> loadMod(ClassLoader classLoader,String className) throws ClassNotFoundException {
        System.out.println("[loader]正在加载mod");
        Class<?> classLoaded = classLoader.loadClass(className);
        System.out.println("[loader]已加载" + classLoaded);
        return classLoaded;
    }

    public void init(List<Class<?>> mods) throws NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
        for(Class<?> mod : mods){
            System.out.println("[loader]正在初始化" + mod.getName());
            Method init = mod.getDeclaredMethod("onInit");
            init.setAccessible(true);
            init.invoke(mod.newInstance());
            System.out.println("[loader]" + mod.getName() + "初始化完成");
        }
    }

    public List<Class<?>> getAllModClasses(String packageName) throws ClassNotFoundException {
        List<Class<?>> classes = new ArrayList<>();
        String packagePath = packageName.replace(".","/");
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL resource = classLoader.getResource(packagePath);
        if(resource == null){
            throw new IllegalArgumentException("包路径不存在");
        }
        File packageDir = new File(resource.getFile());
        File[] files = packageDir.listFiles();
        if(files != null) {
            for (File file : files) {
                String fileName = file.getName();
                if(fileName.endsWith(".class")){
                    String className = packageName + "." + fileName.replace(".class","");
                    Class<?> clazz = loadMod(classLoader,className);
                    if(Mod.class.isAssignableFrom(clazz) && !clazz.isInterface()){
                        classes.add(clazz);
                    }
                }
            }
        }
        return classes;
    }
}
