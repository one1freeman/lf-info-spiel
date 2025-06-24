package de.gmi.lkinfo.roguelike.model.entities;

import javax.swing.ImageIcon;

import de.gmi.lkinfo.roguelike.view.GraphicsEntity;

public class Enemy extends Character
{
    private int radius;

    public Enemy(int x, int y, int damage, int health, Weapon weapon, int radius, int speed, int width)
    {
        super(x, y, health, weapon, speed, width);
        this.radius = radius;

        this.graphics = new GraphicsEntity(16*10, 16*10, "2.gif");
        graphics.setVisible(true);
    }

    public void update(Player player){
        //Überprüfe, ob Player nahwww
        int diffx  = player.x - x;
        int diffy = player.y - y;
        double vectorlength = Math.sqrt(diffx * diffx + diffy * diffy);

        if(vectorlength < radius ){
             //Richtung rausbekommen
             int [] direction = new int[]{diffx, diffy};
             //in richtige richtung laufen
            this.move(direction);
             //in richtige richtung schießen
             this.attack(direction);
         }
    }
    
}
