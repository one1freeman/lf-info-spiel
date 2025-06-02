package de.gmi.lkinfo.roguelike.view;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import de.gmi.lkinfo.roguelike.keyhandler.GameKeyListener;
import de.gmi.lkinfo.roguelike.model.entities.Player;


public class GamePanel extends JPanel {
    private BufferedImage background;
    private GameKeyListener keyHandler;
    private Player player;
    private int titleSize;

    public GamePanel(Player player)
    {
        this.keyHandler = new GameKeyListener(player);

        this.player = player;

        int originalTitleSize = 16;
        int scale = 3;
        int maxScreenCol = 28;
        int maxScreenRow = 15;

        titleSize = originalTitleSize * scale;
        int screenWidth = titleSize * maxScreenCol;
        int screenHeight = titleSize * maxScreenRow;

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        try {
            this.background = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/background.png"));
        } catch(IOException e) {
            e.printStackTrace();
        }
        this.setDoubleBuffered(true);
        this.addKeyListener(this.keyHandler);
        this.setFocusable(true);
        this.requestFocusInWindow();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(this.background, 0, 0, null);

        Graphics2D g2 = (Graphics2D)g;

        g2.setColor(Color.white);

        g2.fillRect(player.x, player.y, titleSize, titleSize);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
    }
}
