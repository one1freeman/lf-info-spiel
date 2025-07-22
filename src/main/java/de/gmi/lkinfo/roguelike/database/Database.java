package de.gmi.lkinfo.roguelike.database;

/**
 * abstrakte Klasse für beide Datenbankimplementationen (Server/Lokal)
 * @author Gerry
 */
public abstract class Database {
    public abstract int updateData();
    public abstract int setHighscore(String username, int newHighscore);
    public abstract int getFromHighscores(int i);
    public abstract String getFromNames(int i);
    public abstract int getUsersAmount();
    public abstract int getHighscore(String username);
}
