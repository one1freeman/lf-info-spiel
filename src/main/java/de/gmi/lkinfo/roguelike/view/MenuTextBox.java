package de.gmi.lkinfo.roguelike.view;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;

/**
 * MenuTextBox-Steuerelement
 * @author Roman
 */
public class MenuTextBox extends Canvas
{
    private String text;
    private boolean focused;
    
    /**
     * Erzeugt einen neuen MenuButton mit Text.
     */
    public MenuTextBox()
    {
        this("");
    }
    
    /**
     * Erzeugt einen neuen MenuButton mit Text.
     * @param text Text
     */
    public MenuTextBox(String text)
    {
        super();
        this.setSize(100, 30);
        setText(text);
        setForeground(Color.WHITE);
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
     * Aktuell ist der Text immer links zentriert.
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
        int fontX = 0;
        int fontY = (this.getHeight() + metrics.getAscent() - metrics.getDescent() - metrics.getLeading()) / 2;
        
        g.setColor(this.getForeground());
        // Wenn im Fokus, dann Cursor zeichnen
        if (focused)
            g.drawString(text + "_", fontX, fontY);
        else
            g.drawString(text, fontX, fontY);
    }
}
