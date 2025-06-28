package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.util.Mathe;

public class Enemy extends Character
{
    protected int detectionRadius;

    public Enemy()
    {
        super();
        this.detectionRadius = 1000;

        graphics.setImage("1.png");
        graphics.setVisible(true);
    }

    
    public boolean update(Player player,int width, int height, int titlesize){

        if(super.update()) {
            //Überprüfe, ob Player nah
            int diffx = player.x - x;
            int diffy = player.y - y;
            double vectorlength = Math.sqrt(diffx * diffx + diffy * diffy);

            if (vectorlength < detectionRadius) {
                //Richtung rausbekommen
                int[] direction = pathfind(diffx, diffy);
                //in richtige richtung laufen
                this.move(direction, width, height, titlesize);
                //in richtige richtung schießen
                this.attack(Mathe.normalize(direction));
            }
            return true;
        } else {
            return false;
        }
    }

    public int[] pathfind(int diffx, int diffy) {
        int[] direction;
        if(this.weapon==null){
            //wenn man keine Waffe hat auf den Spieler zurennen
            direction = new int[]{diffx, diffy};
            return direction;
        } else {
            direction = new int[]{diffx, diffy};
            return direction;
        }
    }
}
