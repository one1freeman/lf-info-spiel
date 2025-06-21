package de.gmi.lkinfo.roguelike.model.entities;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import de.gmi.lkinfo.roguelike.view.GraphicsEntity;

public class Player extends Character
{
    public List<Item> items;
    private  Weapon weapon;
    
    public Player(int x, int y, int health, int speed)
    {
        super(x, y, health, null, speed);
        items = new ArrayList<>();

        this.graphics = new GraphicsEntity(16*10, 16*10, 1);
        graphics.setVisible(true);
    }
}
