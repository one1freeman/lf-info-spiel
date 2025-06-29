package de.gmi.lkinfo.roguelike.view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class GraphicsEntity {
    private double width;
    private double height;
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

    public void paint(double x, double y, Graphics g) {
        int nx = (int)x;
        int ny = (int)y;
        int nwidth = (int)width;
        int nheight = (int)height;
        if (visible) {
            g.drawImage(image, nx - nwidth/2, ny - nheight/2, nwidth, nheight, null);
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
    public void setDimensions(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void setWidth(double width){
        this.width = width;
    }

    public void paintNotCenteredx(double x, double y, Graphics g){
        int nx = (int)x/2;
        int ny = (int)y;
        int nwidth = (int)width;
        int nheight = (int)height;
        if (visible) {
            g.drawImage(image, nx, ny - nheight/2, nwidth, nheight, null);
        }
    }
}
