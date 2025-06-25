package de.gmi.lkinfo.roguelike.model.entities;

public abstract class Character extends Entity // "Figur", aus Konsistenzgründen auf Englisch
{
    protected Weapon weapon;
    
    public Character()
    {
        super();
    }
    
    public void attack(int [] direction)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null)
            weapon.shoot(x, y, direction);
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }
}
