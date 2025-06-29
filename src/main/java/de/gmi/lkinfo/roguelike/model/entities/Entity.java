package de.gmi.lkinfo.roguelike.model.entities;

import java.awt.Graphics;

import de.gmi.lkinfo.roguelike.util.GameBoundaries;
import de.gmi.lkinfo.roguelike.util.Mathe;
import de.gmi.lkinfo.roguelike.util.list.DataElement;
import de.gmi.lkinfo.roguelike.view.GraphicsEntity;        

public abstract class Entity implements DataElement{
    protected double x;
    protected double y;
    protected int health;
    protected int maxHealth;
    protected int speed;
    protected double width;
    protected boolean enabled;

    protected Hitbox hitbox;
    
    protected GraphicsEntity graphics;

    public Entity()
    {
        this.hitbox = new Hitbox();
        this.graphics = new GraphicsEntity();
        
        this.x = 300;
        this.y = 300;
        this.health = 1;
        this.speed = 1;
        this.setWidth(201);
    }

    //mitgeben der Attribute ist noch ass. weiß nicht wie ichs machen sollte
    public void move(double[] direction){
        //mitgeben der Attribute ist noch ass. weiß nicht wie ichs machen sollte
        //mitgegebener vektor auf einheitslänge 1 reduzieren
        direction = Mathe.normalize(direction);
        //entity bewegen
        setX(x + direction[0] * speed);
        setY(y += direction[1] * speed);
        //out of bounds überprüfung
        double newX = Math.max(GameBoundaries.softXMin, Math.min(GameBoundaries.softXMax, this.getX()));
        double newY = Math.max(GameBoundaries.softYMin, Math.min(GameBoundaries.softYMax, this.getY()));
        /*        double newX = Math.max(GameBoundaries.softXMin, Math.min(GameBoundaries.softXMax, this.getX()));
        double newY = Math.max(GameBoundaries.softYMin, Math.min(GameBoundaries.softYMax, this.getY())); */
        if (newX != this.getX() || newY != this.getY()){
            this.setX(newX);
            this.setY(newY);
        }
    }

    public void paint(Graphics g) {
        graphics.paint(x, y, g);
    }

    public void receiveDamage(int damage){
        this.health -= damage;

    }

    public boolean update(){
        boolean outOfBounds = x < -100 || x > 5000 || y < -100 || y > 5000;

        if(this.health <= 0 || outOfBounds){
            die(this);
            return false;
        }
        return true;
    }

    public void die(Entity en){
        // aktionen beim tod, z.b. Animation, ...
        en = null;
        System.gc();
    }
    
    public double getX() {
        return x;
    }
    
    public double getY() {
        return y;
    }

    public Hitbox getHitbox() {
        return hitbox;
    }

    public int getHealth() {
        return health;
    }

    public int getmaxHealth(){
        return maxHealth;
    }

    public void setX(double x) {
        this.x = x;
        this.hitbox.setX(x);
    }

    public void setY(double y) {
        this.y = y;
        this.hitbox.setY(y);
    }

    public void setHealth(int health) {
        this.health = health;
        this.maxHealth = health;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setWidth(double width) {
        this.width = width;
        this.hitbox.setRadius(width/2);
    }

    public void enable(boolean enabled) {
        this.enabled = enabled;
        graphics.setVisible(enabled);
    }

    //folgende Methoden müssen nach gebrauch angepasst werden
    public void print(){}
    public boolean isSmallerThan(DataElement delement) {return true;}
    public boolean keyEquals(String comparison) {return true;}
    public String getKey(){return null;}
}
