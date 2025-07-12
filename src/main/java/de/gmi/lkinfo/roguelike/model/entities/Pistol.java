package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.view.SoundManager;

public class Pistol extends Weapon {

    public Pistol(int damage, double coolDown, int speed, Room room, boolean friendly) {
        super(damage, coolDown, speed, room, friendly);
    }

    @Override
    protected void initGraphics() {
        weapon_graphics.setImage("pistol.png");
        weapon_graphics.setVisible(true);
        weapon_graphics.setWidth(20);
        weapon_graphics.setScale(0.25);
    }

    @Override
    public Projectile[] shootPlayer(double x, double y, double[] direction, Player player) {
        if (canShoot()) {
            lastShot = System.currentTimeMillis();
            Projectile p = new Projectile(x, y, direction, damage, speed, friendly, player);
            p.setLifetime(2);
            p.setAngleP(room.getPlayer().setPlayerFace());
            room.insertProjectile(p);
            SoundManager.getInstance().playSoundeffect(2);
            p.setGraphic("bullet.png");
            return new Projectile[]{p};
        }
        return new Projectile[]{};
    }

    @Override
    public Projectile[] shootEnemy(double x, double y, double[] direction, Player player) {
        if (canShoot()) {
            lastShot = System.currentTimeMillis();
            Projectile p = new Projectile(x, y, direction, damage, speed, friendly, player);
            p.setLifetime(2);
            room.insertProjectile(p);
            SoundManager.getInstance().playSoundeffect(2);
            return new Projectile[]{p};
        }
        return new Projectile[]{};
    }
}
