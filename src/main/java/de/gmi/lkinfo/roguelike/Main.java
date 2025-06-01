package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.database.Test;
import de.gmi.lkinfo.roguelike.Game;

import java.sql.SQLException;

public class Main
{
    public static void main(String[] args)
    {
        Game.getInstance();
        System.out.println("Game Started!");
    }
}
