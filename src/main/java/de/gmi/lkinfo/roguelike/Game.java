package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.entities.Weapon;
import de.gmi.lkinfo.roguelike.model.levels.Room;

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
        player = buildStandardPlayer(600, 400);
        room = new Room(player);
        player.setWeapon(new Weapon(1, 500, 30, room));
        room.insertEnemy(buildEnemy(150, 300));
        room.insertEnemy(buildEnemy(300, 150));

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
        if (gameWindow.running){
        room.updateEntities(gameWindow.getWidth(), gameWindow.getHeight(), gameWindow.getTitleSize());
        }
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
                this.gameWindow.updateFPS(drawCount);
                System.out.println(drawCount + " - " + room.getEnemyCount() + " - " + room.getProjectileCount()+ " - " + player.getHealth());
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public Player buildStandardPlayer(int x, int y) {
        Player player = new Player();
        player.setX(x);
        player.setY(y);
        return player;
    }

    public Enemy buildEnemy(int x, int y) {
        Enemy enemy = new Enemy();
        enemy.setSpeed(3);
        enemy.setWidth(150);
        enemy.setHealth(3);
        enemy.setX(x);
        enemy.setY(y);
        enemy.setWeapon(new Weapon(1, 500, 30, room));
        return enemy;
    }
}
