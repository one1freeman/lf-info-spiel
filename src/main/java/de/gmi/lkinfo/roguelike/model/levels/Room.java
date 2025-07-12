package de.gmi.lkinfo.roguelike.model.levels;

import de.gmi.lkinfo.roguelike.model.entities.AlpacaTear;
import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Hitbox;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.entities.Projectile;
import de.gmi.lkinfo.roguelike.model.entities.Weapon;
import de.gmi.lkinfo.roguelike.model.entities.SpeedPotion;
import de.gmi.lkinfo.roguelike.model.entities.Item;
import de.gmi.lkinfo.roguelike.util.list.List;
import de.gmi.lkinfo.roguelike.view.SoundManager;

import java.awt.*;
import java.util.ArrayList;

import de.gmi.lkinfo.roguelike.model.entities.Entity;
import de.gmi.lkinfo.roguelike.util.GameBoundaries;
import de.gmi.lkinfo.roguelike.util.Mathematics;

public class Room {
    private List enemies;
    private List projectiles;
    private List characters;
    private List items;
    private List allItems;
    private List meleeAttacks;

    private Player player;
    private long lastScratch = 0;

    public Room() {
        enemies = new List();
        projectiles = new List();
        characters = new List();
        items = new List();
        allItems = new List ();
        meleeAttacks = new List();
        this.player = buildStandardPlayer(600, 400);
    }

    /** 
     * Fügt Projektile ein
     * @param projectile
     */
    public void insertProjectile(Projectile projectile) {
        projectiles.addEnd(projectile);
    }

    /** 
     * Fügt Gegner ein
     * @param enemy
     */
    public void insertEnemy(Enemy enemy) {
        enemies.addEnd(enemy);
        characters.addEnd(enemy);
    }

    // Fügt Items ein
    public void insertItem(Item item)
    {
        items.addEnd(item);
        allItems.addEnd(item);
    }

    public void insertMeleeAttack(Entity meleeAttack) {
        meleeAttacks.addEnd(meleeAttack);
    }

    /** 
     * Projektil-Getter
     * @return List
     */
    public List getProjectiles() {
        return projectiles;
    }

    /** 
     * Listen-Getter
     * @return List
     */
    public List getEnemies() {
        return enemies;
    }

    /** 
     * Spuckt die Charakter-Liste aus
     * @return List
     */
    public List getCharacters(){
        return characters;
    }

    // Item-Getter
    public List getItems()
    {
        return items;
    }

    /** 
     * Wie viele Charaktere?
     * @return int
     */
    public int getCharacterCount(){
        return characters.getLength();
    }
    /** 
     * Wie viele Gegner sind hier?
     * @return int
     */
    public int getEnemyCount() {
        return enemies.getLength();
    }

    /** Wie viele Projektile sind hier?
     * @return int
     */
    public int getProjectileCount() {
        return projectiles.getLength();
    }

    // Anzahl Items
    public int getItemCount()
    {
        return items.getLength();
    }

    public void clearProjectiles(){
        projectiles.clear();
    }

    public void clearItems()
    {
        items.clear();
        allItems.clear();
    }

    /** 
     * Spieler-Getter
     * @return Player
     */
    public Player getPlayer(){
        return player;
    }

    /** 
     * Entities updaten
     */
    public void updateEntities() {
        updateProjectiles();
        updateEnemies();
        updateItems();
        updateMeleeAttacks();
        player.update();
    }

    /** 
     * Entities rendern
     * @param g
     */
    public void paintEntities(Graphics g) {
        for (int i = 0; i < projectiles.getLength(); i++) {
            Projectile projectile = (Projectile) projectiles.get(i);
            if (projectile.getFriendly()) {
                projectile.setAngle(projectile.getAngle());
            }
            projectile.paint(g);
        }
        for (int i = 0; i < meleeAttacks.getLength(); i++) {
            Entity meleeAttack = (Entity) meleeAttacks.get(i);
            meleeAttack.paint(g);
        }
        for (int i = 0; i < enemies.getLength(); i++) {
            Enemy enemy = (Enemy) enemies.get(i);
            enemy.paint(g);
            enemy.paintEnemyHealth(g);
        }
        for (int i = 0; i < items.getLength(); i++)
        {
            Item item = (Item) items.get(i);
            item.paint(g);
        }
        player.paint(g);
    }

    /** 
     * Projektile updaten
     */
    private void updateProjectiles() {
        ArrayList<Integer> removables = new ArrayList<Integer>();

        for (int i = 0; i < projectiles.getLength(); i++) {
            // das aktuelle Projektil updaten
            Projectile projectile = (Projectile) projectiles.get(i);

            Hitbox hitbox = projectile.getHitbox();

            for (int j = 0; j < enemies.getLength(); j++) { // Kollision mit jedem Gegner überprüfen
                Enemy enemy = (Enemy) enemies.get(j);
                Hitbox curHitbox = enemy.getHitbox();

                if (hitbox.collision(curHitbox) && projectile.getFriendly()) { // Bei Kollision: Schaden verteilen an Projektil und Gegner
                    projectile.receiveDamage(1);
                    enemy.receiveDamage(projectile.getDamage());
                }
            }

            if (hitbox.collision(player.getHitbox()) && !projectile.getFriendly()) { // Kollision mit Spieler überprüfen
                    projectile.receiveDamage(1);
                    player.receiveDamage(projectile.getDamage());
            }

            if (!projectile.update()) { // entfernt Projectiles
                removables.add(i);
            }
        }

        for (int i = 0; i < removables.size(); i++) {
            int index = removables.get(i);
            projectiles.remove(index);
        }
    }

    private void updateMeleeAttacks() {
        ArrayList<Integer> removables = new ArrayList<Integer>();
        for (int i = 0; i < meleeAttacks.getLength(); i++) {
            Entity meleeAttack = (Entity) meleeAttacks.get(i);
            if (!meleeAttack.update()) {
                removables.add(i);
            }
        }
        for (int i = 0; i < removables.size(); i++) {
            int index = removables.get(i);
            meleeAttacks.remove(index);
        }
    }

    public void updateItems()
    {
        ArrayList<Integer> removables = new ArrayList<Integer>();
        ArrayList<Integer> removables2 = new ArrayList<Integer>();

        for (int i = 0; i < items.getLength(); i++)             // Kollision mit Spieler: Item wird genutzt
        {
            Item item = (Item) items.get(i);
            Hitbox hitbox = item.getHitbox();

            if (hitbox.collision(player.getHitbox()))
            {
                System.out.println("Kollision Item");
                item.use(player);
            }

            if (!item.update())
            {
                removables.add(i);
            }
        }

        for (int i = 0; i < allItems.getLength(); i++)
        {
            Item item = (Item) allItems.get(i);

            if (!item.updateTimer(player))
            {
                removables2.add(i);
            }
        }

        for (int i = 0; i < removables.size(); i++)           //Items werden entfernt
        {
            int index = removables.get(i);
            items.remove(index);
        }

        for (int i = 0; i < removables2.size(); i++) // Items werden entfernt
        {
            int index = removables2.get(i);
            allItems.remove(index);
        }
    }

    /** 
     * Gegner updaten
     */
    private void updateEnemies() {
        ArrayList<Entity> removables = new ArrayList<Entity>();

        for (int i = 0; i < getEnemyCount(); i++) {
            Enemy enemy = (Enemy) enemies.get(i);

            if (!enemy.update(player)) { // entfernt Tote Gegner, und droppt mit gewisser chance Tränen
                removables.add(enemy);
                if(Mathematics.chance(0.5)){
                    insertItem(new AlpacaTear(enemy.getX(), enemy.getY()));
                }
                /*else if (Mathematics.chance(0.2))
                {
                    insertItem(new SpeedPotion(enemy.getX(), enemy.getY()));
                }*/
            }

            if (Mathematics.getVectorLength(enemy.getX(), enemy.getY(), player.getX(), player.getY()) < enemy.getWidth()) {
                if (System.currentTimeMillis() - enemy.getLastMelee() > enemy.getMeleeCooldown()){
                    lastScratch = System.currentTimeMillis();
                    enemy.setLastMelee(System.currentTimeMillis());
                    enemy.setMelee(true);
                    player.receiveDamage(enemy.getMeleeDamage());
                    SoundManager.getInstance().playSoundeffect(0);
                } 
            }
            if (System.currentTimeMillis() - lastScratch > 1000){
                enemy.setMelee(false);
            }
        }

        for (int i = 0; i < removables.size(); i++) {
            Entity index = removables.get(i);
            enemies.removeDElement(index);
            characters.removeDElement(index);
        }
    }

    /** 
     * Standard-Spieler erstellen
     * @param x
     * @param y
     * @return Player
     */
    public Player buildStandardPlayer(int x, int y) {
        Player player = new Player();
        player.setX(x);
        player.setY(y);
        player.setRoom(this);
        player.setMeleeCooldown(5000);
        player.setMeleeDamage(3);
        characters.addEnd(player);
        return player;
    }


    /** 
     * Standard-Gegner erstellen
     * @param x
     * @param y
     */
    public void buildEnemy(int x, int y) {
        Enemy enemy = new Enemy();
        if(enemy.willWeCollide(x, y, 3)){
            buildEnemy(Mathematics.randomThreshold(0, GameBoundaries.softXMax), Mathematics.randomThreshold(0, GameBoundaries.softYMax));
            return;
        }
        enemy.setX(x);
        enemy.setY(y);

        if (Mathematics.chance(0.5)) {
            enemy.setSpeed(Mathematics.randomThreshold(1, 8));
        } else{
            enemy.setSpeed(3);
        }

        enemy.setWidth(120);

        if (Mathematics.chance(0.5)) {
            enemy.setHealth(Mathematics.randomThreshold(1, 13)); 
        } else{
            enemy.setHealth(3); 
        }
        enemy.setMeleeCooldown(2500);
        enemy.setMeleeDamage(10);

        Weapon weapon;
        if (Mathematics.chance(0.5)) {
            weapon = new de.gmi.lkinfo.roguelike.model.entities.Shotgun(Mathematics.randomThreshold(5, 10), 
            Mathematics.randomThreshold(1, 3), 
            Mathematics.randomThreshold(5, 10), this, false);
            enemy.setGunType("Shotgun");
        } else {
            weapon = new de.gmi.lkinfo.roguelike.model.entities.Pistol(Mathematics.randomThreshold(5, 25), 
            Mathematics.randomThreshold(1, 3), 
            Mathematics.randomThreshold(5, 15), this, false);
            enemy.setGunType("Pistol");
        }

        enemy.setWeapon(weapon);

        enemy.setRoom(this);
        insertEnemy(enemy);
    }
}
