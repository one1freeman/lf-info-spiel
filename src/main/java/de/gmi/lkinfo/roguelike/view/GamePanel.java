package de.gmi.lkinfo.roguelike.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import javax.imageio.ImageIO;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;

import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.levels.Room;

public class GamePanel extends AbstractPanel {
    private BufferedImage background;
    private final Set<String> pressedKeys = new HashSet<>();
    private final Player player;
    private Room room;
    private final int titleSize;
    private final int screenWidth;
    private final int screenHeight;

    private SoundManager sound; 


    public GamePanel(Player player, Room room) {
        this.player = player;
        this.room = room;

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        // screenWidth = gd.getDisplayMode().getWidth();
        // screenHeight = gd.getDisplayMode().getHeight();
        screenWidth = 1280;     // standartisierte screen größe bis window scaling implementiert
        screenHeight = 720;
        sound = new SoundManager();

        int originalTitleSize = 16;
        int scale = 6;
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

        this.playMusic(1);      //testweise abspielen einer temporären game Musik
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

    public void updateKeys() {
        int dx = 0, dy = 0;

        if (pressedKeys.contains("W")) dy += -1;
        if (pressedKeys.contains("S")) dy +=  1;
        if (pressedKeys.contains("A")) dx += -1;
        if (pressedKeys.contains("D")) dx +=  1;

        if (dx != 0 || dy != 0) {
            player.move(new int[]{dx, dy});
            //out of bounds überprüfung
            int newX = Math.max(50, Math.min(screenWidth - titleSize - 40, player.x));
            int newY = Math.max(50, Math.min(screenHeight - titleSize - 60, player.y));
            if (newX != player.x || newY != player.y){
            player.absoluteMove(newX, newY);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            g.drawImage(background, 0, 0, screenWidth, screenHeight, null);
        }

        // Graphics2D g2 = (Graphics2D)g;
        // g2.setColor(Color.white);
        // g2.fillRect(player.x, player.y, titleSize, titleSize);
        player.paint(g);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
    }

    public void update(){
        updateKeys();
        /** muss noch auf neue Liste angepasst werden
         * for (Enemy e : room.getEnemies()) {
         *  e.update(player);
         *      detect collision with player here
         *   }
         */
        this.repaint();
    }

    public void playMusic(int i)        //Methode um Musik abzuspielen
    {
        try{
            // sound.setFile(i);
            // sound.play();
            // sound.loop();
        } catch(Exception e){
            System.out.println(e);
        }

    }
    public void playSoundEffect(int i)      //Methode um einen Soundeffekt abzuspielen
    {
        try{
            sound.setFile(i);
            sound.play();
        } catch(Exception e){
            System.out.println(e);
        }

    }
    public void stopMusic()         // Methode um Musik wieder zu beenden
    {
        sound.stop();
    }

    public int getWidth(){
        return this.screenWidth;
    }

    public int getHeight(){
        return this.screenHeight;
    }

    public int getTitleSize(){
        return this.titleSize;
    }
}