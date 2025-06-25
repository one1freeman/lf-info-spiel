package de.gmi.lkinfo.roguelike.model.entities;

public class Weapon
{
    public int damage;
    public int coolDown;
    public int speed;
    public long lastshot = 0;
    public int projectilewidth;

    public Weapon(int damage, int coolDown, int speed){
        this.damage = damage;
        this.coolDown = coolDown;
        this.speed = speed;
    }

    public Entity shoot(int x, int y, int [] direction){
        // Ein Projektil losschießen, wenn der Cooldown seit dem letzten Schuss bereits abgelaufen ist
        if (System.currentTimeMillis() - lastshot > coolDown){
            lastshot = System.currentTimeMillis();
            return new Projectile(x, y, damage, 1, direction, speed, projectilewidth);
        } else {
            return null;
        }
    }
} 
