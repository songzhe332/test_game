package com.game.skill;

public class Distance {
    public static double calcDistance(float x,float y,float z,float x1,float y1,float z1){
        return Math.sqrt(Math.pow((x1 - x),2) + Math.pow((y1 - y),2) + Math.pow((z1 - z),2));
    }

    public static double calcYDistance(float y,float y1){
        return y1 - y;
    }
}
