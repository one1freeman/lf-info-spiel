package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.Mathematics;
import de.gmi.lkinfo.roguelike.model.entities.Player;

public class Projectile extends Entity {
    private double [] direction; //direction als vector, 1.platz = dx; 2.platz = dy
    private int damage;
    private boolean friendly;
    private double lifetime = 1000;
    private long creationTime = System.currentTimeMillis();
    public int angle = 0;

    
    public Projectile(double x, double y, double[] direction, int damage, int speed, boolean friendly)
    {
        super();
        setX(x);
        setY(y);
        setSpeed(speed);
        setHealth(1);
        this.direction = direction;
        this.damage = damage;
        this.friendly = friendly;

        if (friendly){
            setWidth(graphics.setImage("birdshot.png"));
        } else {
            setWidth(graphics.setImage("projektil_rot.png"));
        }
        graphics.setScale(3);
        graphics.setVisible(true);
    }


    /** 
     * Update Projektil
     * @param player
     * @return boolean
     */
    public boolean update() {
        long now = System.currentTimeMillis();
        if (now - creationTime > (int)(lifetime * 1000)) {
            return false; // Projektil wird entfernt
        }
        this.move(direction);
        return super.update();
    }

    /** 
     * Bewegung ohne bounds für Projektil
     * @param direction
     */
    public void move(double[] direction){
        //mitgegebener vektor auf einheitslänge 1 reduzieren
        direction = Mathematics.normalize(direction);
        //entity bewegen
        setX(x + direction[0] * speed);
        setY(y += direction[1] * speed);
    }

    /** 
     * Friendly-Getter
     * @return boolean
     */
    public boolean getFriendly(){
        return friendly;
    }

    /** 
     * Damage-Getter
     * @return int
     */
    public int getDamage() {
        return damage;
    }

    public long getCreationTime() {
        return creationTime;
    }
    public void setLifetime(double millis) {
        this.lifetime = millis;
    }

    public void setGraphic(String image){
        setWidth(graphics.setImage((image)));
    }
    public void setAngleP(int angletmp){
        angle = angletmp;
    }
    public int getAngle(){
        return angle;
    }
}