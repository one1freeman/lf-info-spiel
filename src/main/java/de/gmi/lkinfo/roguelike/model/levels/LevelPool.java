package de.gmi.lkinfo.roguelike.model.levels;

import java.util.Queue;

public class LevelPool
{
    private static volatile LevelPool levelPool = null;
    private Queue<Level> levels;
    private Queue<Level> returnedLevels;
    
    private LevelPool()
    {
        // hier die ganzen Level mit ihren Räumen hardcoden
    }
    
    public static LevelPool getInstance()
    {
        if (levelPool == null)
        {
            levelPool = new LevelPool();
        }
        return levelPool;
    }
    
    public Level takeLevel()
    {
        return levels.poll();
    }
    
    public void returnLevel(Level l)
    {
        returnedLevels.add(l);
    }
}
