package de.gmi.lkinfo.roguelike.model;

public abstract class Entity {
    public int x;
    public int y;
    public int health;
    // insert graphics reference

    public Entity(int x, int y, int damage_, int health){
        this.x = x;
        this.y = y;
        this.health = health;
    }

    private void bewegen(int xMove, int yMove){
        this.x += xMove;
        this.y += yMove;
    }
}
