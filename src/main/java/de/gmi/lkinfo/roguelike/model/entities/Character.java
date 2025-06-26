package de.gmi.lkinfo.roguelike.model.entities;

public abstract class Character extends Entity // "Figur", aus Konsistenzgründen auf Englisch
{
    protected Weapon weapon;
    
    public Character()
    {
        super();
    }
    
    public Projectile attack(int [] direction)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null) {
            int xShot = direction[0]* width * 5/8 + this.x;
            int yShot = direction[1]* width * 5/8 + this.y;

            return weapon.shoot(xShot, yShot, direction);
        }
        return null;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }
}
