package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.list.List;
import de.gmi.lkinfo.roguelike.view.GraphicsEntity;

public class Player extends Character
{
    public List items;
    private Weapon weapon;
    
    public Player(int x, int y, int health, int speed)
    {
        super(x, y, health, null, speed, 100);   //letzer int breite der Spielerhitbox(als konstant angenommen)
        items = new List();

        //temporäre Waffe
        this.weapon = new Weapon(1, 1000,1);

        this.graphics = new GraphicsEntity(16*10, 16*10, "ich.jpg");
        graphics.setVisible(true);
    }

    public Entity shoot(int [] direction) {

        //variablen für das Projectile zum spawnen, soll ja nicht in der mitte vom Spieler sein
        int shootx = direction[0]* 80 + this.x;
        int shooty = direction[1]* 80 + this.y;

        return weapon.shoot(shootx, shooty, direction);
    }
}
