package de.gmi.lkinfo.roguelike.model.levels;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Projectile;
import java.util.ArrayList;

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
    
    public int getEnemyCount()
    {
        return enemies.size();
    }
}
