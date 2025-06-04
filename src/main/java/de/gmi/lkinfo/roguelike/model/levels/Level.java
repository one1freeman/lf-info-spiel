package de.gmi.lkinfo.roguelike.model.levels;

public class Level
{
    public String description;
    public Room[] rooms;
    public int activeRoom;
    
    public Level(String description, Room[] rooms)
    {
        this.rooms = rooms;
        activeRoom = 0;
    }
    
    public Level(String description, Room[] rooms, int activeRoom)
    {
        
    }
}
