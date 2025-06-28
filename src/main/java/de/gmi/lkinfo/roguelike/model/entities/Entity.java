package de.gmi.lkinfo.roguelike.model.entities;

import java.awt.Graphics;

import de.gmi.lkinfo.roguelike.util.Mathe;
import de.gmi.lkinfo.roguelike.util.list.DataElement;
import de.gmi.lkinfo.roguelike.view.GraphicsEntity;        

public abstract class Entity implements DataElement{
    protected int x;
    protected int y;
    protected int health;
    protected int speed;
    protected int width;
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
    public void move(int[] direction, int width, int height, int titleSize){
        //mitgeben der Attribute ist noch ass. weiß nicht wie ichs machen sollte
        //mitgegebener vektor auf einheitslänge 1 reduzieren
        direction = Mathe.normalize(direction);
        //entity bewegen
        setX(x + direction[0] * speed);
        setY(y += direction[1] * speed);
        //out of bounds überprüfung
        int newX = Math.max(90, Math.min(width - titleSize + 10, this.getX()));
        int newY = Math.max(50, Math.min(height - titleSize - 60, this.getY()));
        if (newX != this.getX() || newY != this.getY()){
            this.setX(newX);
            this.setY(newY);
        }
    }

    public void paint(Graphics g) {
        graphics.paint(x, y, g);
    }

    private int [] reducevector(int[] direction) {
        // vektorlänge
        double vecval = Math.sqrt(direction[0] * direction[0] + direction[1] * direction[1]);
        
        // problem mit 0 umgehen(teilen durch 0)
        if (vecval == 0) {
            return new int[]{0, 0};
        }
        
        // Create new array for normalized vector (double precision)
        double[] normalizedraw = new double[2];
        for (int i = 0; i < 2; i++) {
            normalizedraw[i] = direction[i] / vecval;  // Proper division
        }
        return new int[]{(int)Math.round(normalizedraw[0]), (int)Math.round(normalizedraw[1])};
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
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }

    public Hitbox getHitbox() {
        return hitbox;
    }    
    public int getHealth() {
        return health;
    }

    public void setX(int x) {
        this.x = x;
        this.hitbox.setX(x);
    }

    public void setY(int y) {
        this.y = y;
        this.hitbox.setY(y);
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setWidth(int width) {
        this.width = width;
        this.hitbox.setRadius(width/2);
        this.graphics.setDimensions(width, width);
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
