package de.gmi.lkinfo.roguelike.model.entities;

public abstract class Item extends Entity
{
    public int uses;

    //init
    public Item(double x, double y, int uses)
    {
        super();
        setX(x);
        setY(y);
        setSpeed(0);
        setHealth(1);

        this.uses = uses;
        
        setWidth(graphics.setImage("box.png") );
        graphics.setScale(3);
        graphics.setVisible(true);
    }

    public void use(Player player)
    {
        this.uses = uses - 1;
        updateHealth();
    }

    public void updateHealth()
    {
        if (uses <= 0)
        {
            receiveDamage(1);
        }
    }

}