package de.gmi.lkinfo.roguelike.model.levels;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Entity;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.util.list.List;

import java.awt.*;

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

    public void insertEntity(Entity entity){
        //gibt wahrscheinlich einen besseren weg um vor einem null entity zu schützen
        if(entity != null) {
            entities.addEnd(entity);
        }
    }

    //String als temporärer placeholder
    public void removeEnemy(String enemy)
    {
        if (enemies.getLength() > 0)
        {
            enemies.remove(enemy);
            entities.remove(enemy);
        }
    }

    public List getEnemies() {
        return enemies;
    }

    public int getEnemyCount()
    {
        return enemies.getLength();
    }

    public int getEntityCount() { return entities.getLength(); }

    public List getEntities() {return entities;}

    public void updateEnemies(Player player) {
        for (int i = 0; i < getEnemyCount(); i++) {
            Enemy updateenemy = (Enemy) enemies.get(i);
            updateenemy.update(player);
        }
    }

    public void updateEntities(){
        for (int i = 0; i < getEntityCount(); i ++){
            Entity updateentitity = (Entity) entities.get(i);
            updateentitity.update();
        }
    }

    public void paintEntities(Graphics g){
        for (int i = 0; i < getEntityCount(); i ++){
            Entity paintentitity = (Entity) entities.get(i);
            paintentitity.paint(g);
        }
    }
}
