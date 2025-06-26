package de.gmi.lkinfo.roguelike.model.levels;

import java.util.ArrayList;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Entity;
import de.gmi.lkinfo.roguelike.model.entities.Hitbox;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.entities.Projectile;
import de.gmi.lkinfo.roguelike.util.list.List;

import java.awt.*;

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
        updateEnemies();
        updateProjectiles();
    }

    public void paintEntities(Graphics g) {
        for (int i = 0; i < projectiles.getLength(); i++) {
            Projectile projectile = (Projectile)projectiles.get(i);
            projectile.paint(g);
        }

        for (int i = 0; i < enemies.getLength(); i++) {
            Enemy enemy = (Enemy)enemies.get(i);
            enemy.paint(g);
        }

        player.paint(g);
    }

    private void updateProjectiles() {
        ArrayList<Integer> removableEntities = new ArrayList<Integer>();

        for (int i = 0; i < projectiles.getLength(); i++) {
            // das aktuelle Projektil updaten
            Projectile projectile = (Projectile) projectiles.get(i);

            Hitbox hitbox = projectile.getHitbox();

            for (int j = 0; j < enemies.getLength(); j++) { // Kollision mit jedem Gegner überprüfen
                Enemy enemy = (Enemy)enemies.get(j);
                Hitbox curHitbox = enemy.getHitbox();

                if (hitbox.collision(curHitbox)) {          // Bei Kollision: Schaden verteilen an Projektil und Gegner
                    projectile.receiveDamage(1);
                    enemy.receiveDamage(projectile.getDamage());
                }
            }

            if (!projectile.update(player)) {
                removableEntities.add(i);
            }

            if (hitbox.collision(player.getHitbox())) { // Kollision mit Spieler überprüfen
                projectile.receiveDamage(1);
                player.receiveDamage(projectile.getDamage());
            }
        }

        for (int i = 0; i < removableEntities.size(); i++) {
            int index = removableEntities.get(i);
            projectiles.remove(index);
        }
    }

    private void updateEnemies() {
        ArrayList<Integer> removableEntities = new ArrayList<Integer>();

        for (int i = 0; i < getEnemyCount(); i++) {
            Enemy enemy = (Enemy)enemies.get(i);
            if (!enemy.update(player)) {
                removableEntities.add(i);
            }
        }

        for (int i = 0; i < removableEntities.size(); i++) {
            enemies.remove(removableEntities.get(i));
        }
    }
    
}
