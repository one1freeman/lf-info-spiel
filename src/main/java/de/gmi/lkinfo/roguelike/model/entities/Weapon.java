package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.Mathematics;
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
    private static String gunType;

    private final GraphicsEntity weapon_graphics;

    public Weapon(int damage, double coolDown, int speed, Room room, boolean friendly, String gunType2){
        
        this.damage = damage;
        this.coolDown = (int)(coolDown*1000);
        this.speed = speed;
        this.room = room;
        this.friendly = friendly;
        
        if(gunType2 == "pistol"){
            this.weapon_graphics = new GraphicsEntity();
            weapon_graphics.setImage("pistol.png");
            weapon_graphics.setVisible(true);
            weapon_graphics.setWidth(20);
            weapon_graphics.setScale(0.25);
            gunType = "pistol";
        }else if(gunType2 == "shotgun"){
            this.weapon_graphics = new GraphicsEntity();
            weapon_graphics.setImage("shotgun.png");
            weapon_graphics.setVisible(true);
            weapon_graphics.setWidth(20);
            weapon_graphics.setScale(0.2);
            gunType = "shotgun";
        }else{
            this.weapon_graphics = new GraphicsEntity();
            weapon_graphics.setImage("pistol.png");
            weapon_graphics.setVisible(true);
            weapon_graphics.setWidth(20);
            weapon_graphics.setScale(0.25);
            gunType = "pistol";
        }
    }

    public String getGunType(){
        return gunType;
    }
    
    /** 
     * Lässt die Waffe nach cooldown schießen
     * @param x
     * @param y
     * @param direction
     * @return Projectile
     */
    public Projectile[] shoot(double x, double y, double [] direction){
        // Ein Projektil losschießen, wenn der Cooldown seit dem letzten Schuss bereits abgelaufen ist
        if (System.currentTimeMillis() - lastshot > coolDown && this.getGunType().equals("pistol")){
            lastshot = System.currentTimeMillis();
            Projectile projectiletmp = new Projectile(x, y, direction, damage, speed, friendly);
            room.insertProjectile(projectiletmp);
            SoundManager.getInstance().playSoundeffect(2);
            return new Projectile[]{projectiletmp};
        }else if (System.currentTimeMillis() - lastshot > coolDown && this.getGunType().equals("shotgun")){
            lastshot = System.currentTimeMillis();
            Projectile projectiletmp1 = new Projectile(x, y, direction, damage, speed, friendly);
            Projectile projectiletmp2 = new Projectile(x, y, Mathematics.rotate(direction, 10), damage, speed, friendly);
            Projectile projectiletmp3 = new Projectile(x, y, Mathematics.rotate(direction, -10), damage, speed, friendly);

            room.insertProjectile(projectiletmp1);
            room.insertProjectile(projectiletmp2);
            room.insertProjectile(projectiletmp3);

            SoundManager.getInstance().playSoundeffect(2);
            return new Projectile[]{projectiletmp1, projectiletmp2, projectiletmp3};
        } else {
            return new Projectile[]{}; // Kein Schuss, wenn Cooldown nicht abgelaufen ist
        }
    }

    public GraphicsEntity getGraphicsEntity() {
        return weapon_graphics;
    }
} 
