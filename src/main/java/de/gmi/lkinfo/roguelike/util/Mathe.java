package de.gmi.lkinfo.roguelike.util;
import java.lang.Math;

public class Mathe{
    
    public static int [] normalizeint(int[] direction) {
        // vektorlänge
        double vecval = Math.sqrt(direction[0] * direction[0] + direction[1] * direction[1]);
        
        // problem mit 0 umgehen(teilen durch 0)
        if (vecval == 0) {
            return new int[]{0, 0};
        }
        
        // Create new array for normalized vector (double precision)
        double[] normalizedraw = new double[2];
        for (int i = 0; i < 2; i++) {
            normalizedraw[i] = direction[i] / vecval;  // Proper division
        }
        return new int[]{(int)Math.round(normalizedraw[0]), (int)Math.round(normalizedraw[1])};
    }

    public static double [] normalize(double[] direction) {
        // vektorlänge
        double vecval = Math.sqrt(direction[0] * direction[0] + direction[1] * direction[1]);
        
        // problem mit 0 umgehen(teilen durch 0)
        if (vecval == 0) {
            return new double[]{0, 0};
        }
        
        // Create new array for normalized vector (double precision)
        double[] normalized = new double[2];
        for (int i = 0; i < 2; i++) {
            normalized[i] = direction[i] / vecval;  // Proper division
        }
        return normalized;
    }

    public static int randomThreshold(int min, int max){
        int diff = max - min;
        double toadd = diff * Math.random();
        return min + (int)toadd;
    }

    public static double inBounds(double value, double min, double max){
        if(value < min){
            value = min;
        } else if (value > max){
            value = max;
        }
        return value;
    }
}
