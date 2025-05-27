package de.gmi.lkinfo.roguelike.model;

public abstract class Entity {
    public int x;
    public int y;
    public int health;
    // insert graphics reference

    public Entity(int x_, int y_, int damage_, int health_){
        this.x = x_;
        this.y = y_;
        this.health = health_;
    }

    private void bewegen(int xMove, int yMove){
        this.x += xMove;
        this.y += yMove;
    }
}
