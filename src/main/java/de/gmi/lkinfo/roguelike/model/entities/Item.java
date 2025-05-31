package de.gmi.lkinfo.roguelike.model.entities;

public class Item
{
    public Effect effect;
    public int uses;

    public Item(int uses)
    {
        this.uses = uses;
    }

    public void use()
    {
        if(uses > 0)
        {
            //do something
        }
        
        else
        {
            //terminate Item
        }
    }
}