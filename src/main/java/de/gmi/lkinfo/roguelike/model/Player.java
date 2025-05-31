package de.gmi.lkinfo.roguelike.model;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

import de.gmi.lkinfo.roguelike.model.Entity;

public class Player extends Entity{

    public Weapon weapon;
    public List<Item> Items;

    public Player(int x, int y, int damage, int health){
        super(x, y, damage, health);
        Items = new ArrayList<>();
    }
}
