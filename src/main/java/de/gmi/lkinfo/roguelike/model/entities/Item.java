package de.gmi.lkinfo.roguelike.model.entities;

public class Item
{
    public Effect effect;
    public int uses;

    //init
    public Item(int uses, Effect effect)
    {
        this.effect = effect;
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