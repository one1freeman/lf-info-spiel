package de.gmi.lkinfo.roguelike.model.entities;
import java.util.ArrayList;
import java.util.List;

public class Player extends Character
{
    public List<Item> items;
    private  Weapon weapon;
    
    public Player(int x, int y, int health, int speed)
    {
        super(x, y, health, null, speed);
        items = new ArrayList<>();
    }
}
