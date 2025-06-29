package de.gmi.lkinfo.roguelike.util;

public class Displayspecs {

    private static int width = 1280;
    private static int height = 720;
    private static int title = 16;
    private static int scale = 6;

    public static double getWidth(){
        return width;
    }

    public static double getHeight(){
        return height;
    }
    
    public static double getTitle(){
        return title * scale;
    }
}
