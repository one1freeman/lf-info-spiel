package de.gmi.lkinfo.roguelike.view;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends AbstractPanel {
    private final int titleSize;
    private final int screenWidth;
    private final int screenHeight;

    public MenuPanel()
    {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        screenWidth = gd.getDisplayMode().getWidth();
        screenHeight = gd.getDisplayMode().getHeight();

        int originalTitleSize = 16;
        int scale = 3;
        titleSize = originalTitleSize * scale;

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));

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
