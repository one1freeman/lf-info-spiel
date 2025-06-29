package de.gmi.lkinfo.roguelike.model.entities;

public class Hitbox { 
    //Hitbox ist ein Kreis mit Attributen Koordinaten und radius
    private double x;
    private double y;
    private double radius;


    public Hitbox() {
        this.x = 0;
        this.y = 0;
        this.radius = 0;
    }

    
    public boolean collision(Hitbox target) {
        //Kollision zwischen zwei Hitboxen wird untersucht
        
        double targetX = target.getX();
        double targetY = target.getY();
        double targetRadius = target.getRadius();
        
        //Kollision findet statt, wenn nach Satz des Pythagoras:
        // x Distanz der Objekte zum quadrat + y Distanz der Objekte zum quadrat kleiner gleich Summe der Radien zum Quadrat ist 
        
        if (Math.pow((targetX-this.x), 2) + Math.pow(targetY-this.y, 2) <= Math.pow(this.radius+targetRadius, 2)) {
            return true;
        }
        return false;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getRadius() {
        return this.radius;
    }

    public void setX(double x){
        this.x = x;
    }
    
    public void setY(double y){
        this.y = y;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}

