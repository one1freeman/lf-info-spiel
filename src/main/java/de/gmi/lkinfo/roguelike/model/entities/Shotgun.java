package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.Mathematics;
import de.gmi.lkinfo.roguelike.view.SoundManager;

public class Shotgun extends Weapon {

    public Shotgun(int damage, double coolDown, int speed, Room room, boolean friendly) {
        super(damage, coolDown, speed, room, friendly);
    }

    @Override
    protected void initGraphics() {
        weapon_graphics.setImage("shotgun.png");
        weapon_graphics.setVisible(true);
        weapon_graphics.setWidth(20);
        weapon_graphics.setScale(0.2);
    }

    @Override
    public Projectile[] shootPlayer(double x, double y, double[] direction, Player player) {
        if (canShoot()) {
            lastShot = System.currentTimeMillis();
            Projectile p1 = new Projectile(x, y, direction, damage, speed, friendly, player);
            Projectile p2 = new Projectile(x, y, Mathematics.rotate(direction, 10), damage, speed, friendly, player);
            Projectile p3 = new Projectile(x, y, Mathematics.rotate(direction, -10), damage, speed, friendly, player);

            p1.setLifetime(0.4);
            p2.setLifetime(0.4);
            p3.setLifetime(0.4);
        
            room.insertProjectile(p1);
            room.insertProjectile(p2);
            room.insertProjectile(p3);
            SoundManager.getInstance().playSoundeffect(2);
            return new Projectile[]{p1, p2, p3};
        }
        return new Projectile[]{};
    }

    @Override
    public Projectile[] shootEnemy(double x, double y, double[] direction, Player player) {
        if (canShoot()) {
            lastShot = System.currentTimeMillis();
            Projectile p1 = new Projectile(x, y, direction, damage, speed, friendly, player);
            Projectile p2 = new Projectile(x, y, Mathematics.rotate(direction, 10), damage, speed, friendly, player);
            Projectile p3 = new Projectile(x, y, Mathematics.rotate(direction, -10), damage, speed, friendly, player);

            p1.setLifetime(1.2);
            p2.setLifetime(1.2);
            p3.setLifetime(1.2);
        
            room.insertProjectile(p1);
            room.insertProjectile(p2);
            room.insertProjectile(p3);
            SoundManager.getInstance().playSoundeffect(2);
            return new Projectile[]{p1, p2, p3};
        }
        return new Projectile[]{};
    }
}
