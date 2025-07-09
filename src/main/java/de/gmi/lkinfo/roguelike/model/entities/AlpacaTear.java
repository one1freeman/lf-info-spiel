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
        int maxHealth = player.getMaxHealth();

        if (health < maxHealth) 
        {
            health = Math.min(health + 20, maxHealth);
            player.setHealth(health);
        }
         else {
            player.givePotion();;
        }
        super.use(player);
    }
}