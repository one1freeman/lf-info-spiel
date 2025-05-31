package de.gmi.lkinfo.roguelike.model;
import java.util.List;
import java.util.ArrayList;

public class Player extends Character
{
    public List<Item> items;
    
    public Player(int x, int y, int damage, int health)
    {
        super(x, y, damage, health, null);
        items = new ArrayList<>();
    }
}
