package de.gmi.lkinfo.roguelike.view;

import java.awt.Canvas;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;

/**
 * MenuLabel-Steuerelement
 * Beschriftung
 * @author Roman
 */
public class MenuLabel extends Canvas
{
    private String text;
    
    /**
     * Erzeugt ein neues MenuLabel mit leerem Text.
     * @param font Schriftart
     */
    public MenuLabel(Font font)
    {
        this(font, "");
    }
    
    /**
     * Erzeugt ein neues MenuLabel mit Text.
     * @param font Schriftart
     * @param text Text
     */
    public MenuLabel(Font font, String text)
    {
        super();
        this.setFont(font);
        this.setText(text);
    }
    
    /**
     * Gibt den Text zurück.
     * @return
     */
    public String getText()
    {
        return text;
    }
    
    /**
     * Legt den Text fest.
     * Aktuell ist der Text immer zentriert.
     * @param text
     */
    public void setText(String text)
    {
        this.text = text;
    }
    
    /**
     * Zeichnet das Steuerelement.
     * Bitte ohne guten Grund nicht außerhalb dieser Klasse verwenden. Pfui böse!
     * @param g das Grafikobjekt, mit dem gezeichnet werden soll
     */
    @Override
    public void paint(Graphics g)
    {
        FontMetrics metrics = this.getFontMetrics(this.getFont());
        int fontX = (this.getWidth() - metrics.stringWidth(text)) / 2;
        int fontY = (this.getHeight() + metrics.getAscent() - metrics.getDescent() - metrics.getLeading()) / 2;
        
        g.setColor(this.getForeground());
        g.drawString(text, fontX, fontY);
    }
}