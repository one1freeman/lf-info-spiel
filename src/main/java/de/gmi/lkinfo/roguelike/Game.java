package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Player;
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
    Enemy enemy;
    
    private Game()
    {
        room = new Room();
        room.insertEnemy(buildStandartEnemy());
        player = buildStandartPlayer();
        gameWindow = new GameWindow(player, room, enemy);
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
        room.updateEnemies(player);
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
                System.out.println("FPS: " + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    public Player buildStandartPlayer() {
        Player player = new Player();
        player.setX(800);
        player.setSpeed(8);
        player.setWidth(200);
        return player;
    }

    public Enemy buildStandartEnemy() {
        Enemy enemy = new Enemy();
        enemy.setX(200);
        enemy.setSpeed(3);
        enemy.setWidth(200);
        return enemy;
    }
}
