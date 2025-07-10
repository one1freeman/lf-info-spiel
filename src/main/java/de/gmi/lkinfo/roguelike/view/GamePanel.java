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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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

import de.gmi.lkinfo.roguelike.model.entities.Pistol;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.entities.Shotgun;
import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import de.gmi.lkinfo.roguelike.util.Mathematics;

public class GamePanel extends AbstractPanel {
    private BufferedImage background;
    private final Set<String> pressedKeys = new HashSet<>();
    private Player player;
    private GraphicsEntity potionIcon;
    private Room room;
    private final int screenWidth;
    private final int screenHeight;
    private final double scale;
    private final GraphicsEntity cursor;
    private final GraphicsEntity healthBar;
    private final GraphicsEntity cooldownbar;
    private final GraphicsEntity health;
    private final GraphicsEntity cooldown;
    private final GraphicsEntity cooldown2;
    private final GraphicsEntity itemFrame;
    private SoundManager sound;
    private static int HEALTHBAR_X = 15;
    private static int HEALTHBAR_Y = 25;
    private static int HEALTH_BAR_SCALE = 2;
    private static double WIDTH_PARAM = 86;
    private static int COOLDOWNBAR_X = 305;
    private static int COOLDOWNBAR_Y = 30;
    private static double COOLDOWN_BAR_SCALE = 1.1;
    private static double maxBarHeight = 46;
    private static double ratio = 0;
    private static double maxBarWidth = 72;

    private int fps;

    public GamePanel(Player player, Room room) {
        this.player = player;
        this.room = room;

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        // screenWidth = gd.getDisplayMode().getWidth();
        // screenHeight = gd.getDisplayMode().getHeight();
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();
        scale = DisplaySpecs.getScale();
        cursor = new GraphicsEntity();
        cursor.setImage("cursor3.png");
        cursor.setVisible(true);
        cursor.setScale(2);
        healthBar = new GraphicsEntity();
        healthBar.setImage("Healthbarempty.png");
        cooldownbar = new GraphicsEntity();
        cooldownbar.setImage("cooldownbar.png");
        healthBar.setVisible(true);
        healthBar.setScale(HEALTH_BAR_SCALE);
        health = new GraphicsEntity();
        cooldown = new GraphicsEntity();
        health.setImage("rot.png");
        cooldown.setImage("cooldown.png");
        health.setVisible(true);
        health.setScale(HEALTH_BAR_SCALE);
        health.setHeight(7);
        health.setWidth(WIDTH_PARAM);
        cooldownbar.setVisible(true);
        cooldownbar.setScale(COOLDOWN_BAR_SCALE);
        cooldownbar.setWidth(10);
        cooldown.setVisible(true);
        cooldown.setScale(COOLDOWN_BAR_SCALE);
        cooldown.setWidth(8);
        cooldown2 = new GraphicsEntity();
        cooldown2.setVisible(true);
        cooldown2.setHeight(400);
        cooldown2.setImage("cooldown.png");
        itemFrame = new GraphicsEntity();
        itemFrame.setImage("item_frame.png");
        itemFrame.setVisible(true);
        itemFrame.setWidth(50);
        itemFrame.setScale(0.4);
        potionIcon = new GraphicsEntity();
        potionIcon.setImage("potion.png");
        potionIcon.setVisible(true);
        potionIcon.setScale(0.2);
        sound = new SoundManager();

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));

        try {
            this.background = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/Arena_rechte_Tür_zu.png"));
        } catch(IOException e) {
            e.printStackTrace();
        }

        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.requestFocusInWindow();

        //sound.playMusic(1);      //testweise abspielen einer temporären game Musik
        setupKeys();
        MouseListener();
        setCursor(java.awt.Toolkit.getDefaultToolkit().createCustomCursor(new BufferedImage(1,1,BufferedImage.TYPE_4BYTE_ABGR),new java.awt.Point(0,0),"NOCURSOR"));

        fps = 0;
    }

    /** 
     * Key-Setup
     */
    private void setupKeys() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW); // Changed for better focus handling
        ActionMap am = getActionMap();

        String[] keys = {"W", "A", "S", "D", "UP", "DOWN", "LEFT", "RIGHT", "SPACE", "Q", "1", "2", "K"};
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

    /** 
     * überprüft alle relevanten Tasteninputs
     * (aktuell: W,A,S,D : Spieler bewegen
     *           Space: Spieler greift an in Richtung der Mausposition
     */

     public void MouseListener() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                Point windowLocation = GamePanel.this.getLocationOnScreen();
                double absoluteMouseX = MouseInfo.getPointerInfo().getLocation().getX();
                double absoluteMouseY = MouseInfo.getPointerInfo().getLocation().getY();

                double relativeMouseX = absoluteMouseX - (windowLocation.x + player.getX() * scale);
                double relativeMouseY = absoluteMouseY - (windowLocation.y + player.getY() * scale);
                double direction[] = Mathematics.normalize(new double[]{relativeMouseX, relativeMouseY});
                if(e.getButton() == MouseEvent.BUTTON1){
                    player.attackPlayer(direction, player);
                } else if (e.getButton() == MouseEvent.BUTTON3){
                    player.meleeAttack(direction);
                }
            }
        });
     }

    private void updateKeys() {
        int dx = 0, dy = 0;

        if (pressedKeys.contains("W")) dy += -1;
        if (pressedKeys.contains("S")) dy +=  1;
        if (pressedKeys.contains("A")) dx += -1;
        if (pressedKeys.contains("D")) dx +=  1;

        if (dx != 0 || dy != 0) {
            player.move(new double[]{dx, dy});
        }

        //Q ist nur als temporärer input bis wir was besseres finden
        if (pressedKeys.contains("SPACE")) {
            player.dodge(new double[]{dx, dy});
        }
        
        if (pressedKeys.contains("1")) {
            player.setWeapon(new Pistol(1, 0.5, 15, room, true));
            player.setGunType("Pistol");
        }

        if (pressedKeys.contains("2")) {
            player.setWeapon(new Shotgun(1, 1, 15, room, true));
            player.setGunType("Shotgun");
        }
        // Use potion with Q
        if (pressedKeys.contains("Q") && player.hasPotion()) {
            player.usePotion();
        }
        
        if (pressedKeys.contains("K")) {
            player.setHealth(0);
            player.update();
        }
        //if (pressedKeys.contains("F")) {
        
    }   
    
    /** 
     * Updatet FPS
     * @param fps
     */
    public void updateFPS(int fps)
    {
        this.fps = fps;
    }
        
    /** 
     * Zeichnet Health-Bar
     * @param g
     */
    public void paintHealthBar(Graphics g)
    {
        double displayScale = DisplaySpecs.getScale();
        System.out.println("Health: " + player.getHealth() + " / " + player.getMaxHealth());
        health.setWidth(WIDTH_PARAM * ((double)player.getHealth()/(double)player.getMaxHealth()));
        healthBar.paintLeftEdge(HEALTHBAR_X*displayScale, HEALTHBAR_Y*displayScale, g);
        health.paintLeftEdge((HEALTHBAR_X + 18)*displayScale, (HEALTHBAR_Y - 1)*displayScale, g);
    }

    public void paintCooldown(Graphics g){

        double displayScale = DisplaySpecs.getScale();
        cooldownbar.paintLeftEdge(COOLDOWNBAR_X*displayScale, COOLDOWNBAR_Y*displayScale, g);
        ratio = (double)player.getTimeSinceDodge() / (double)player.getDodgeCoolDown();
        double barHeight = maxBarHeight * Math.min(ratio, 1.0);
        double bottomY = (COOLDOWNBAR_Y - 6 + maxBarHeight) * displayScale;
        cooldownbar.setHeight(maxBarHeight + 2);
        cooldown.setHeight(barHeight);
        cooldown.paintLeftEdgeBottomToTop((COOLDOWNBAR_X + 2)*displayScale, bottomY, g);
    }

    public void paintCooldown2(Graphics g){

        double displayScale = DisplaySpecs.getScale();
        ratio = (System.currentTimeMillis()-(double)player.getWeapon().getLastShot())/(double)player.getWeapon().cooldown();
        double barWidth = maxBarWidth * Math.min(ratio, 1.0);
        if(Math.min(ratio, 1.0) == 1.0){
            cooldown2.setAlpha(0.0f);
        } else {
            cooldown2.setAlpha(0.5f);
        }
        cooldown2.setWidth(barWidth);
        cooldown2.setHeight(72);
        cooldown2.paintLeftEdge(72 * displayScale, 432 * displayScale, g);
        cooldown2.setAlpha(0.5f);
    }

    public void paintcursor(Graphics g){

        Point windowLocation = GamePanel.this.getLocationOnScreen();
        double absoluteMouseX = MouseInfo.getPointerInfo().getLocation().getX();
        double absoluteMouseY = MouseInfo.getPointerInfo().getLocation().getY();

        double relativeX = (absoluteMouseX - windowLocation.x) / scale;
        double relativeY = (absoluteMouseY - windowLocation.y) / scale;
        cursor.paintCenter(relativeX, relativeY, g);

    }


    /** 
     * Zeichnet FPS-Counter
     * @param g
     */
    private void paintFPS(Graphics g)
    {
        String fpsString = Integer.toString(fps);
        for (int i = fpsString.length(); i < 2; i++)
        {
            fpsString = "0" + fpsString;
        }
        g.setFont(new Font(this.getFont().getFamily(), Font.PLAIN, (int)(this.getFont().getSize()*scale)));
        g.setColor(Color.WHITE);
        
        FontMetrics metrics = g.getFontMetrics();
        g.drawString(fpsString + " FPS", (int)(scale*10), (int)(scale*50) + metrics.getAscent());
    }

    /**
     * Zeichnet den Item-Frame und das aktuelle Item
     * @param g
     */
    private void paintItemFrame(Graphics g)
    {
        double displayScale = DisplaySpecs.getScale();

        double frameX = screenWidth - 1400 * displayScale;
        double frameY = screenHeight - 320 * displayScale;

        itemFrame.paintLeftEdge(frameX, frameY, g);

        if (player.getWeapon() != null) {
            GraphicsEntity weaponGraphics = player.getWeapon().getGraphicsEntity();
            if (weaponGraphics != null) {
                weaponGraphics.paintLeftEdge(frameX + 200 * displayScale, frameY + 33 * displayScale, g);
            }
        }
    }
    
    /** 
     * Zeichnet alles
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            g.drawImage(background, 0, 0, screenWidth, screenHeight, null);
        }

        room.paintEntities(g);

        this.paintHealthBar(g);
        this.paintCooldown(g);
        this.paintFPS(g);
        this.paintItemFrame(g);
        this.paintcursor(g);
        this.paintCooldown2(g);

        int potionCount = player.getPotionCount();
        int iconSpacing = 60;
        int totalWidth = (potionCount * iconSpacing);
        int startX = getWidth() / 2 - totalWidth / 4;
        int potionY = 35;
        for (int i = 0; i < potionCount; i++) {
            potionIcon.paintLeftEdge(startX + i * iconSpacing, potionY, g);
        }
    }

    /** 
     * Notifier
     */
    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
    }

     /** 
     * Update
     */
    public void update(){
        updateKeys();
        this.repaint();
    }

    public void setTransit(boolean transit){
        if(transit){
            try {
                this.background = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/Arena_mit_2_offenen_Türen.png"));
            } catch(IOException e) {
                e.printStackTrace();
            }
        } else if (!transit) {
            try {
                this.background = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/Arena_rechte_Tür_zu.png"));
            } catch(IOException e) {
                e.printStackTrace();
            }
        }
    }

}