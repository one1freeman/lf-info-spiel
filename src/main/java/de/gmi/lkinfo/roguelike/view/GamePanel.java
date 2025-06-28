package de.gmi.lkinfo.roguelike.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.MouseInfo;
import java.awt.Point;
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
import de.gmi.lkinfo.roguelike.model.entities.Projectile;
import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.Mathe;

public class GamePanel extends AbstractPanel {
    private BufferedImage background;
    private final Set<String> pressedKeys = new HashSet<>();
    private final Player player;
    private Room room;
    private final int titleSize;
    private final int screenWidth;
    private final int screenHeight;
    private final GraphicsEntity healthBar;
    private SoundManager sound;
    
    private int fps;

    public GamePanel(Player player, Room room) {
        this.player = player;
        this.room = room;

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        // screenWidth = gd.getDisplayMode().getWidth();
        // screenHeight = gd.getDisplayMode().getHeight();
        screenWidth = 1280;     // standardisierte screen größe bis window scaling implementiert
        screenHeight = 720;
        healthBar = new GraphicsEntity();
        healthBar.setImage("Healthbar.png");
        healthBar.setDimensions(2);
        healthBar.setVisible(true);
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

        //sound.playMusic(1);      //testweise abspielen einer temporären game Musik
        setupKeys();

        fps = 0;
    }

    private void setupKeys() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW); // Changed for better focus handling
        ActionMap am = getActionMap();

        String[] keys = {"W", "A", "S", "D", "UP", "DOWN", "LEFT", "RIGHT", "SPACE"};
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
        int dY = 0, dX = 0;

        if (pressedKeys.contains("W")) dy += -1;
        if (pressedKeys.contains("S")) dy +=  1;
        if (pressedKeys.contains("A")) dx += -1;
        if (pressedKeys.contains("D")) dx +=  1;

        if (dx != 0 || dy != 0) {
            player.move(new int[]{dx, dy}, screenWidth,screenHeight,titleSize);
            //out of bounds überprüfung
            int newX = Math.max(90, Math.min(screenWidth - titleSize + 10, player.getX()));
            int newY = Math.max(50, Math.min(screenHeight - titleSize - 60, player.getY()));
            if (newX != player.getX() || newY != player.getY()){
                player.setX(newX);
                player.setY(newY);
            }
        }
        Point windowLocation = this.getLocationOnScreen();
        double absoluteMouseX = MouseInfo.getPointerInfo().getLocation().getX();
        double absoluteMouseY = MouseInfo.getPointerInfo().getLocation().getY();
    
        double relativeMouseX = absoluteMouseX - (windowLocation.x + player.getX());
        double relativeMouseY = absoluteMouseY - (windowLocation.y + player.getY());
    

        if (pressedKeys.contains("SPACE")){
            Projectile projectiletmp = player.attack(Mathe.normalize(new int[]{(int)relativeMouseX, (int)relativeMouseY}));
            if (projectiletmp != null){
                sound.playSoundEffect(29);
            }
        }
    }   
    
    public void updateFPS(int fps)
    {
        this.fps = fps;
    }
        
    public void paintHealthBar(Graphics g)
    {
        
        if(player.getHealth() >= 3){
            healthBar.setImage("Healthbar.png");
        }

        if(player.getHealth() <= 0){
            healthBar.setImage("Healthbarempty.png");
        }

        if(player.getHealth() <= 0){
            healthBar.setImage("Healthbarempty.png");
        }

        healthBar.paint(103,50,g);
    }

    private void paintFPS(Graphics g)
    {
        String fpsString = Integer.toString(fps);
        for (int i = fpsString.length(); i < 2; i++)
        {
            fpsString = "0" + fpsString;
        }
        g.setFont(new Font(this.getFont().getFamily(), Font.PLAIN, this.getFont().getSize()));
        g.setColor(Color.WHITE);
        
        FontMetrics metrics = g.getFontMetrics();
        g.drawString(fpsString + " FPS", 10, 10 + metrics.getAscent());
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
        room.paintEntities(g);
        
        this.paintFPS(g);
        this.paintHealthBar(g);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
    }

    public void update(){
        updateKeys();
        this.repaint();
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