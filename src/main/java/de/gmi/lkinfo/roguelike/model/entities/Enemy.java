package de.gmi.lkinfo.roguelike.model.entities;

import java.awt.Graphics;

import de.gmi.lkinfo.roguelike.util.Mathematics;
import de.gmi.lkinfo.roguelike.view.GraphicsEntity;
import de.gmi.lkinfo.roguelike.view.SoundManager;

public class Enemy extends Character
{
    protected int detectionRadius;
    
    private final GraphicsEntity enemyHealth;
    private static double widthHealth = 43;  
    private static double heightHealth = 80;   


    public Enemy()
    {
        super();
        this.detectionRadius = 1000;

        setWidth(graphics.setImage("1.png"));
        graphics.setScale(2.5);
        graphics.setVisible(true);

        enemyHealth = new GraphicsEntity();                             // initialisiert Healthbar
        enemyHealth.setImage("rooot.png");
        enemyHealth.setVisible(true);
        enemyHealth.setHeight(3);
        enemyHealth.setWidth(widthHealth);
    }


    /**
     * Update funktion inkl. Attacke und "KI" movements    
     * @param player
     * @return boolean
     */
    public boolean update(Player player){

        if(super.update()) {
            //Überprüfe, ob Player nah
            double playerX = player.x;
            double playerY = player.y;
            double diffX = playerX - x;
            double diffY = playerY - y;
            double vectorLength = Math.sqrt(diffX * diffX + diffY * diffY);

            if (vectorLength < detectionRadius) {
                //Richtung rausbekommen
                double[] directionMove = pathFind(diffX, diffY, playerX, playerY);
                double[] directionShoot = new double[]{diffX, diffY};
                //in richtige richtung laufen
                this.move(directionMove);
                //in richtige richtung schießen, aber nur wenn genug entfernt
                if (vectorLength > width){
                    this.attackEnemy(Mathematics.normalize(directionShoot), player);
                }
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Pathfinding-Algorythmus
     * @param diffX
     * @param diffY
     * @param playerX
     * @param playerY
     * @return double[]
     */
    private double[] pathFind(double diffX, double diffY, double playerX, double playerY) {
        double[] direction;
        if(this.weapon==null){
            //wenn man keine Waffe hat auf den Spieler zurennen
            direction = new double[]{diffX, diffY};
            return direction;
        } else {
            direction = findNewGoal(playerX, playerY);
            return direction;
        }
    }

    /**
     * Findet Zielpunkt für KI
     * @param playerX
     * @param playerY
     * @return double[]
     */
    public double[] findNewGoal(double playerX, double playerY){
        //findet den nächsten Zielpunkt des Gegners
        double[][] possiblePositions = getPossiblePositions(playerX, playerY);
        double[] direction = new double[2];
        double shortestPathLength = 0;
        for (int i = 0; i < possiblePositions.length; i++){
            //länge zwischen möglichen zielpunkt und aktueller Position
            double diffX = possiblePositions[i][0] - this.x;
            double diffY = possiblePositions[i][1] - this.y;
            double vectorLength = Math.sqrt(diffX * diffX + diffY * diffY);
            if(vectorLength < shortestPathLength || i == 0) {
                //aktualisiert aktuellen Zielpunkt, wenn neuer kürzer ist
                shortestPathLength = vectorLength;
                direction = new double[]{diffX, diffY};
            }
        }
        return direction;
    }

    /**
     * Ermittelt mögliche Positionen für Gegner
     * @param playerX
     * @param playerY
     * @return double[][]
     */
    public double[][] getPossiblePositions(double playerX, double playerY) {
        // Findet 8 Positionen im Abstand von 400 Pixeln um den Spieler herum
        final int DISTANCE = 400;
        final double DIAGONAL_DISTANCE = DISTANCE / Math.sqrt(2); // Genauer als distance/1.4

        // Definiere die 8 Richtungen als Winkel (0°, 45°, 90°, 135°, 180°, 225°, 270°, 315°)
        final double[] angles = {0, Math.PI/4, Math.PI/2, 3*Math.PI/4, Math.PI, 5*Math.PI/4, 3*Math.PI/2, 7*Math.PI/4};

        double[][] possiblePositions = new double[8][2];

        for (int i = 0; i < angles.length; i++) {
            double distance = (i % 2 == 0) ? DISTANCE : DIAGONAL_DISTANCE;
            possiblePositions[i][0] = playerX + distance * Math.cos(angles[i]);
            possiblePositions[i][1] = playerY + distance * Math.sin(angles[i]);
        }

        return possiblePositions;
    }

    public void setMelee(boolean melee){
        if(melee){
            setWidth(graphics.setImage("kratzer.png"));
            SoundManager.getInstance().playSoundeffect(0);
        } else{
            setWidth(graphics.setImage("1.png"));
        }
    }

    public void paintEnemyHealth(Graphics g)                                               // zeichnet die Healthbar des Enemys in Abhängigkeit seiner Position
    {
        double xtmp = this.getX();      
        double ytmp = this.getY();

        enemyHealth.setWidth(widthHealth * (double)this.getHealth() / (double)this.getMaxHealth());              // Länge der Healthbar in Abhängigkeit der Health                                                    // Zeichnen der Healthbar, heightHealth = Abstand von der Mitte des Enemys
        enemyHealth.paintCenter(xtmp, ytmp - heightHealth, g);

    }
}