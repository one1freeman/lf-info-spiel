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
    int waves = 0;

    private Game()
    {
        gameWindow = new GameWindow();
        setGame();
        lastFrameTime = System.currentTimeMillis();
        startGameThread();
    }

    public static Game getInstance()
    {
        if (game == null){
            game = new Game();
        }
        return game;
    }
    
    public void update()
    {
        this.gameWindow.update();
        if (gameWindow.getRunning() && !gameWindow.getGameOver()){
        room.updateEntities();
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
    
    public void setGame()
    {
        room = new Room();
        player = room.getPlayer();
        player.setWeapon(new Weapon(1, 500, 25, room));
        gameWindow.setNew(player, room);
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
}
