package de.gmi.lkinfo.roguelike.model.entities;

import de.gmi.lkinfo.roguelike.view.GraphicsEntity;

public class Projectile extends Entity {
    private int [] direction; //direction als vector, 1.platz = dx; 2.platz = dy
    private int damage;
    
    public Projectile(int x, int y, int damage, int health, int[] direction, int speed, int width)
    {
        super(x, y, health, speed, width);
        this.direction = direction;
        this.damage = damage;

        //Grafik muss noch eingefügt werden
        this.graphics = new GraphicsEntity(16, 16, "Icon.png");
        graphics.setVisible(true);
    }

    public void update() {
        this.move(direction);
        //gehe alle entities durch und üperprüfe, ob du mit einem kollidierst (dazu brauchen wir noch ne Liste die alle aktuellen Entities trackt)
           //for(Entity in entities){
           //   if(hitbox.collision(Entity.hitbox)){
           //     en.getdamage(damage);
           //     die(this);
           //   } 
    }

}
