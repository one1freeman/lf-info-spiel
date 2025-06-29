package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.util.Mathe;

public class Projectile extends Entity {
    private double [] direction; //direction als vector, 1.platz = dx; 2.platz = dy
    private int damage;
    private boolean friendly;
    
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
            setWidth(graphics.setImage("projektil_rot.png"));
        } else {
            setWidth(graphics.setImage("projektil_blau.png"));
        }
        graphics.setScale(3);
        graphics.setVisible(true);
    }


    public boolean update(Player player) {
        this.move(direction);
        return super.update();
    }

    public void move(double[] direction){
        //mitgegebener vektor auf einheitslänge 1 reduzieren
        direction = Mathe.normalize(direction);
        //entity bewegen
        setX(x + direction[0] * speed);
        setY(y += direction[1] * speed);
    }

    public boolean getFriendly(){
        return friendly;
    }

    public int getDamage() {
        return damage;
    }
}
