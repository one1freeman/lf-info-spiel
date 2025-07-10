package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import de.gmi.lkinfo.roguelike.util.GameBoundaries;
import de.gmi.lkinfo.roguelike.util.Mathematics;
import de.gmi.lkinfo.roguelike.util.list.List;
import de.gmi.lkinfo.roguelike.model.levels.Room;
import java.awt.MouseInfo;

public class Player extends Character {
    private int potionCount = 0;
    public List items;
    public boolean dodging;
    private long dodgeCoolDown;
    private long lastDodge = 0;
    private long dodgelength;
    private long timeSinceDodge;
    private double[] dodgeDirection;
    private double dodgeMultiplier;
    
    public Player()
    {
        super();
        setSpeed(8);
        setWidth(100);
        setHealth(100);
        dodging = false;
        dodgeCoolDown = 3000;
        dodgelength = 150;
        dodgeDirection = new double[]{0,0};
        dodgeMultiplier = 30;
        maxHealth = 100;


        items = new List();

        //temporäre Waffe

        setWidth(graphics.setImage("3.png") * 3);
        graphics.setScale(3);
        graphics.setVisible(true);
    }

    @Override
    public boolean update(){
        checkDodge();
        return super.update();
    }

    public boolean hasPotion() {
        return potionCount > 0;
    }

    public int getPotionCount() {
        return potionCount;
    }

    public void givePotion() {
        potionCount++;
    }

    public void usePotion() {
        if (potionCount > 0 && this.health < maxHealth) {
            this.health = Math.min(this.health + 20, maxHealth);
            potionCount--;
        }
    }


    @Override
    public void move(double[] direction){
        direction = Mathematics.normalize(direction);
        //entity bewegen
        if(!dodging) {
            double xtmp = (x + direction[0] * speed);
            double ytmp = (y + direction[1] * speed);
            //überprufen, ob an der stelle ein mob steht
            if(!willWeCollide(xtmp, ytmp, 1)){
                this.setX(xtmp);
                this.setY(ytmp);
            } else{
                this.setX(x);
                this.setY(y);
            }

        } else {
            /*
            *konstante geschwindigkeit während des dodges
            *kann durch gegner Dodgen + wird bestraft wenn dodge im Gegner endet :)
            */
            setX(x += dodgeDirection[0]);
            setY(y += dodgeDirection[1]);
        }
        //out of bounds überprüfung
        double newX = Mathematics.inBounds(this.getX(), GameBoundaries.softXMin, GameBoundaries.softXMax);
        double newY = Mathematics.inBounds(this.getY(), GameBoundaries.softYMin, GameBoundaries.softYMax);

        if (newX != this.getX() || newY != this.getY()){
            this.setX(newX);
            this.setY(newY);
        }
    }

    //dodging gibt Invincibility
    @Override
    public void receiveDamage(int damage){
        if(!dodging) {
            this.health -= damage;
            this.health = (int)Mathematics.inBounds(health, 0, maxHealth);
        }
    }

    //setzt die dodgerichtung fest
    public void dodge(double[] direction){
        if (timeSinceDodge > dodgeCoolDown) {
            lastDodge = System.currentTimeMillis();
            dodging = true;
            direction = Mathematics.normalize(direction);
            dodgeDirection[0] = direction[0] * dodgeMultiplier;
            dodgeDirection[1] = direction[1] * dodgeMultiplier;
            System.out.println("dodged");
        }
    }

    public long getDodgeCoolDown(){

        return dodgeCoolDown;
    }

    public long getTimeSinceDodge(){
        return timeSinceDodge;
    }

    // Stop dodging wenn genug Zeit vergangen ist
    public void checkDodge(){
        timeSinceDodge = System.currentTimeMillis() - lastDodge;
        if(timeSinceDodge > dodgelength){
            dodging = false;

            // Check if stuck in enemy after dodge ends
            if(willWeCollide(x, y, 1)){
                pushOutOfEnemy();
            }
        }
    }

    //
    private void pushOutOfEnemy(){
        int pushDistance = 10;

        for(int attempt = 0; attempt < 3; attempt++){
            double[][] directions = {
                    {0, -1},    // up
                    {0, 1},     // down
                    {-1, 0},    // left
                    {1, 0},     // right
                    {-1, -1},   // up-left
                    {1, -1},    // up-right
                    {-1, 1},    // down-left
                    {1, 1}      // down-right
            };

            for(double[] dir : directions){
                double newX = x + (dir[0] * pushDistance);
                double newY = y + (dir[1] * pushDistance);

                // Check bounds and collision
                newX = Mathematics.inBounds(newX, GameBoundaries.softXMin, GameBoundaries.softXMax);
                newY = Mathematics.inBounds(newY, GameBoundaries.softYMin, GameBoundaries.softYMax);

                if(!willWeCollide(newX, newY, 1)){
                    setX(newX);
                    setY(newY);
                    return;
                }
            }

            // Erhöhe push Distanz für nächsten Versuch
            pushDistance += 10;
        }
    }

    public void setMelee(boolean melee){
        if(melee){
            setWidth(graphics.setImage("3.png"));
        } else{
            setWidth(graphics.setImage("3.png"));
        }
    }

    public void meleeAttack(){
        final int radius = 200;
        if (System.currentTimeMillis() - lastMeele > meeleCooldown){
            setLastMeele(System.currentTimeMillis());
            if (room != null) {
                // Mache allen Gegnern im radius schaden
                for (int i = 0; i < room.getCharacterCount(); i++) {
                    Entity en = (Entity) room.getCharacters().get(i);
                    if (en != this) {
                        double dist = Mathematics.getVectorLength(this.getX(), this.getY(), en.getX(), en.getY());
                        if (dist <= radius) {
                            en.receiveDamage(meeleDamage);
                        }
                    }
                }

                // Visual Effect für Attacke
                MeleeAttack attack = new MeleeAttack(x, y, radius);
                attack.setRoom(room);
                room.insertMeleeAttack(attack);
            }
        }
    }

    public int setPlayerFace(){
        double absoluteMouseX = MouseInfo.getPointerInfo().getLocation().getX() / DisplaySpecs.getScale();
        double absoluteMouseY = MouseInfo.getPointerInfo().getLocation().getY() / DisplaySpecs.getScale();
        
        double ax = (int) (absoluteMouseX - this.getX());
        double ay = (int) (absoluteMouseY - this.getY());

        int bx = 1;
        int by = 0;

        double dot = ax * bx + ay * by;
        double lenA = Math.sqrt(ax * ax + ay * ay);
        double lenB = Math.sqrt(bx * bx + by * by);
        double angleRad = Math.acos(dot / (lenA * lenB));   //Winkel zwischen Mausvektor a = (ax, ay) und Referenzvektor b = (1, 0)
        double cross = bx * ay - by * ax;   //Kreuzprodukt, um die Richtung des Winkels zu bestimmen
        if (cross < 0) {
            angleRad = 2 * Math.PI - angleRad;  
        }
        double angleDeg = Math.toDegrees(angleRad);

        return (int)angleDeg;   
    }

    @Override
    public void setHealth(int health) {
        this.health = health;  // Ensure maxHealth is set to the same value as health
    }
}
