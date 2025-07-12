package de.gmi.lkinfo.roguelike.view;

import java.awt.Canvas;
import java.awt.Dimension;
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
    private boolean alignRight;
    
    /**
     * Erzeugt ein neues MenuLabel mit leerem Text.
     */
    public MenuLabel()
    {
        this("");
    }
    
    /**
     * Erzeugt ein neues MenuLabel mit Text.
     * @param text Text
     */
    public MenuLabel(String text)
    {
        super();
        alignRight = false;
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
        this.revalidate();
        this.repaint();
    }
    
    /**
     * Passt die Breite des Steuerelements an den Text an
     * @param padding Abstand innen vom Rand zum Text
     */
    public void adjustWidthToText(int padding)
    {
        FontMetrics metrics = this.getFontMetrics(this.getFont());
        int width = metrics.stringWidth(getText()) + (padding * 2);
        setMaximumSize(new Dimension(width, getHeight()));
        setSize(new Dimension(width, getHeight()));
    }
    
    /**
     * Gibt zurück, ob der Text rechtsbündig ist.
     * @return den Zustand
     */
    public boolean getAlignRight()
    {
        return alignRight;
    }
    
    /**
     * Legt fest, ob der Text rechtsbündig ist.
     * @param alignRight
     */
    public void setAlignRight(boolean alignRight)
    {
        this.alignRight = alignRight;
    }
    
    /**
     * Zeichnet das Steuerelement.
     * Bitte ohne guten Grund nicht außerhalb dieser Klasse verwenden. Pfui böse!
     * @param g das Grafikobjekt, mit dem gezeichnet werden soll
     */
    @Override
    public void paint(Graphics g)
    {
        FontMetrics metrics = getFontMetrics(this.getFont());
        g.setColor(getForeground());
        String lineBreak = System.lineSeparator();
        String[] lines = getText().split(lineBreak);
        // Zeilenweise zeichnen
        for (int i = 0; i < lines.length; i++)
        {
            int fontX;
            if (alignRight)
                fontX = getWidth() - metrics.stringWidth(lines[i]);
            else 
                fontX = (getWidth() - metrics.stringWidth(lines[i])) / 2;
            
            int singleLineHeight = metrics.getAscent();
            int totalLineHeight = singleLineHeight * lines.length;
            
            // Höhenberechnung
            // 1. Die normale Größenberechnungsformel (Container-Element)/2 auf die insgesamte Zeilenhöhe anwenden
            // 2. Im Prinzip pro Zeilenindex i die Zeilenhöhe (i+1)-mal von 1. abziehen
            // und dann noch ein paar andere und gruselige Dinge tun damit es geht. Boah
            int fontY = ((getHeight() - totalLineHeight - metrics.getDescent() - metrics.getLeading()) / 2) + (singleLineHeight * (i+1));
            g.drawString(lines[i], fontX, fontY);
        }
    }
}