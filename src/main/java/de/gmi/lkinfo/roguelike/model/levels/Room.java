package de.gmi.lkinfo.roguelike.model.levels;

import java.util.ArrayList;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Projectile;
import de.gmi.lkinfo.roguelike.util.list.List;

public class Room
{
    private List enemies;
    public List projectiles;
    
    public Room()
    {
        enemies = new List();
    }
    
    public void insertEnemy(Enemy enemy)
    {
        enemies.addEnd(enemy);
    }

    //String als temporärer placeholder
    public void removeEnemy(String enemy)
    {
        if (enemies.getLength() > 0)
        {
            enemies.remove(enemy);
        }
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }
    
    public int getEnemyCount()
    {
        return enemies.getLength();
    }
}
