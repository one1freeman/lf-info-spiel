package de.gmi.lkinfo.roguelike.model.entities;

public class Projectile extends Entity {
    private int [] direction; //direction als vector, 1.platz = dx; 2.platz = dy
    private int damage;
    
    public Projectile(int x, int y, int damage, int health, int[] direction, int speed)
    {
        super(x, y, health, speed);
        this.direction = direction;
        this.damage = damage;
    }

    public void update() {
        this.move(direction);
    }

}
