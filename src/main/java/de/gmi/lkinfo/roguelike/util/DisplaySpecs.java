package de.gmi.lkinfo.roguelike.util;

import java.awt.Toolkit;

public class DisplaySpecs {

    private static volatile int height = 1000;
    private static volatile int width = height*16/9;
    private static volatile double scale = (double)height/(double)720;

    /** 
     * Setzt Auflösung fest
     * @param newHeight
     */
    public static void setResolution() {
        int screenWidth = (int)Toolkit.getDefaultToolkit().getScreenSize().getWidth();
        int screenHeight = (int)Toolkit.getDefaultToolkit().getScreenSize().getHeight();
        DisplaySpecs.height = screenHeight;
        DisplaySpecs.width  = screenHeight*16/9;
        if (DisplaySpecs.width > screenWidth)
        {
            DisplaySpecs.width = screenWidth;
            DisplaySpecs.height = screenWidth * 9 / 16;
        }
        DisplaySpecs.scale  = (double)DisplaySpecs.height/(double)720;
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
