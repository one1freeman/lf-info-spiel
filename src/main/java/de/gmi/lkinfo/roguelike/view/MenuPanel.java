package de.gmi.lkinfo.roguelike.view;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;

    public MenuPanel()
    {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        screenWidth = gd.getDisplayMode().getWidth();
        screenHeight = gd.getDisplayMode().getHeight();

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
