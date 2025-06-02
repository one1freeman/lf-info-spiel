package de.gmi.lkinfo.roguelike.view;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.awt.event.ActionEvent;

import de.gmi.lkinfo.roguelike.model.entities.Player;

public class GamePanel extends AbstractPanel {
    private BufferedImage background;
    private final Set<String> pressedKeys = new HashSet<>();
    private final Player player;
    private final int titleSize;
    private final int screenWidth;
    private final int screenHeight;

    public GamePanel(Player player) {
        this.player = player;

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        screenWidth = gd.getDisplayMode().getWidth();
        screenHeight = gd.getDisplayMode().getHeight();

        int originalTitleSize = 16;
        int scale = 3;
        titleSize = originalTitleSize * scale;

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));

        try {
            this.background = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/background.png"));
        } catch(IOException e) {
            e.printStackTrace();
        }

        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.requestFocusInWindow();

        setupKeys();
    }

    private void setupKeys() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW); // Changed for better focus handling
        ActionMap am = getActionMap();

        String[] keys = {"W", "A", "S", "D"};
        for (String key : keys) {
            im.put(KeyStroke.getKeyStroke("pressed " + key), key + "pressed");
            im.put(KeyStroke.getKeyStroke("released " + key), key + "released");

            am.put(key + "pressed", new AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    pressedKeys.add(key);
                }
            });
            am.put(key + "released", new AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    pressedKeys.remove(key);
                }
            });
        }
    }

    public void updateMovement() {
        int dx = 0, dy = 0;
        int speed = 5;

        if (pressedKeys.contains("W")) dy -= speed;
        if (pressedKeys.contains("S")) dy += speed;
        if (pressedKeys.contains("A")) dx -= speed;
        if (pressedKeys.contains("D")) dx += speed;

        if (dx != 0 || dy != 0) {
            player.move(dx, dy);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            g.drawImage(background, 0, 0, getPanelWidth(), getPanelHeight(), null);
        }

        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(Color.white);
        g2.fillRect(player.x, player.y, titleSize, titleSize);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
    }

    public void update(){
        updateMovement();
        this.repaint();
    }

    public int getPanelWidth() {
        return screenWidth;
    }

    public int getPanelHeight() {
        return screenHeight;
    }
}