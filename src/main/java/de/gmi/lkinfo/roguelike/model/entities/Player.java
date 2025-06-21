package de.gmi.lkinfo.roguelike.model.entities;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;


import de.gmi.lkinfo.roguelike.util.list.List;

import de.gmi.lkinfo.roguelike.view.GraphicsEntity;

public class Player extends Character
{
    public List items;
    private Weapon weapon;
    
    public Player(int x, int y, int health, int speed)
    {
        super(x, y, health, null, speed, 20);   //letzer int breite der Spielerhitbox(als konstant angenommen)
        items = new List();

        this.graphics = new GraphicsEntity(16*10, 16*10, 1);
        graphics.setVisible(true);
    }
}
