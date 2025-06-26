package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.model.levels.Room;
public abstract class Character extends Entity // "Figur", aus Konsistenzgründen auf Englisch
{
    protected Weapon weapon;
    private Room room;
    
    public Character()
    {   
        super();
    }
    
    public Projectile attack(int [] direction)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null) {
            int xShot = direction[0]* width + this.x;
            int yShot = direction[1]* width + this.y;
            return weapon.shoot(xShot, yShot, direction);
        }
        return null;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }
}
