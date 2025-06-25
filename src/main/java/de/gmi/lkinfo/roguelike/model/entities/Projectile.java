package de.gmi.lkinfo.roguelike.model.entities;

public class Projectile extends Entity {
    private int [] direction; //direction als vector, 1.platz = dx; 2.platz = dy
    private int damage;
    
    public Projectile(int[] direction, int damage)
    {
        super();
        this.direction = direction;
        this.damage = damage;

        //Grafik muss noch eingefügt werden
        graphics.setImage("icon.png");
        graphics.setVisible(true);
    }

    @Override
    public void update() {
        super.update();
        this.move(direction);
        //gehe alle entities durch und üperprüfe, ob du mit einem kollidierst (dazu brauchen wir noch ne Liste die alle aktuellen Entities trackt)
           //for(Entity in entities){
           //   if(hitbox.collision(Entity.hitbox)){
           //     en.getdamage(damage);
           //     die(this);
           //   } 
    }

}
