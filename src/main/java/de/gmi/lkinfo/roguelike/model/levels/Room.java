package de.gmi.lkinfo.roguelike.model.levels;

import java.util.ArrayList;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Projectile;

public class Room
{
    private ArrayList<Enemy> enemies;
    public ArrayList<Projectile> projectiles;
    
    public Room()
    {
        enemies = new ArrayList<>();
    }
    
    public void insertEnemy(Enemy enemy)
    {
        enemies.add(enemy);
    }
    
    public void removeEnemy()
    {
        if (enemies.size() > 0)
        {
            enemies.remove(0);
        }
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }
    
    public int getEnemyCount()
    {
        return enemies.size();
    }
}
