package de.gmi.lkinfo.roguelike.model.entities;

public abstract class Character extends Entity // "Figur", aus Konsistenzgründen auf Englisch
{
    protected Weapon weapon;
    
    public Character(int x, int y, int health, Weapon weapon, int speed, int width)
    {
        super(x, y, health, speed, width);
        this.weapon = weapon;
    }
    
    public void attack(int [] direction)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null)
            weapon.shoot(x, y, direction);
    }
}
