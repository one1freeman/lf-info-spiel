package de.gmi.lkinfo.roguelike.model.entities;

public class Projectile extends Entity {
    private int [] direction; //direction als vector, 1.platz = dx; 2.platz = dy
    private int damage;
    
    public Projectile(int x, int y, int[] direction, int damage)
    {
        super();
        setX(x);
        setY(y);
        setSpeed(25);
        setWidth(40);
        setHealth(1);
        this.direction = direction;
        this.damage = damage;

        //Grafik muss noch eingefügt werden
        graphics.setImage("icon.png");
        graphics.setVisible(true);
    }

    @Override
    public boolean update(Player player) {
        if(super.update(player)) {
            this.move(direction);
            return true;
        } else {
            return false;
        }
    }

    public int getDamage() {
        return damage;
    }
}
