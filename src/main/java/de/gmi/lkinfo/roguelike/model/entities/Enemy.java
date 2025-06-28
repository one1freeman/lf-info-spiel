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
            int playerx = player.x;
            int playery = player.y;
            int diffx = playerx - x;
            int diffy = playery - y;
            double vectorlength = Math.sqrt(diffx * diffx + diffy * diffy);

            if (vectorlength < detectionRadius) {
                //Richtung rausbekommen
                int[] directionmove = pathfind(diffx, diffy, playerx, playery);
                int[] directionshoot = new int[]{diffx, diffy};
                //in richtige richtung laufen
                this.move(directionmove, width, height, titlesize);
                //in richtige richtung schießen
                this.attack(Mathe.normalize(directionshoot));
            }
            return true;
        } else {
            return false;
        }
    }

    public int[] pathfind(int diffx, int diffy, int playerx, int playery) {
        int[] direction;
        if(this.weapon==null){
            //wenn man keine Waffe hat auf den Spieler zurennen
            direction = new int[]{diffx, diffy};
            return direction;
        } else {
            direction = findnewgoal(playerx, playery);
            return direction;
        }
    }

    public int[] findnewgoal(int playerx, int playery){
        //findet den nächsten Zielpunkt des Gegners
        int[][] possiblepos = getpossiblepos(playerx, playery);
        int[] direction = new int[2];
        double shortestpathlength = 0;
        for (int i = 0; i<possiblepos.length; i++){
            //länge zwischen möglichen zielpunkt und aktueller Position
            int diffx = possiblepos[i][0] - this.x;
            int diffy = possiblepos[i][1] - this.y;
            double vectorlength = Math.sqrt(diffx * diffx + diffy * diffy);
            if(vectorlength<shortestpathlength || i == 0) {
                //aktualisiert aktuellen Zielpunkt wenn neuer kürzer ist
                shortestpathlength = vectorlength;
                direction = new int[]{diffx, diffy};
            }
        }
        return direction;
    }

    public int[][] getpossiblepos(int playerx, int playery) {
        //findet position die 200 pixel von Spieler entfernt sind und von wo getroffen werden kann
        int distance = 400;
        int angledistance= (int) Math.round(distance/1.4);
        int[][] possiblepos = new int[8][2];
        //kann man vielleicht schöner machen;
        possiblepos[0][0] = playerx;
        possiblepos[0][1] = playery - distance;
        possiblepos[1][0] = playerx + angledistance;
        possiblepos[1][1] = playery - angledistance;
        possiblepos[2][0] = playerx + distance;
        possiblepos[2][1] = playery;
        possiblepos[3][0] = playerx + angledistance;
        possiblepos[3][1] = playery + angledistance;
        possiblepos[4][0] = playerx;
        possiblepos[4][1] = playery + distance;
        possiblepos[5][0] = playerx - angledistance;
        possiblepos[5][1] = playery + angledistance;
        possiblepos[6][0] = playerx -distance;
        possiblepos[6][1] = playery;
        possiblepos[7][0] = playerx - angledistance;
        possiblepos[7][1] = playery - angledistance;
        return possiblepos;
    }
}
