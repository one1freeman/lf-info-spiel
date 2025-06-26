package de.gmi.lkinfo.roguelike.model.entities;

public class Weapon
{
    private int damage;
    private int coolDown;
    private int speed;
    private long lastshot = 0;
    private int projectilewidth;

    public Weapon(int damage, int coolDown, int speed){
        this.damage = damage;
        this.coolDown = coolDown;
        this.speed = speed;
    }

    public Projectile shoot(int x, int y, int [] direction){
        // Ein Projektil losschießen, wenn der Cooldown seit dem letzten Schuss bereits abgelaufen ist
        if (System.currentTimeMillis() - lastshot > coolDown){
            lastshot = System.currentTimeMillis();
            return new Projectile(x, y, direction, damage);
        } else {
            return null;
        }
    }
} 
