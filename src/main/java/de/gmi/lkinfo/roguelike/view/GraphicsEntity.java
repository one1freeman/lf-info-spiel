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

    /** 
     * Lässt Objekt sichtbar werden
     * @param visible
     */
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    /** 
     * Zeichnet Objekt
     * @param x
     * @param y
     * @param g
     */
    public void paint(double x, double y, Graphics g) {
        int nx = (int)(x * DisplaySpecs.getScale());
        int ny = (int)(y * DisplaySpecs.getScale());
        if (visible) {
            g.drawImage(image, nx - width/2, ny - height/2, width, height, null);
        }
    }
    
    /** 
     * Legt Bild fest
     * @param fileName
     * @return int
     */
    public int setImage(String fileName) {
        try {
            this.image = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/"+ fileName));
            setDimensions();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return width;
    }

    /** 
     * Legt Skalierung fest
     * @param scale
     */
    public void setScale(double scale) {
        this.scale = scale;
        setDimensions();
    }
    
    /** 
     * Skalierungs-Getter
     * @return double
     */
    public double getScale(){
        return scale;
    }

    /** 
     * Legt Dimensionen anhand der Bildgröße fest
     * @param nheight
     */
    private void setDimensions(){
        this.width  = (int)Math.round(image.getWidth()  * DisplaySpecs.getScale() * scale);
        this.height = (int)Math.round(image.getHeight() * DisplaySpecs.getScale() * scale);
    }

    /** 
     * Legt Breite inzeln anhand extra Parameter fest
     * @param nwidth
     */
    public void setWidth(double nwidth){
        this.width = (int)Math.round(nwidth  * DisplaySpecs.getScale() * scale);
    }

    /** 
     * Legt Höhe inzeln anhand extra Parameter fest
     * @param nheight
     */
    public void setHeight(double nheight){
        this.height = (int)Math.round(nheight * DisplaySpecs.getScale() * scale);
    }
    
    /** 
     * Zeichnet startend mit dem linken Rand
     * @param x
     * @param y
     * @param g
     */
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
