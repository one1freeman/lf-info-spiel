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
    
    /** 
     * Schießt in angegebene Richtung
     * @param direction
     * @return Projectile
     */
    public Projectile attack(double [] direction)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null) {
            double xShot = direction[0]* width + this.x;
            double yShot = direction[1]* width + this.y;
            return weapon.shoot(xShot, yShot, direction);
        }
        return null;
    }

    /** 
     * Setzt Waffe fest
     * @param weapon
     */
    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }
}
