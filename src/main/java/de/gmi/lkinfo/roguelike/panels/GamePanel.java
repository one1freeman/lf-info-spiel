package de.gmi.lkinfo.roguelike.panels;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class GamePanel extends JPanel {
    private BufferedImage background;

    public GamePanel()
    {
        int originalTitleSize = 16;
        int scale = 3;
        int maxScreenCol = 28;
        int maxScreenRow = 15;

        int titleSize = originalTitleSize * scale;
        int screenWidth = titleSize * maxScreenCol;
        int screenHeight = titleSize * maxScreenRow;

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        try {
            this.background = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/background.png"));
        } catch(IOException e) {
            e.printStackTrace();
        }
        this.setDoubleBuffered(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(this.background, 0, 0, null);
    }
}
