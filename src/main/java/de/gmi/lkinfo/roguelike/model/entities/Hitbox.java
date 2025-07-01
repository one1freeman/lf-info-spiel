package de.gmi.lkinfo.roguelike.model.entities;

public class Hitbox { 
    //Hitbox ist ein Kreis mit Attributen Koordinaten und radius
    private double x;
    private double y;
    private double radius;
    private double minX;
    private double minY;
    private double maxX;
    private double maxY;


    public Hitbox() {
        this.x = 0;
        this.y = 0;
        this.radius = 0;
    }

    
    /** 
     * Kollisions-Check
     * @param target
     * @return boolean
     */
    public boolean collision(Hitbox target) {
        //Kollision zwischen zwei Hitboxen wird untersucht

        double targetX = target.getX();
        double targetY = target.getY();
        double targetRadius = target.getRadius();
        double targetMinX = targetX - targetRadius;
        double targetMinY = targetY - targetRadius;
        double targetMaxX = targetX + targetRadius;
        double targetMaxY = targetY + targetRadius;
        
        //checke overlap der Hitboxxen
        
        boolean overlapX = minX < targetMaxX && maxX > targetMinX;
        boolean overlapY = minY < targetMaxY && maxY > targetMinY;

        return overlapX && overlapY;
    }
    
    
    /** 
     * X-Getter
     * @return double
     */
    public double getX() {
        return this.x;
    }
    
    /** 
     * Y-Getter
     * @return double
     */
    public double getY() {
        return this.y;
    }
    
    /** 
     * Radius-Getter
     * @return double
     */
    public double getRadius() {
        return this.radius;
    }

    /** 
     * X-Setzer
     * @param x
     */
    public void setX(double x){
        this.x = x;
        minX = x-radius;
        maxX = x+radius;
    }
    
    /** 
     * Y-Setzer
     * @param y
     */
    public void setY(double y){
        this.y = y;
        minY = y-radius;
        maxY = y+radius;
    }

    /** 
     * Radius-Setzer
     * @param radius
     */
    public void setRadius(double radius) {
        this.radius = radius;
    }
}

