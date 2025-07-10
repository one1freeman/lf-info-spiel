package de.gmi.lkinfo.roguelike.model.entities;

import java.awt.Graphics;

import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.GameBoundaries;
import de.gmi.lkinfo.roguelike.util.Mathematics;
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
    protected Room room;
    protected long lastMelee;
    protected long meleeCooldown;
    protected int meleeDamage;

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
    }

    
    /** 
     * Bewegen von Entities
     * @param direction
     */
    public void move(double[] direction){
        //mitgegebener vektor auf einheitslänge 1 reduzieren
        direction = Mathematics.normalize(direction);
        //entity bewegen
        double xtmp = (x + direction[0] * speed);
        double ytmp = (y + direction[1] * speed);
        //überprufen, ob an der stelle ein mob steht
        if(!willWeCollide(xtmp, ytmp,1)){
            this.setX(xtmp);
            this.setY(ytmp);
        } else{
            this.setX(x);
            this.setY(y);
        }

        //out of bounds überprüfung
        double newX = Mathematics.inBounds(this.getX(), GameBoundaries.softXMin, GameBoundaries.softXMax);
        double newY = Mathematics.inBounds(this.getY(), GameBoundaries.softYMin, GameBoundaries.softYMax);

        if (newX != this.getX() || newY != this.getY()){
            this.setX(newX);
            this.setY(newY);
        }
    }

    /**
     * Schaut, ob es an den angegebenen Koordinaten eine Kollsion mit Mobs gibt
     * @param x
     * @param y
     * @return boolean
     */
    public boolean willWeCollide(double x, double y, double scale){
        if(room != null){
            Hitbox tmp = new Hitbox();
            tmp.setX(x);
            tmp.setY(y);
            tmp.setRadius((width*scale)/2);
            for (int i = 0; i < room.getCharacterCount(); i++){
                Entity en =  (Entity) room.getCharacters().get(i);
                if(en.getHitbox().collision(tmp) && !en.equals(this)){
                    System.out.println("collision");
                    return true;
                }
            }
            return false;
        } else{
            return false;
        }
    }

    public Entity willCollide(double x, double y){
        if(room != null){
            Hitbox tmp = new Hitbox();
            tmp.setX(x);
            tmp.setY(y);
            tmp.setRadius(width*2);
            for (int i = 0; i < room.getCharacterCount(); i++){
                Entity en =  (Entity) room.getCharacters().get(i);
                if(en.getHitbox().collision(tmp) && !en.equals(this)){
                    System.out.println("collision");
                    return en;
                }
            }
        } 
        return null;
    }
    /** 
     * Zeichnen
     * @param g
     */
    public void paint(Graphics g) {
        graphics.paintCenter(x, y, g);
    }

    /** 
     * Schaden nehmen
     * @param damage
     */
    public void receiveDamage(int damage){
        this.health -= damage;
        this.health = (int)Mathematics.inBounds(health, 0, maxHealth);
    }

    /** 
     * Update-Funktion (räumt sie alle auf)
     * @return Am Leben?
     */
    public boolean update(){
        boolean outOfBounds = x < -100 || x > 5000 || y < -100 || y > 5000;

        if(this.health <= 0 || outOfBounds){
            die();
            return false;
        }
        return true;
    }

    /** 
     * Süßer, süßer Tod...
     */
    public void die(){
        // aktionen beim tod, z.b. Animation, ...
    }
    
    /** 
     * X-Getter
     * @return double
     */
    public double getX() {
        return x;
    }
    
    /** Y-Getter
     * @return double
     */
    public double getY() {
        return y;
    }

    /** 
     * Hitbox-Getter
     * @return Hitbox
     */
    public Hitbox getHitbox() {
        return hitbox;
    }

    /** 
     * Health-Getter
     * @return int
     */
    public int getHealth() {
        return health;
    }

    /** 
     * MaxHealth-Getter
     * @return int
     */
    public int getMaxHealth(){
        return maxHealth;
    }

    /** 
     * Breiten-Getter
     * @return double
     */
    public double getWidth(){
        return width;
    }

    /** 
     * Letzter Nahkampf-Getter
     * @return long
     */
    public long getLastMelee(){
        return lastMelee;
    }

    /** 
     * Gibt Melee-Countdown
     * @return long
     */
    public long getMeleeCooldown(){
        return meleeCooldown;
    }

    /** 
     * Gibt Melee-Damage
     * @return double
     */
    public int getMeleeDamage(){
        return meleeDamage;
    }

    /** 
     * X-Setzer
     * @param x
     */
    public void setX(double x) {
        this.x = x;
        this.hitbox.setX(x);
    }

    /** 
     * Y-Setzer
     * @param y
     */
    public void setY(double y) {
        this.y = y;
        this.hitbox.setY(y);
    }

    /** 
     * Setzt Anfangs Health sowie Maxhealth
     * @param health
     */
    public void setHealth(int health) {
        this.health = health;
        this.maxHealth = health;
    }

    /** 
     * Geschwindigkeits-Setter
     * @param speed
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    /** 
     * Breiten-Setzer
     * @param width
     */
    public void setWidth(double width) {
        this.width = width/2;
        this.hitbox.setRadius(this.width/2);
    }

    /** 
     * Aktiviert Entity
     * @param enabled
     */
    public void enable(boolean enabled) {
        this.enabled = enabled;
        graphics.setVisible(enabled);
    }

    /**
     * Raum-setzer
     * @param room
     */
    public void setRoom(Room room){
        this.room = room;
    }

    /** 
     * Melee-Cooldown setzer
     * @param coolDown
     */
    public void setMeleeCooldown(long coolDown){
        this.meleeCooldown = coolDown;
    }

    /** 
     * Setzt den letzten Nahkampf
     * @param time
     */
    public void setLastMelee(long time){
        this.lastMelee = time;
    }

    /** 
     * Setzt Nahkampf-Schaden
     * @param damage
     */
    public void setMeleeDamage(int damage){
        this.meleeDamage = damage;
    }

    public void setAngle(int angle) {
        graphics.setAngle(angle);

    }
    
    //folgende Methoden müssen nach gebrauch angepasst werden
    public void print(){}
    public boolean isSmallerThan(DataElement delement) {return true;}
    public boolean keyEquals(String comparison) {return true;}
    public String getKey(){return null;}
}
