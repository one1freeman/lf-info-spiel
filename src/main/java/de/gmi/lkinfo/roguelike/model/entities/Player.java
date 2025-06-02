package de.gmi.lkinfo.roguelike.model.entities;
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

    public void move(int dx, int dy){
        x += dx;
        y += dy;
    }
}
