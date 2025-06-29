package de.gmi.lkinfo.roguelike.model.levels;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Hitbox;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.entities.Projectile;
import de.gmi.lkinfo.roguelike.util.list.List;

import java.awt.*;
import java.util.ArrayList;

import de.gmi.lkinfo.roguelike.util.Displayspecs;

public class Room {
    private List enemies;
    private List projectiles;

    private Player player;

    public Room(Player player) {
        enemies = new List();
        projectiles = new List();

        this.player = player;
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

    public void updateEntities() {
        int width = Displayspecs.getWidth();
        int height = Displayspecs.getHeight();
        int titlesize = Displayspecs.getTitle();
        updateProjectiles();
        updateEnemies(width, height, titlesize);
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

    private void updateEnemies(int width, int height, int titlesize) {
        ArrayList<Integer> removables = new ArrayList<Integer>();

        for (int i = 0; i < getEnemyCount(); i++) {
            Enemy enemy = (Enemy) enemies.get(i);

            if (!enemy.update(player, width, height, titlesize)) { // entfernt Tote Gegner
                removables.add(i);
            }

        if (enemy.getHitbox().collision(player.getHitbox())) {
            player.receiveDamage(1);
        }
        
        
        }

        for (int i = 0; i < removables.size(); i++) {
            int index = removables.get(i);
            enemies.remove(index);
        }
    }

}
