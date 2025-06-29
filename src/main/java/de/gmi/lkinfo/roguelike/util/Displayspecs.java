package de.gmi.lkinfo.roguelike.util;

public class Displayspecs {

    private static int width = 1280;
    private static int height = 720;
    private static int title = 16;
    private static int scale = 6;

    public static int getWidth(){
        return width;
    }

    public static int getHeight(){
        return height;
    }
    
    public static int getTitle(){
        return title * scale;
    }
}
