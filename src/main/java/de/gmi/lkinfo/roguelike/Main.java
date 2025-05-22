/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.database.Test;

import java.sql.SQLException;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Hello World!");

        Test test = new Test();
        try
        {
            test.testHighscore();
        }
        catch (SQLException e)
        {
            System.out.println(e + "\nFehler");
        }
        
        Game.getInstance();
    }
}
