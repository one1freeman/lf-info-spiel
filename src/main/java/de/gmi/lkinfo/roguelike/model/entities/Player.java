package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.list.List;

public class Player extends Character
{
    public List items;
    
    public Player()
    {
        super();

        setSpeed(8);
        setWidth(100);
        setHealth(3);
        setWeapon(new Weapon(1, 500, 30));

        items = new List();

        //temporäre Waffe

        graphics.setImage("3.png");

        graphics.setVisible(true);
    }



}
