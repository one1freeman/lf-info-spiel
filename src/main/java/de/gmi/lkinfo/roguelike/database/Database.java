package de.gmi.lkinfo.roguelike.database;

import java.sql.*;

public class Database {
    
    private String dbUrl;
    private String dbUsername;
    private String dbPassword;

    public Database() {
        this.dbUrl = "jdbc:mysql://localhost/game";
        this.dbUsername = "game";
        this.dbPassword = "pass";
    }

    public int getHighscore(String username, String password) throws SQLException{
        try (Connection conn = DriverManager.getConnection(this.dbUrl, this.dbUsername, this.dbPassword)) {

            PreparedStatement selectStatement = conn.prepareStatement("select Highscore from game where Username = '" + username + "' and Password = '" + password +"';");
            ResultSet rs = selectStatement.executeQuery();

            rs.next();
            int highscore = rs.getInt("Highscore");
            return highscore;
        }
    }
}
