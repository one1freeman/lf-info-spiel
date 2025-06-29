package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.view.SoundManager;
public class Weapon
{
    private int damage;
    private int coolDown;
    private int speed;
    private long lastshot = 0;
    private Room room;

    public Weapon(int damage, int coolDown, int speed, Room room){
        this.damage = damage;
        this.coolDown = coolDown;
        this.speed = speed;
        this.room = room;
    }

    public Projectile shoot(double x, double y, double [] direction){
        // Ein Projektil losschießen, wenn der Cooldown seit dem letzten Schuss bereits abgelaufen ist
        if (System.currentTimeMillis() - lastshot > coolDown){
            lastshot = System.currentTimeMillis();
            Projectile projectiletmp = new Projectile(x, y, direction, damage, speed);
            room.insertProjectile(projectiletmp);
            SoundManager.getInstance().playSoundeffect(2);
            //System.out.println("schuss");
            return projectiletmp;
        } else {
            return null;
        }
    }
} 
