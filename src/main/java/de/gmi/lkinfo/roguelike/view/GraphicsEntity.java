package de.gmi.lkinfo.roguelike.view;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.awt.Graphics2D;
import java.awt.AlphaComposite;
import java.awt.Composite;
import java.awt.geom.AffineTransform;

import javax.imageio.ImageIO;

import de.gmi.lkinfo.roguelike.util.DisplaySpecs;

/**
 * Beinhaltet eine Grafik und kann diese skaliert zeichnen.
 * @author Gerry (alle nicht anders gekennzeichneten Methoden)
 */
public class GraphicsEntity {
    private int width;
    private int height;
    private double scale;
    private boolean visible;
    private Graphics2D g2d;
    private float alpha = 1.0f; // Standard Alpha Wert
    public int angle = 0;

    private BufferedImage image;

    public GraphicsEntity() {
        this.width = 0;
        this.height = 0;
        this.scale = 1;
        this.visible = false;
    }

    /**
     * Lässt Objekt sichtbar werden, effektiv nach nächstem repaint.
     * 
     * @param visible
     */
    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    /**
     * Zeichnet Grafik relativ zur Mitte
     * 
     * @param x
     * @param y
     * @param g
     */
    public void paintCenter(double x, double y, Graphics g) {
        int nx = (int) (x * DisplaySpecs.getScale());
        int ny = (int) (y * DisplaySpecs.getScale());
        if (visible) {
            Graphics2D g2d = (Graphics2D) g;
            Composite originalComposite = g2d.getComposite();
            AffineTransform originalTransform = g2d.getTransform();
        
            // Einfache Transformation
            g2d.translate(nx - width / 2, ny - height / 2);
            if (angle != 0) {
                g2d.rotate(Math.toRadians(angle));
            }
        
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            g2d.drawImage(image, 0, 0, width, height, null);
        
            g2d.setTransform(originalTransform);
            g2d.setComposite(originalComposite);
        }
    }
    

    /**
     * Zeichnet Grafik relativ zum linken Rand
     * 
     * @param x
     * @param y
     * @param g
     */
    public void setAlpha(float alpha) {
        this.alpha = alpha;
    }

    public void paintLeftEdge(double x, double y, Graphics g) {
        int nx = (int) (x / 2 * DisplaySpecs.getScale());
        int ny = (int) (y * DisplaySpecs.getScale());
        int nwidth = (int) width;
        int nheight = (int) height;
        if (visible) {
            Graphics2D g2d = (Graphics2D) g;
            Composite originalComposite = g2d.getComposite();
            AffineTransform originalTransform = g2d.getTransform();
        
            // Einfache Transformation
            g2d.translate(nx, ny - nheight / 2);
            if (angle != 0) {
                g2d.rotate(Math.toRadians(angle));
            }
        
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            g2d.drawImage(image, 0, 0, nwidth, nheight, null);
        
            g2d.setTransform(originalTransform);
            g2d.setComposite(originalComposite);
        }
    }

    public void paintLeftEdgeBottomToTop(double x, double y, Graphics g) {
        int nx = (int) (x / 2 * DisplaySpecs.getScale());
        int ny = (int) y;
        int nwidth = (int) width;
        int nheight = (int) height;
        if (visible) {
            Graphics2D g2d = (Graphics2D) g;
            Composite originalComposite = g2d.getComposite();

            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            g2d.drawImage(image, nx, ny - nheight, nwidth, nheight, null);
            g2d.setComposite(originalComposite);  
        }
    }

    /**
     * Legt Bild fest
     * 
     * @param fileName
     * @return Breite des Bilds
     */
    public int setImage(String fileName) {
        try {
            this.image = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/" + fileName));
            setDimensions();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return width;
    }

    public void setBufferedImage(BufferedImage image) {
        this.image = image;
        setDimensions();
    }

    /**
     * Setzt zusätzliche Skalierung zur Standartskalierung der Grafik.
     *
     * @param Skalierung
     */
    public void setScale(double scale) {
        this.scale = scale;
        setDimensions();
    }

    /**
     * Legt Dimensionen automatisch anhand der Bildgröße und der Skalierung fest.
     */
    private void setDimensions() {
        this.width = (int) Math.round(image.getWidth() * DisplaySpecs.getScale() * scale);
        this.height = (int) Math.round(image.getHeight() * DisplaySpecs.getScale() * scale);
    }
    
    /**
     * @param nwidth neue Breite unabhängig von der Breite des Bilds untereinbezug
     *               der Skalierung.
     */
    public void setWidth(double nwidth) {
        this.width = (int) Math.round(nwidth * DisplaySpecs.getScale() * scale);
    }
    
    /**
     * @param nheight neue Höhe unabhängig von der Breite des Bilds untereinbezug
     *                der Skalierung.
     */
    public void setHeight(double nheight) {
        this.height = (int) Math.round(nheight * DisplaySpecs.getScale() * scale);
    }

    /**
     * @return zusätzliche Skalierung zur Standartskalierung der Grafik
     */
    public double getScale() {
        return scale;
    }

    public void setAngle(int angle){
        this.angle = angle;
    }

}
