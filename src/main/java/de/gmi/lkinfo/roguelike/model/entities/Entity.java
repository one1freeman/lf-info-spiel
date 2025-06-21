package de.gmi.lkinfo.roguelike.model.entities;

import java.awt.Graphics;

import de.gmi.lkinfo.roguelike.view.GraphicsEntity;

public abstract class Entity {
    public int x;
    public int y;
    public int health;
    public int speed;
    protected BufferedImage sprite;
    
    public GraphicsEntity graphics;

    public Entity(int x, int y, int health, int speed)
    {
        this.x = x;
        this.y = y;
        this.health = health;
        this.speed = speed;
    }

    public void move(int[] direction){
        //mitgegebener vektor auf einheitslänge 1 reduzieren
        direction = reducevector(direction);

        this.x += direction[0] * speed;
        this.y += direction[1] * speed;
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
        int[] normalized = new int[]{(int)Math.round(normalizedraw[0]), (int)Math.round(normalizedraw[1])};
        return normalized;
    }

    public BufferedImage getSprite() {
        return sprite;
    }

    public void setSprite(BufferedImage sprite) {
        this.sprite = sprite;
    }
}
