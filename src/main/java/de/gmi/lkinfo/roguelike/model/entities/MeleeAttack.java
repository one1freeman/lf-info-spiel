package de.gmi.lkinfo.roguelike.model.entities;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

public class MeleeAttack extends Entity {
    public int radius;
    private final long creationTime = System.currentTimeMillis();

    public MeleeAttack(double x, double y, int radius)
    {
        super();
        setX(x);
        setY(y);
        setSpeed(speed);
        setHealth(1);

        this.radius = radius;

        // Erzeuge ein BufferedImage mit rotem Kreis
        BufferedImage circleImage = new BufferedImage(radius, radius, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = circleImage.createGraphics();
        g2d.setColor(new java.awt.Color(255, 0, 0, 120));
        g2d.fillOval(0, 0, radius, radius);
        g2d.dispose();

        graphics.setBufferedImage(circleImage);
        graphics.setScale(1);
        graphics.setVisible(true);
    }


    /**
     * Update Projektil
     * @return boolean
     */
    @Override
    public boolean update() {
        // Melee Kreis folgt Spieler
        if (room != null && room.getPlayer() != null) {
            Player player = room.getPlayer();
            setX(player.x);
            setY(player.y);
        }
        long now = System.currentTimeMillis();
        double lifetime = 1;
        if (now - creationTime > (int)(lifetime * 1000)) {
            return false; // MeleeAttack wird entfernt
        }
        return super.update();
    }
}