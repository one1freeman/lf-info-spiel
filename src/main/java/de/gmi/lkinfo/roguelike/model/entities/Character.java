package de.gmi.lkinfo.roguelike.model.entities;
public abstract class Character extends Entity // "Figur", aus Konsistenzgründen auf Englisch
{
    protected Weapon weapon;
    private String gunType;
    
    public Character()
    {   
        super();
    }
    
    /** 
     * Schießt in angegebene Richtung
     * @param direction
     * @return Projectile
     */
    public Projectile[] attackPlayer(double [] direction)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null) {
            return weapon.shootPlayer(this.x, this.y, direction);
        }
        return null;
    }

    public Projectile[] attackEnemy(double [] direction)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null) {
            return weapon.shootEnemy(this.x, this.y, direction);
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

    public Weapon getWeapon() {
        return weapon;
    }

    public void setGunType(String gunTypetmp) {
        gunType = gunTypetmp;

    }

    public String getGunType() {
        return gunType;
    }

}