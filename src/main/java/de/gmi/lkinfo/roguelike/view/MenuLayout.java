package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import java.awt.Font;
import static java.awt.image.ImageObserver.SOMEBITS;
import static java.awt.image.ImageObserver.WIDTH;
import javax.swing.JLabel;

/**
 * MenuLayout
 * Klasse mit Layoutwerten für Menüs
 * Alle Werte sind skaliert
 * @author Roman
 */
public class MenuLayout
{
    private static final Font defaultFont = new JLabel().getFont();
    private static Font customFont = null;
    
    /**
     * Gibt die Titelschriftgröße zurück.
     * @return die Titelschriftgröße
     */
    public static int getTitleFontSize() {
        return Math.round((float)DisplaySpecs.getHeight() / (float)7.2);
    }

    /**
     * Gibt die Schaltflächenschriftgröße zurück.
     * @return die Schaltflächenschriftgröße
     */
    public static int getButtonFontSize() {
        return Math.round((float)DisplaySpecs.getHeight() / (float)10);
    }

    public static int getStoryFontSize() {
        return Math.round((float)DisplaySpecs.getHeight() / (float)24);
    }

    /**
     * Gibt die Schaltflächenrandstärke zurück.
     * @return die Schaltflächenrandstärke
     */
    public static int getButtonBorderThickness() {
        return Math.round((float)DisplaySpecs.getHeight() / (float)72);
    }
    
    /**
     * Gibt die Schriftart ohne Beachtung der Größe zurück.
     * @return die Schriftart
     */
    public static Font getFont()
    {
        if (customFont != null)
            return customFont;
        else {
            customFont = CustomFont.getInstance().registerAndGetFontFromFile("/UV7-Pixelfont-2.ttf", WIDTH, SOMEBITS);
            if (customFont != null)
                return customFont;
            else
                return defaultFont;
        }
    }
    
    /**
     * Gibt die Schriftart mit Größe für Titel zurück
     * @return die Schriftart
     */
    public static Font getTitleFont() {
        return new Font(getFont().getName(), Font.PLAIN, getTitleFontSize());
    }

    /**
     * Gibt die Schriftart mit Größe für Schaltflächen zurück
     * @return die Schriftart
     */
    public static Font getButtonFont() {
        return new Font(getFont().getName(), Font.PLAIN, getButtonFontSize());
    }   

    public static Font getStoryFont() {
        return new Font(getFont().getName(), Font.PLAIN, getStoryFontSize());
    }  
}
