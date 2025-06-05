package de.gmi.lkinfo.roguelike.model.entities;

public class Enemy extends Character
{
    private int radius;

    public Enemy(int x, int y, int damage, int health, Weapon weapon, int radius, int speed)
    {
        super(x, y, health, weapon, speed);
        this.radius = radius;
    }

    public void update(int Playerx, int Playery){
        //Überprüfe, ob Player nah
        int diffx  = Playerx - x;
        int diffy = Playery - y;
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
