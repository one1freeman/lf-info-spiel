package de.gmi.lkinfo.roguelike.model.entities;

import java.awt.Graphics;

import de.gmi.lkinfo.roguelike.view.GraphicsEntity;

import de.gmi.lkinfo.roguelike.util.list.DataElement;
        ;

public abstract class Entity implements DataElement{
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

    //folgende Methoden müssen nach gebrauch angepasst werden
    public void print(){}
    public boolean isSmallerThan(DataElement delement) {return true;}
    public boolean keyEquals(String comparison) {return true;}
    public String getKey(){return null;}
}
