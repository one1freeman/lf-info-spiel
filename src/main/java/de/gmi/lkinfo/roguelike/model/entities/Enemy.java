package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.util.Mathematics;

public class Enemy extends Character
{
    protected int detectionRadius;

    public Enemy()
    {
        super();
        this.detectionRadius = 1000;

        setWidth(graphics.setImage("1.png"));
        graphics.setScale(3);
        graphics.setVisible(true);
    }

    
    /** 
     * Update funktion inkl. Attacke und "KI" movements    
     * @param player
     * @return boolean
     */
    public boolean update(Player player){

        if(super.update()) {
            //Überprüfe, ob Player nah
            double playerx = player.x;
            double playery = player.y;
            double diffx = playerx - x;
            double diffy = playery - y;
            double vectorlength = Math.sqrt(diffx * diffx + diffy * diffy);

            if (vectorlength < detectionRadius) {
                //Richtung rausbekommen
                double[] directionmove = pathfind(diffx, diffy, playerx, playery);
                double[] directionshoot = new double[]{diffx, diffy};
                //in richtige richtung laufen
                this.move(directionmove);
                //in richtige richtung schießen, aber nur wenn genug entfernt
                if (vectorlength > width){
                    this.attack(Mathematics.normalize(directionshoot));
                }
            }
            return true;
        } else {
            return false;
        }
    }

    /** 
     * Pathfinding-Algorythmus
     * @param diffx
     * @param diffy
     * @param playerx
     * @param playery
     * @return double[]
     */
    private double[] pathfind(double diffx, double diffy, double playerx, double playery) {
        double[] direction;
        if(this.weapon==null){
            //wenn man keine Waffe hat auf den Spieler zurennen
            direction = new double[]{diffx, diffy};
            return direction;
        } else {
            direction = findnewgoal(playerx, playery);
            return direction;
        }
    }

    /** 
     * Findet Zielpunkt für KI
     * @param playerx
     * @param playery
     * @return double[]
     */
    public double[] findnewgoal(double playerx, double playery){
        //findet den nächsten Zielpunkt des Gegners
        double[][] possiblepos = getpossiblepos(playerx, playery);
        double[] direction = new double[2];
        double shortestpathlength = 0;
        for (int i = 0; i<possiblepos.length; i++){
            //länge zwischen möglichen zielpunkt und aktueller Position
            double diffx = possiblepos[i][0] - this.x;
            double diffy = possiblepos[i][1] - this.y;
            double vectorlength = Math.sqrt(diffx * diffx + diffy * diffy);
            if(vectorlength<shortestpathlength || i == 0) {
                //aktualisiert aktuellen Zielpunkt wenn neuer kürzer ist
                shortestpathlength = vectorlength;
                direction = new double[]{diffx, diffy};
            }
        }
        return direction;
    }

    /** 
     * Ermittelt mögliche Positionen für Gegner
     * @param playerx
     * @param playery
     * @return double[][]
     */
    public double[][] getpossiblepos(double playerx, double playery) {
        //findet position die 200 pixel von Spieler entfernt sind und von wo getroffen werden kann
        int distance = 400;
        double angledistance = Math.round(distance/1.4);
        double[][] possiblepos = new double[8][2];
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

    public void setMeele(boolean meele){
        if(meele){
            setWidth(graphics.setImage("kratzer.png"));
        } else{
            setWidth(graphics.setImage("1.png"));
        }
    }
}
