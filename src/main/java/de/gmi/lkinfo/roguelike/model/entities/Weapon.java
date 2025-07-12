package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.Mathematics;
import de.gmi.lkinfo.roguelike.view.GraphicsEntity;
import de.gmi.lkinfo.roguelike.view.SoundManager;

public abstract class Weapon {
    protected int damage;
    protected int coolDown;
    protected int speed;
    protected long lastShot = 0;
    protected Room room;
    protected boolean friendly;
    protected GraphicsEntity weapon_graphics;

    public Weapon(int damage, double coolDown, int speed, Room room, boolean friendly) {
        this.damage = damage;
        this.coolDown = (int)(coolDown * 1000);
        this.speed = speed;
        this.room = room;
        this.friendly = friendly;
        this.weapon_graphics = new GraphicsEntity();
        initGraphics();
    }

    protected abstract void initGraphics();

    public abstract Projectile[] shootPlayer(double x, double y, double[] direction, Player player);
    public abstract Projectile[] shootEnemy(double x, double y, double[] direction, Player player);

    protected boolean canShoot() {
        return System.currentTimeMillis() - lastShot > coolDown;
    }

    public long getLastShot() {
        return lastShot;
    }

    public int cooldown() {
        return coolDown;
    }

    public GraphicsEntity getGraphicsEntity() {
        return weapon_graphics;
    }

    public boolean getFriendly() {
        return friendly;
    }
}
