package de.gmi.lkinfo.roguelike.view;

import java.awt.Dimension;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;

import javax.swing.JLabel;

public class MenuPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;

    public MenuPanel()
    {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        // screenWidth = gd.getDisplayMode().getWidth();
        // screenHeight = gd.getDisplayMode().getHeight();
        screenWidth = 1280;     // standartisierte screen größe bis window scaling implementiert
        screenHeight = 720;

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        JLabel title = new JLabel("Menü");
        this.add(title);

        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.requestFocusInWindow();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
    }

    public void update(){
        this.repaint();
    }
}
