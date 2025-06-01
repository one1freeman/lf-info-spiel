package de.gmi.lkinfo.roguelike.database;

import java.sql.*;
import java.util.ArrayList;

public class Database {
    
    private final String dbUrl;
    private final String dbUsername;
    private final String dbPassword;

    private String username;
    private String password;

    private int highscore;
    private ArrayList<String> allUsernames;
    private ArrayList<Integer> allHighscores;

    public Database() {
        this.dbUrl = "jdbc:mariadb://172.17.0.2:3306/game";
        this.dbUsername = "client";
        this.dbPassword = "nohax123";

        this.allUsernames = new ArrayList<>();
        this.allHighscores = new ArrayList<>();
    }

    public boolean getData(String username, String password){
        try (Connection conn = DriverManager.getConnection(this.dbUrl, this.dbUsername, this.dbPassword)) {

            // Check login - return false wenn falscher username oder passwort
            // Befehl wird vorbereitet und ausgeführt
            PreparedStatement selectStatement = conn.prepareStatement("select username from users where username = '" + username + "' and password = '" + password + "';");
            ResultSet rs = selectStatement.executeQuery();

            if (!rs.next()) {
                System.out.println("Nutzer existiert nicht oder Passwort ist falsch.");
                return false;
            }

            System.out.println("Login erfolgreich!");

            this.username = username;
            this.password = password;


            // get eigener highscore
            // Befehl wird vorbereitet und ausgeführt
            selectStatement = conn.prepareStatement("select highscore from users where username = '" + this.username + "';");
            rs = selectStatement.executeQuery();

            // erste Zeile wird ausgewählt, wert aus der spalte "highscore" wird ausgelesen und zurückgegeben
            rs.next();
            this.highscore = rs.getInt("highscore");


            // get alle highscores und usernames;
            // Befehl wird vorbereitet und ausgeführt
            selectStatement = conn.prepareStatement("select username, highscore from users order by highscore desc");
            rs = selectStatement.executeQuery();

            // aus allen verfügbaren zeilen werden die daten gespeichert
            for(int i = 0; i < 10 && rs.next(); i++) {
                this.allUsernames.add(rs.getString("username"));
                this.allHighscores.add(rs.getInt("highscore"));
            }

            return true;

        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    public String getFromNames(int i) {
        return this.allUsernames.get(i);
    }

    public int getFromHighscores(int i) {
        return this.allHighscores.get(i);
    }

    public int getHighscoresLength() {
        return this.allHighscores.size();
    }

    public int getHighscore() {
        return this.highscore;
    }

    public void setHighscore(int highscore) {
        this.highscore = highscore;
        // set highscore on database
    }
}
