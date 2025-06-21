package de.gmi.lkinfo.roguelike.model.entities;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

public class Player extends Character
{
    public List<Item> items;
    private  Weapon weapon;
    
    public Player(int x, int y, int health, int speed)
    {
        super(x, y, health, null, speed);
        items = new ArrayList<>();

        try {
            BufferedImage playerSprite = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/player/player.png"));
            this.setSprite(playerSprite);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
