package de.gmi.lkinfo.roguelike.view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class GraphicsEntity {
    private int width;
    private int height;
    private boolean visible;

    private BufferedImage image;

    public GraphicsEntity() {
        this.width = 0;
        this.height = 0;
        this.visible = false;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void paint(int x, int y, Graphics g) {
        if (visible) {
            g.drawImage(image, x - width/2, y - height/2, width, height, null);
        }
    }

    public void setImage(String image) {
        try {
            this.image = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/"+ image));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void setDimensions(int scale){
        this.width =  image.getWidth() * scale;
        this.height = image.getHeight() * scale;
    }
    public void setDimensions(int width, int height) {
        this.width = width;
        this.height = height;
    }
}
