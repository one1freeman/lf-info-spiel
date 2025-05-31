package de.gmi.lkinfo.roguelike.model.entities;

public abstract class Character extends Entity // "Figur", aus Konsistenzgründen auf Englisch
{
    public Weapon weapon;
    
    public Character(int x, int y, int damage, int health, Weapon weapon)
    {
        super(x, y, damage, health);
        this.weapon = weapon;
    }
    
    public void attack()
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null)
            weapon.shoot(x, y, 1);
    }
}
