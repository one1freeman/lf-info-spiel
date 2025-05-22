package de.gmi.lkinfo.roguelike.database;

import java.sql.SQLException;

public class Test {
    Database database;
    public Test() {
        this.database = new Database();
    }

    public void testHighscore() throws SQLException {
        System.out.println(database.getHighscore("Gerry", 
                                                 "passwort123"));
    }
}
