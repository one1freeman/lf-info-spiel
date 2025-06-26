package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.list.List;

public class Player extends Character
{
    public List items;
    
    public Player()
    {
        super();
        items = new List();

        //temporäre Waffe

        graphics.setImage("ich.jpg");

        graphics.setVisible(true);
    }
}
