package de.gmi.lkinfo.roguelike.util;

public class DisplaySpecs {

    private static volatile int height = 1000;
    private static volatile int width = height*16/9;
    private static volatile double scale = (double)height/(double)720;

    public static void setResolution(int newHeight) {
        DisplaySpecs.height = newHeight;
        DisplaySpecs.width  = newHeight*16/9;
        DisplaySpecs.scale  = (double)newHeight/(double)720;
    }

    public static int getWidth() {
        return width;
    }

    public static int getHeight() {
        return height;
    }

    public static double getScale() {
        return scale;
    }
}
