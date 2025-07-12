package de.gmi.lkinfo.roguelike.view;

import java.awt.Canvas;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;

/**
 * Label, das Highscores anzeigt
 * @author Roman
 */
public class ScoreboardLabel extends Canvas
{
    private ArrayList<SimpleEntry<String, Integer>> data;
    private boolean showIndex;
    
    /**
     * Erzeugt ein neues HighscoreLabel mit Text.
     * @param data Die Scoreboard-Daten
     */
    public ScoreboardLabel(ArrayList<SimpleEntry<String, Integer>> data)
    {
        super();
        showIndex = true;
        this.setData(data);
    }
    
    /**
     * Gibt die Daten zurück.
     * @return die Daten
     */
    public ArrayList<SimpleEntry<String, Integer>> getData()
    {
        return data;
    }
    
    /**
     * Legt die Daten fest.
     * @param data die Daten
     */
    public void setData(ArrayList<SimpleEntry<String, Integer>> data)
    {
        this.data = data;
        this.revalidate();
        this.repaint();
    }
    
    /**
     * Gibt zurück, ob der Index (Positionierung/"Plätze") angezeigt werden soll
     * @return den Zustand
     */
    public boolean getShowIndex()
    {
        return showIndex;
    }
    
    /**
     * Legt fest, ob der Index angezeigt werden soll
     * @param showIndex
     */
    public void setShowIndex(boolean showIndex)
    {
        this.showIndex = showIndex;
        if (this.showIndex != showIndex) {
            this.revalidate();
            this.repaint();
        }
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
        // Zeilenweise zeichnen
        for (int i = 0; i < data.size(); i++)
        {
            String name = data.get(i).getKey();
            String score = data.get(i).getValue().toString();
            String index = Integer.toString(i + 1);
            
            // Index rechtsbündig am linken Rand
            int fontXIndex = metrics.stringWidth("000") - metrics.stringWidth(index);
            // Name linksbündig rechts daneben
            int fontXName = metrics.stringWidth("0000");
            // Score rechtsbündig am rechten Rand
            int fontXScore = getWidth() - metrics.stringWidth(score);
            
            int singleLineHeight = metrics.getAscent();
            int totalLineHeight = singleLineHeight * data.size();
            
            int fullSingleLineHeight = singleLineHeight - metrics.getDescent() - metrics.getLeading();
            int fontY = ((getHeight() - totalLineHeight - metrics.getDescent() - metrics.getLeading()) / 2) + (singleLineHeight * (i + 1));
            
            // Wenn gewünscht, den Index zeichnen
            if (showIndex)
                g.drawString(index, fontXIndex, fontY);
            // Den Namen zeichnen
            g.drawString(name, fontXName, fontY);
            // Damit man auch bei ägypterimitierenden Taubenmelancholikern den Score ordentlich sehen kann, erst den Bereich unter dem Score putzen und dann drauf zeichnen
            g.setColor(MenuColors.BACKGROUND);
            g.fillRect(fontXScore - fullSingleLineHeight / 5, fontY - (fullSingleLineHeight * 5 / 4), (metrics.stringWidth(score) * 6 / 4), fullSingleLineHeight * 7 / 5);
            g.setColor(MenuColors.FOREGROUND);
            g.drawString(score, fontXScore, fontY);
        }
    }
}