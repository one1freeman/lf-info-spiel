package de.gmi.lkinfo.roguelike.model.levels;

import de.gmi.lkinfo.roguelike.util.list.List;

public class Level
{
    public String description;
    public List rooms;
    public int activeRoom;
    
    public Level(String description, List rooms)
    {
        this.rooms = rooms;
        activeRoom = 0;
    }
    
    public Level(String description, List rooms, int activeRoom)
    {
        
    }
}
