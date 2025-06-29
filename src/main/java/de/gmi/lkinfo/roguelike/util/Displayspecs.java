package de.gmi.lkinfo.roguelike.util;

public class DisplaySpecs {

    private static volatile int height = 1000;
    private static volatile int width = height*16/9;
    private static volatile double scale = (double)height/(double)720;

    /** 
     * Setzt Auflösung fest
     * @param newHeight
     */
    public static void setResolution(int newHeight) {
        DisplaySpecs.height = newHeight;
        DisplaySpecs.width  = newHeight*16/9;
        DisplaySpecs.scale  = (double)newHeight/(double)720;
    }

    /** 
     * Breite-Getter
     * @return int
     */
    public static int getWidth() {
        return width;
    }

    /** 
     * Höhen-Getter
     * @return int
     */
    public static int getHeight() {
        return height;
    }

    /** 
     * Scale-Getter
     * @return double
     */
    public static double getScale() {
        return scale;
    }
}
