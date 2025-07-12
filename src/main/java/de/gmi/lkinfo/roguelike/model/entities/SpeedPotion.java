package de.gmi.lkinfo.roguelike.model.entities;

public class SpeedPotion extends Item{

    private int speedPlus;

    public SpeedPotion(double x, double y)
    {
        super(x, y, 1);
        setWidth(graphics.setImage("greenPotion2.png"));
        speedPlus = 2;
        lifetime = 30;
    }

    @Override
    public void use (Player player)
    {
        int currentSpeed = player.getSpeed();
        int maxSpeed = player.getmaxSpeed();

        if (currentSpeed < maxSpeed)
        {
            player.setSpeed(currentSpeed + speedPlus);
        }
        else
        {
            //player.givePotion();
        }
        super.use(player);
    }


    @Override
    public boolean updateTimer(Player player)
    {
        long now = System.currentTimeMillis();

        if (now - useTime > (int) (lifetime * 1000) && used)
        {
            updateSpeed(player);
            die(this);
            return false;
        }
        return true;
    }

    public void updateSpeed (Player player)
    {
        int speed = player.getSpeed();
        speed = speed - speedPlus;
        player.setSpeed(speed);
    }

}

