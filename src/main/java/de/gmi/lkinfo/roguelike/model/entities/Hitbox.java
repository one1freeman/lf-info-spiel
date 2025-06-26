package de.gmi.lkinfo.roguelike.model.entities;

public class Hitbox { 
    //Hitbox ist ein Kreis mit Attributen Koordinaten und radius
    private int x;
    private int y;
    private int radius;


    public Hitbox() {
        this.x = 0;
        this.y = 0;
        this.radius = 0;
    }

    
    public boolean collision(Hitbox target) {
        //Kollision zwischen zwei Hitboxen wird untersucht
        
        int targetX = target.getX();
        int targetY = target.getY();
        int targetRadius = target.getRadius();
        
        //Kollision findet statt, wenn nach Satz des Pythagoras:
        // x Distanz der Objekte zum quadrat + y Distanz der Objekte zum quadrat kleiner gleich Summe der Radien zum Quadrat ist 
        
        if (Math.pow((targetX-this.x), 2) + Math.pow(targetY-this.y, 2) <= Math.pow(this.radius+targetRadius, 2)) {
            return true;
        }
        return false;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getRadius() {
        return this.radius;
    }

    public void setX(int x){
        this.x = x;
    }
    
    public void setY(int y){
        this.y = y;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
}

