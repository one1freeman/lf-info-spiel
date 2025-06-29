package de.gmi.lkinfo.roguelike.model.levels;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Hitbox;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.entities.Projectile;
import de.gmi.lkinfo.roguelike.model.entities.Weapon;
import de.gmi.lkinfo.roguelike.util.list.List;
import de.gmi.lkinfo.roguelike.view.SoundManager;

import java.awt.*;
import java.util.ArrayList;

import de.gmi.lkinfo.roguelike.util.DisplaySpecs;

public class Room {
    private List enemies;
    private List projectiles;

    private Player player;
    private long lastScratch = 0;

    public Room() {
        enemies = new List();
        projectiles = new List();
        this.player = buildStandardPlayer(600, 400);
    }

    public void insertProjectile(Projectile projectile) {
        projectiles.addEnd(projectile);
    }

    public void insertEnemy(Enemy enemy) {
        enemies.addEnd(enemy);
    }

    public List getProjectiles() {
        return projectiles;
    }

    public List getEnemies() {
        return enemies;
    }

    public int getEnemyCount() {
        return enemies.getLength();
    }

    public int getProjectileCount() {
        return projectiles.getLength();
    }

    public Player getPlayer(){
        return player;
    }

    public void updateEntities() {
        updateProjectiles();
        updateEnemies();
        player.update();
    }

    public void paintEntities(Graphics g) {
        for (int i = 0; i < projectiles.getLength(); i++) {
            Projectile projectile = (Projectile) projectiles.get(i);
            projectile.paint(g);
        }

        for (int i = 0; i < enemies.getLength(); i++) {
            Enemy enemy = (Enemy) enemies.get(i);
            enemy.paint(g);
        }

        player.paint(g);
    }

    private void updateProjectiles() {
        ArrayList<Integer> removables = new ArrayList<Integer>();

        for (int i = 0; i < projectiles.getLength(); i++) {
            // das aktuelle Projektil updaten
            Projectile projectile = (Projectile) projectiles.get(i);

            Hitbox hitbox = projectile.getHitbox();

            for (int j = 0; j < enemies.getLength(); j++) { // Kollision mit jedem Gegner überprüfen
                Enemy enemy = (Enemy) enemies.get(j);
                Hitbox curHitbox = enemy.getHitbox();

                if (hitbox.collision(curHitbox)) { // Bei Kollision: Schaden verteilen an Projektil und Gegner
                    projectile.receiveDamage(1);
                    enemy.receiveDamage(projectile.getDamage());
                }
            }

            if (hitbox.collision(player.getHitbox())) { // Kollision mit Spieler überprüfen
                projectile.receiveDamage(1);
                player.receiveDamage(projectile.getDamage());
            }

            if (!projectile.update(player)) { // entfernt Tote enemies
                removables.add(i);
            }
        }

        for (int i = 0; i < removables.size(); i++) {
            int index = removables.get(i);
            projectiles.remove(index);
        }
    }

    private void updateEnemies() {
        ArrayList<Integer> removables = new ArrayList<Integer>();

        for (int i = 0; i < getEnemyCount(); i++) {
            Enemy enemy = (Enemy) enemies.get(i);

            if (!enemy.update(player)) { // entfernt Tote Gegner
                removables.add(i);
            }

        if (enemy.getHitbox().collision(player.getHitbox())) {
            if (System.currentTimeMillis() - lastScratch > 2500){
                lastScratch = System.currentTimeMillis();
                player.receiveDamage(10);
                SoundManager.getInstance().playSoundeffect(0);
            }
        }
        
        
        }

        for (int i = 0; i < removables.size(); i++) {
            int index = removables.get(i);
            enemies.remove(index);
        }
    }

    public Player buildStandardPlayer(int x, int y) {
        Player player = new Player();
        player.setX(x);
        player.setY(y);
        return player;
    }


    public void buildEnemy(int x, int y) {
        Enemy enemy = new Enemy();
        enemy.setSpeed(3);
        enemy.setWidth(150);
        enemy.setHealth(3);
        enemy.setX(x);
        enemy.setY(y);
        enemy.setWeapon(new Weapon(1, 500, 5, this, false));
        insertEnemy(enemy);
    }
}
