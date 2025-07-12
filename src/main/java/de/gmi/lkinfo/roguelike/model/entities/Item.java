package de.gmi.lkinfo.roguelike.model.entities;

public abstract class Item extends Entity
{
    protected double lifetime;
    protected long useTime;
    protected boolean used;
    public int uses;

    //init
    public Item(double x, double y, int uses)
    {
        super();
        setX(x);
        setY(y);
        setSpeed(0);
        setHealth(1);

        lifetime = 0;
        useTime = 0;
        used = false;
        this.uses = uses;
        
        setWidth(graphics.setImage("box.png") );
        graphics.setScale(3);
        graphics.setVisible(true);
    }

    public void use(Player player)
    {
        used = true;
        useTime = System.currentTimeMillis();
        this.uses = uses - 1;
        updateHealth();
    }

    public void updateHealth()
    {
        if (uses <= 0)
        {
            receiveDamage(1);
        }
    }

    @Override
    public boolean update() {
        boolean outOfBounds = x < -100 || x > 5000 || y < -100 || y > 5000;

        if (this.health <= 0 || outOfBounds) {
            return false;
        }
        return true;
    }

    public boolean updateTimer(Player player)
    {
        long now = System.currentTimeMillis();

        if (now - useTime > (int) (lifetime * 1000) && used)
        {
            die(this);
            return false;
        }
        return true;
    }

}