package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.entities.Weapon;
import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.list.List;

public class Game implements Runnable
{
    private static volatile Game game = null;
    private GameWindow gameWindow;

    private long lastFrameTime;

    Thread gameThread;
    Player player;
    Room room;
    
    private Game()
    {
        player = buildStandartPlayer();
        room = new Room(player);
        buildEnemy(300, 300,3, 5);
        buildEnemy(550, 300, 3 ,3);
        gameWindow = new GameWindow(player, room);
        lastFrameTime = System.currentTimeMillis();
        startGameThread();
    }

    public static Game getInstance()
    {
        if (game == null)
        {
            game = new Game();
        }
        return game;
    }
    
    public void update()
    {
        this.gameWindow.update();
        room.updateEntities();
    }
    
    public void checkCollision()
    {
        System.out.println("check collision");
    }
    
    public void checkGameOver()
    {
        System.out.println("check game over");
    }
    
    public void gameOver()
    {
        
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        int FPS = 60;
        double drawInterval = (double) 1000 / FPS;
        double delta = 0;
        long lastTime = System.currentTimeMillis();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while(gameThread != null) {
            currentTime = System.currentTimeMillis();

            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if(delta >= 1) {
                update();
                delta--;
                drawCount++;
            }

            if(timer >= 1000){
                //System.out.println("FPS: " + drawCount); // wird nun im GUI gezeigt
                this.gameWindow.updateFPS(drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public Player buildStandartPlayer() {
        Player player = new Player();
        player.setX(800);
        player.setY(300);
        player.setSpeed(8);
        player.setWidth(200);
        player.setHealth(10);
        player.setWeapon(new Weapon(1, 500, 50));
        return player;
    }

    public void buildEnemy(int x, int y, int speed, int health) {
        Enemy enemy = new Enemy();
        enemy.setSpeed(speed);
        enemy.setWidth(200);
        enemy.setX(x);
        enemy.setY(y);
        enemy.setHealth(health);
        room.insertEnemy(enemy);
    }
}
