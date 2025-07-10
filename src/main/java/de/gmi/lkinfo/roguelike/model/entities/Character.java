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
    public void attackPlayer(double [] direction, Player player)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null) {
            weapon.shootPlayer(this.x, this.y, direction, player);
        }
    }

    public void attackEnemy(double [] direction, Player player)
    {
        // Falls eine Waffe vorhanden, mit ihr schießen
        if (weapon != null) {
            weapon.shootEnemy(this.x, this.y, direction, player);
        }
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

    public void setGunType(String gunType) {
        this.gunType = gunType;

    }

}