package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.list.List;

public class Player extends Character
{
    public List items;
    private Weapon weapon;
    
    public Player()
    {
        super();
        items = new List();

        //temporäre Waffe
        this.weapon = new Weapon(1, 1000,1);

        graphics.setImage("ich.jpg");

        graphics.setVisible(true);
    }

    public Entity shoot(int [] direction) {

        //variablen für das Projectile zum spawnen, soll ja nicht in der mitte vom Spieler sein
        int shootx = direction[0]* 80 + this.x;
        int shooty = direction[1]* 80 + this.y;

        return weapon.shoot(shootx, shooty, direction);
    }
}
