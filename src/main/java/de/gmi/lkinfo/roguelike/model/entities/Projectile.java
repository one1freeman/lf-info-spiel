package de.gmi.lkinfo.roguelike.model.entities;

public class Projectile extends Entity {
    private int direction; //1 = nach oben, 2 = nach rechts, 3 = nach unten, 4 nach links
    private int speed;
    private int damage;
    
    public Projectile(int x, int y, int damage, int health, int direction, int speed)
    {
        super(x, y, health);
        this.direction = direction;
        this.speed = speed;
        this.damage = damage;
    }

    public void update() {
        this.move();
    }

    public void move(){
        switch (direction) {
            case 1:
                oben();
                break;
            case 2:
                rechts();
                break;
            case 3:
                runter();
                break;
            case 4:
                links();
                break;
        }
    }

    public void oben() {
        this.y -= speed;
    }

    public void rechts() {
        this.x += speed;
    }

    public void runter() {
        this.y += speed;
    }

    public void links() {
        this.x -= speed;
    }
}
