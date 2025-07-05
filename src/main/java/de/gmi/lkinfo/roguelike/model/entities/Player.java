package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.GameBoundaries;
import de.gmi.lkinfo.roguelike.util.Mathematics;
import de.gmi.lkinfo.roguelike.util.list.List;

public class Player extends Character
{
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
        super();;
        setSpeed(8);
        setWidth(100);
        setHealth(100);
        dodging = false;
        dodgeCoolDown = 3000;
        dodgelength = 150;
        dodgeDirection = new double[]{0,0};
        dodgeMultiplier = 30;


        items = new List();

        //temporäre Waffe

        setWidth(graphics.setImage("3.png"));
        graphics.setScale(3);
        graphics.setVisible(true);
    }

    @Override
    public boolean update(){
        boolean outOfBounds = x < -100 || x > 5000 || y < -100 || y > 5000;
        checkdodge();
        if(this.health <= 0 || outOfBounds){
            die(this);
            return false;
        }
        return true;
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

    public long getdodgeCoolDown(){

        return dodgeCoolDown;
    }

    public long gettimeSinceDodge(){

        return timeSinceDodge;
    }

    //Stop dodging wenn genug Zeit vergangen ist
    public void checkdodge(){
        timeSinceDodge = System.currentTimeMillis() - lastDodge;
        if(timeSinceDodge > dodgelength){
            dodging = false;
        }
    }

    public void setMeele(boolean meele){
        if(meele){
            setWidth(graphics.setImage("3.png"));
        } else{
            setWidth(graphics.setImage("3.png"));
        }
    }

    public void meeleAttack(double[] direction){
        if (System.currentTimeMillis() - lastMeele > meeleCooldown){
            setLastMeele(System.currentTimeMillis());
            Entity en = willCollide(x + (direction[0]*width) , y + (direction[1]*width));
            if(en != null){
                en.receiveDamage(meeleDamage);
            }
        }
    }
}
