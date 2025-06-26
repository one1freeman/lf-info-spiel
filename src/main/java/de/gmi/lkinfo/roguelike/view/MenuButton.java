package de.gmi.lkinfo.roguelike.view;

import java.awt.BasicStroke;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;

/**
 * MenuButton-Steuerelement
 * Schaltfläche
 * @author Roman
 */
public class MenuButton extends Canvas
{
    private String text;
    private int borderThickness;
    private boolean mouseActive;
    private Color backgroundNormal;
    private Color backgroundHover;
    private Color backgroundPressed;
    
    /**
     * Erzeugt einen neuen MenuButton mit Text.
     * @param font Schriftart
     * @param text Text
     */
    public MenuButton(Font font, String text)
    {
        super();
        this.setSize(100, 30);
        setFont(font);
        setText(text);

        setBackgroundNormal(Color.DARK_GRAY);
        setBackgroundHover(Color.GRAY);
        setBackgroundPressed(Color.BLACK);
        setForeground(Color.WHITE);
        
        mouseActive = false;
        
        this.addMouseListener(new java.awt.event.MouseAdapter() {
            
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setBackground(getBackgroundHover());
                mouseActive = true;
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                setBackground(getBackgroundNormal());
                mouseActive = false;
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                setBackground(getBackgroundPressed());
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                if (mouseActive)
                    setBackground(getBackgroundHover());
                else
                    setBackground(getBackgroundNormal());
            }
        });
    }
    
    /**
     * Erzeugt einen neuen MenuButton mit leerem Text.
     * @param font Schriftart
     */
    public MenuButton(Font font)
    {
        this(font, "");
    }
    
    /**
     * Gibt den Text zurück.
     * @return den Text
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
     * Gibt die Randstärke zurück
     * (nach innen, in Pixel).
     * @return die Rantstärke
     */
    public int getBorderThickness()
    {
        return borderThickness;
    }
    
    /**
     * Legt die Randstärke fest
     * (nach innen, in Pixel).
     * @param borderThickness die Randstärke
     */
    public void setBorderThickness(int borderThickness)
    {
        this.borderThickness = borderThickness;
    }
    
    /**
     * OBACHT! Gibt NICHT die "normale" Hintergrundfarbe, sondern die Farbe, die das Steuerelement aktuell annimmt!
     * Dadurch kann u.U. eine ungewollte Farbe ausgegeben werden, z.B. wenn das Steuerelement gerade gedrückt ist.
     * Um die Hintergrundfarbe für den Grundzustand zu bekommen, bitte getBackgroundNormal() verwenden!
     * @return VERMUTLICH NICHT die gewollte Hintergrundfarbe
     */
    @Override
    public Color getBackground()
    {
        return super.getBackground();
    }
    
    /**
     * OBACHT! Legt NICHT die "normale" Hintergrundfarbe fest, sondern die Farbe, die das Steuerelement aktuell annimmt!
     * Diese Methode hat für die Verwendung außerhalb dieser Klasse KEINEN sinnvollen Nutzen.
     * Um die Hintergrundfarbe für den Grundzustand festzulegen, bitte getBackgroundNormal() verwenden!
     * @param color die gewollte Hintergrundfarbe
     */
    @Override
    public void setBackground(Color color)
    {
        super.setBackground(color);
    }
    
    /**
     * Gibt die "normale" Hintergrundfarbe (für den Grundzustand) aus.
     * @return die Hintergrundfarbe
     */
    public Color getBackgroundNormal()
    {
        return backgroundNormal;
    }
    
    /**
     * Legt die "normale" Hintergrundfarbe (für den Grundzustand) fest.
     * @param color die Hintergrundfarbe
     */
    public void setBackgroundNormal(Color color)
    {
        backgroundNormal = color;
        setBackground(color);
    }
    
    /**
     * Gibt die Hintergrundfarbe aus, die erscheint, wenn sich der Cursor über das Steuerelement bewegt.
     * @return die Hintergrundfarbe
     */
    public Color getBackgroundHover()
    {
        return backgroundHover;
    }
    
    /**
     * Legt die Hintergrundfarbe fest, die erscheint, wenn sich der Cursor über das Steuerelement bewegt.
     * @param color die Hintergrundfarbe
     */
    public void setBackgroundHover(Color color)
    {
        backgroundHover = color;
    }
    
    /**
     * Gibt die Hintergrundfarbe zurück, die erscheint, wenn die Schaltfläche gedrückt wird.
     * @return die Hintergrundfarbe
     */
    public Color getBackgroundPressed()
    {
        return backgroundPressed;
    }
    
    /**
     * Legt die Hintergrundfarbe fest, die erscheint, wenn die Schaltfläche gedrückt wird.
     * @param color die Hintergrundfarbe
     */
    public void setBackgroundPressed(Color color)
    {
        backgroundPressed = color;
    }
    
    /**
     * Zeichnet das Steuerelement.
     * Bitte ohne guten Grund nicht außerhalb dieser Klasse verwenden. Pfui böse!
     * @param g das Grafikobjekt, mit dem gezeichnet werden soll
     */
    @Override
    public void paint(Graphics g)
    {
        super.paint(g);
        FontMetrics metrics = this.getFontMetrics(this.getFont());
        int fontX = (this.getWidth() - metrics.stringWidth(text)) / 2;
        int fontY = (this.getHeight() + metrics.getAscent() - metrics.getDescent() - metrics.getLeading()) / 2;
        
        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(this.getForeground());
        g2.setStroke(new BasicStroke(borderThickness));
        g2.drawRect(0, 0, this.getWidth(), this.getHeight());
        g2.drawString(text, fontX, fontY);
        g2.dispose();
    }
}
