package de.gmi.lkinfo.roguelike.model.levels;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.util.list.List;

public class Room
{
    private List enemies;
    private List entities;
    public List projectiles;
    
    public Room()
    {
        enemies = new List();
        entities = new List();
    }
    
    
    public void insertEnemy(Enemy enemy)
    {
        enemies.addEnd(enemy);
        entities.addEnd(enemy);
    }

    //String als temporärer placeholder
    public void removeEnemy(String enemy)
    {
        if (enemies.getLength() > 0)
        {
            enemies.remove(enemy);
        }
    }

    public List getEnemies() {
        return enemies;
    }
    

    public int getEnemyCount()
    {
        return enemies.getLength();
    }
}
