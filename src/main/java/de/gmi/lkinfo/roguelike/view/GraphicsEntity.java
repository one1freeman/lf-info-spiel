package de.gmi.lkinfo.roguelike.view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

import de.gmi.lkinfo.roguelike.util.DisplaySpecs;

public class GraphicsEntity {
    private int width;
    private int height;
    private double scale;
    private boolean visible;

    private BufferedImage image;

    public GraphicsEntity() {
        this.width = 0;
        this.height = 0;
        this.scale = 1;
        this.visible = false;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void paint(double x, double y, Graphics g) {
        int nx = (int)(x * DisplaySpecs.getScale());
        int ny = (int)(y * DisplaySpecs.getScale());
        if (visible) {
            g.drawImage(image, nx - width/2, ny - height/2, width, height, null);
        }
    }
    
    public int setImage(String fileName) {
        try {
            this.image = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/"+ fileName));
            setDimensions();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return width;
    }

    public void setScale(double scale) {
        this.scale = scale;
        setDimensions();
    }
    
    public double getScale(){
        return scale;
    }

    private void setDimensions(){
        this.width  = (int)Math.round(image.getWidth()  * DisplaySpecs.getScale() * scale);
        this.height = (int)Math.round(image.getHeight() * DisplaySpecs.getScale() * scale);
    }

    public void setWidth(double nwidth){
        this.width = (int)Math.round(nwidth  * DisplaySpecs.getScale() * scale);
    }

    public void setHeight(double nheight){
        this.height = (int)Math.round(nheight * DisplaySpecs.getScale() * scale);
    }
    
    public void paintNotCenteredx(double x, double y, Graphics g){
        int nx = (int)(x/2 * DisplaySpecs.getScale());
        int ny = (int)(y   * DisplaySpecs.getScale());
        int nwidth = (int)width;
        int nheight = (int)height;
        if (visible) {
            g.drawImage(image, nx, ny - nheight/2, nwidth, nheight, null);
        }
    }
}
