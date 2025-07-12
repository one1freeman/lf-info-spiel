package de.gmi.lkinfo.roguelike.model.entities;
import de.gmi.lkinfo.roguelike.util.GameBoundaries;
import de.gmi.lkinfo.roguelike.util.Mathematics;
import de.gmi.lkinfo.roguelike.model.entities.Player;

public class Projectile extends Entity {
    private double [] direction; //direction als vector, 1.platz = dx; 2.platz = dy
    private int damage;
    private boolean friendly;
    private double lifetime = 1000;
    private long creationTime = System.currentTimeMillis();
    public int angle = 0;
    private Entity target;
    private double homingStrength = 0.05; 
    private boolean homingEnabled = false;

    
    public Projectile(double x, double y, double[] direction, int damage, int speed, boolean friendly, Player player)
    {
        super();
        setX(x);
        setY(y);
        setSpeed(speed);
        setHealth(1);
        this.direction = direction;
        this.damage = damage;
        this.friendly = friendly;
        this.target = player;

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
        double newX = Mathematics.inBounds(this.getX(), GameBoundaries.softXMin, GameBoundaries.softXMax);
        double newY = Mathematics.inBounds(this.getY(), GameBoundaries.softYMin, GameBoundaries.softYMax);
        
        if (now - creationTime > (int)(lifetime * 1000) || newX != this.getX() || newY != this.getY()) {
            return false; // Projektil wird entfernt
        }

        if (homingEnabled && target != null) {
            
                double[] targetDirection = Mathematics.normalize(new double[]{
                    target.getX() - x,
                    target.getY() - y
                });
                
                direction[0] = smooth(direction[0], targetDirection[0], homingStrength);
                direction[1] = smooth(direction[1], targetDirection[1], homingStrength);
                
                direction = Mathematics.normalize(direction);
            
        }

        this.move(direction);
        return super.update();
    }

    private double smooth(double start, double end, double factor) {
        return start + (end - start) * factor;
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
    public void setHomingEnabled(boolean x){
        this.homingEnabled = x;
    }
}