package de.gmi.lkinfo.roguelike.util;

public class Mathematics{
    
    /** 
     * Normalisiert einen int-Vektor
     * @param direction
     * @return int[]
     */
    public static int [] normalizeint(int[] direction) {
        // vektorlänge
        double vecval = Math.sqrt(direction[0] * direction[0] + direction[1] * direction[1]);
        
        // problem mit 0 umgehen(teilen durch 0)
        if (vecval == 0) {
            return new int[]{0, 0};
        }
        
        double[] normalizedraw = new double[2];
        for (int i = 0; i < 2; i++) {
            normalizedraw[i] = direction[i] / vecval;  //normalisieren
        }
        return new int[]{(int)Math.round(normalizedraw[0]), (int)Math.round(normalizedraw[1])};
    }

    /** 
     * Normalisiert einen double-Vektor
     * @param direction
     * @return double[]
     */
    public static double [] normalize(double[] direction) {
        // vektorlänge
        double vecval = Math.sqrt(direction[0] * direction[0] + direction[1] * direction[1]);
        
        // problem mit 0 umgehen(teilen durch 0)
        if (vecval == 0) {
            return new double[]{0, 0};
        }
        
        double[] normalized = new double[2];
        for (int i = 0; i < 2; i++) {
            normalized[i] = direction[i] / vecval;  //normalisieren
        }
        return normalized;
    }

    /** 
     * Gibt Zufallszahl in einem bestimmten Bereich an
     * @param min
     * @param max
     * @return int
     */
    public static int randomThreshold(int min, int max){
        int diff = max - min;
        double toadd = diff * Math.random();
        return min + (int)toadd;
    }

    /** 
     * Begrenzt einen Wert in einem angegebenen Bereich
     * @param value
     * @param min
     * @param max
     * @return double
     */
    public static double inBounds(double value, double min, double max){
        if(value < min){
            value = min;
        } else if (value > max){
            value = max;
        }
        return value;
    }

    
    /** 
     * Überprüft, ob sich ein Wert in einem Bereich befindet
     * @param value
     * @param min
     * @param max
     * @return boolean
     */
    public static boolean isInBounds(double value, double min, double max){
        if (value <= max && value >= min){
            return true;
        }
        return false;

    }
    

    /** 
     * Gibt mit angegebener chance(0-1) true aus, sonst false
     * @param chance
     * @return boolean
     */
    public static boolean chance (double chance){
        chance = inBounds(chance, 0, 1);
        if(chance > Math.random()){
            return true;
        } else{
            return false;
        }
    }

    /** 
     * Gibt die Vektorlänge zwischen zwei angegebenen Punkten an
     * @param x
     * @param y
     * @param targetX
     * @param targetY
     * @return double
     */
    public static double getVectorLength(double x, double y, double targetX, double targetY){
            double diffx = targetX - x;
            double diffy = targetY - y;
            double vectorLength = Math.sqrt(diffx * diffx + diffy * diffy);
            return vectorLength;
    }
    
    public static double[] rotate(double[] vec, double angleDegrees) {
        double angleRadians = Math.toRadians(angleDegrees);
        double cos = Math.cos(angleRadians);
        double sin = Math.sin(angleRadians);
        double x = vec[0] * cos - vec[1] * sin; //x′=x⋅cos(θ)−y⋅sin(θ)
        double y = vec[0] * sin + vec[1] * cos; //y′=x⋅cos(θ)+y⋅sin(θ)
        return new double[] { x, y };
    }

    public static double distance(double ax, double bx, double ay, double by){
        double vectort1 = bx - ax;
        double vectort2 = by - ay;

        return Math.sqrt(vectort1 * vectort1 + vectort2 * vectort2);
    }

}
