package de.gmi.lkinfo.roguelike.model.entities;

public class Hitbox { 
    //Hitbox ist ein Kreis mit Attributen Koordinaten und radius
    private int xPos;
    private int yPos;
    private int radius;


    public Hitbox() {
        this.xPos = 0;
        this.yPos = 0;
        this.radius = 0;
    }

    
    public boolean collision(Hitbox target) {
        //Kollision zwischen zwei Hitboxen wird untersucht
        
        int targetX = target.getX();
        int targetY = target.getY();
        int targetRadius = target.getRadius();
        
        //Kollision findet statt, wenn nach Satz des Pythagoras:
        // x Distanz der Objekte zum quadrat + y Distanz der Objekte zum quadrat kleiner gleich Summe der Radien zum Quadrat ist 
        
        if (Math.pow((targetX-this.xPos), 2) + Math.pow(targetY-this.yPos, 2) <= Math.pow(this.radius+targetRadius, 2)) {
            return true;
        }
        return false;
    }
    
    public int getX() {
        return this.xPos;
    }
    
    public int getY() {
        return this.yPos;
    }
    
    public int getRadius() {
        return this.radius;
    }

    public void setX(int x){
        this.xPos = x;
    }
    
    public void setY(int y){
        this.yPos = y;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
}

