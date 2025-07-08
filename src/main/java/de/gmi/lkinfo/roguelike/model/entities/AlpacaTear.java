package de.gmi.lkinfo.roguelike.model.entities;

public class AlpacaTear extends Item {

    public AlpacaTear(double x, double y) {
        super(x, y, 1);
        setWidth(graphics.setImage("AlpacaTear.png"));
    }

    @Override
    public void use(Player player) 
    {
        int health = player.getHealth();
        health = health + 20;

        if (health <= player.maxHealth) 
        {
            player.setHealth(health);
        }
         else {
            player.setHealth(player.maxHealth);
        }
        super.use(player);
    }
}