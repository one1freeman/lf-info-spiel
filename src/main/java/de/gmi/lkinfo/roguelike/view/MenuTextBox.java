package de.gmi.lkinfo.roguelike.view;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * MenuTextBox-Steuerelement
 * @author Roman
 */
public class MenuTextBox extends Canvas
{
    private String text;
    private boolean focused;
    
    /**
     * Erzeugt eine neue MenuTextBox.
     */
    public MenuTextBox()
    {
        this("");
    }
    
    /**
     * Erzeugt eine neue MenuTextBox mit Text.
     * @param text Text
     */
    public MenuTextBox(String text)
    {
        super();
        this.setSize(100, 30);
        setText(text);
        setForeground(Color.WHITE);
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Wenn Backspace gedrückt und nicht leer, letztes Zeichen löschen
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    if (getText().length() > 0) {
                        String shorterStr = getText().substring(0, getText().length() - 1);
                        setText(shorterStr);
                    }
                }
                // Wenn Tastendruck normales Zeichen ist, Zeichen dem Text anhängen
                else if (e.getKeyChar() != KeyEvent.CHAR_UNDEFINED)
                {
                    if (getText().length() < 12){
                        setText(getText() + e.getKeyChar());
                    }
                }
            }
        });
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
     * Aktuell ist der Text immer links zentriert.
     * @param text
     */
    public void setText(String text)
    {
        this.text = text;
        validate();
        repaint();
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
        // Wenn im Fokus, dann Text mit Cursor zeichnen
        if (focused)
            g.drawString(text + "_", fontX, fontY);
        // Sonst ohne
        else
            g.drawString(text, fontX, fontY);
    }
}
