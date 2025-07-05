package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.view.GraphicsEntity;
import de.gmi.lkinfo.roguelike.view.SoundManager;
public class Weapon
{
    private int damage;
    private int coolDown;
    private int speed;
    private long lastshot = 0;
    private Room room;
    private boolean friendly;

    private final GraphicsEntity weapon_graphics;

    public Weapon(int damage, double coolDown, int speed, Room room, boolean friendly){
        
        this.damage = damage;
        this.coolDown = (int)(coolDown*1000);
        this.speed = speed;
        this.room = room;
        this.friendly = friendly;

        this.weapon_graphics = new GraphicsEntity();
        weapon_graphics.setImage("gun1.png");
        weapon_graphics.setVisible(true);
        weapon_graphics.setWidth(50);
        weapon_graphics.setScale(2);
    }
    
    /** 
     * Lässt die Waffe nach cooldown schießen
     * @param x
     * @param y
     * @param direction
     * @return Projectile
     */
    public Projectile shoot(double x, double y, double [] direction){
        // Ein Projektil losschießen, wenn der Cooldown seit dem letzten Schuss bereits abgelaufen ist
        if (System.currentTimeMillis() - lastshot > coolDown){
            lastshot = System.currentTimeMillis();
            Projectile projectiletmp = new Projectile(x, y, direction, damage, speed, friendly);
            room.insertProjectile(projectiletmp);
            SoundManager.getInstance().playSoundeffect(2);
            return projectiletmp;
        } else {
            return null;
        }
    }

    public GraphicsEntity getGraphicsEntity() {
        return weapon_graphics;
    }
} 
