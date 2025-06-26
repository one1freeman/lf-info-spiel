package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.util.Mathe;

public class Enemy extends Character
{
    protected int detectionRadius;

    public Enemy()
    {
        super();
        this.detectionRadius = 500;

        graphics.setImage("1.png");
        graphics.setVisible(true);
    }

    @Override
    public boolean update(Player player){

        if(super.update(player)) {
            //Überprüfe, ob Player nah
            int diffx = player.x - x;
            int diffy = player.y - y;
            double vectorlength = Math.sqrt(diffx * diffx + diffy * diffy);

            if (vectorlength < detectionRadius) {
                //Richtung rausbekommen
                int[] direction = new int[]{diffx, diffy};
                //in richtige richtung laufen
                this.move(direction);
                //in richtige richtung schießen
                this.attack(Mathe.normalize(direction));

            }
            return true;
        } else {
            return false;
    }

    }
}
