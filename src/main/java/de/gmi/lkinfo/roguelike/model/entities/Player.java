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
        setHealth(100);

        items = new List();

        //temporäre Waffe

        setWidth(graphics.setImage("3.png"));
        graphics.setScale(3);
        graphics.setVisible(true);
    }
}
