package de.gmi.lkinfo.roguelike.database;

import java.sql.*;

public class Database {
    
    private String dbUrl;
    private String dbUsername;
    private String dbPassword;

    public Database() {
        this.dbUrl = "jdbc:mariadb://192.168.178.62:3306/game";
        this.dbUsername = "client";
        this.dbPassword = "nohax123";
    }

    public int getHighscore(String username, String password) throws SQLException{
        try (Connection conn = DriverManager.getConnection(this.dbUrl, this.dbUsername, this.dbPassword)) {

            // Befehl wird vorbereitet und asugeführt
            PreparedStatement selectStatement = conn.prepareStatement("select highscore from users where username = '" + username + "' and Password = '" + password +"';");
            ResultSet rs = selectStatement.executeQuery();

            // erste Zeile wird ausgewählt, wert aus der spalte "highscore" wird ausgelesen und zurückgegeben
            rs.next();
            int highscore = rs.getInt("Highscore");
            return highscore;
        }
    }
}
