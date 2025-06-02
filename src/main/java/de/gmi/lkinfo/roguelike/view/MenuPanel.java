package de.gmi.lkinfo.roguelike.view;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends AbstractPanel {
    public MenuPanel()
    {
        int originalTitleSize = 16;
        int scale = 3;
        int maxScreenCol = 28;
        int maxScreenRow = 15;

        int titleSize = originalTitleSize * scale;
        int screenWidth = titleSize * maxScreenCol;
        int screenHeight = titleSize * maxScreenRow;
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
