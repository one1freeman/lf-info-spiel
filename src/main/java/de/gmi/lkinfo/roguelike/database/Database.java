package de.gmi.lkinfo.roguelike.database;

import java.sql.*;
import java.util.ArrayList;

import org.mariadb.jdbc.export.ExceptionFactory.SqlExceptionFactory;

public class Database {
    
    private final String dbUrl;
    private final String dbUsername;
    private final String dbPassword;

    private String username;
    private String password;
    private boolean loggedIn;
    private int highscore;

    private ArrayList<String> allUsernames;
    private ArrayList<Integer> allHighscores;

    public Database() {
        this.dbUrl = "jdbc:mariadb://172.17.0.2:3306/game";
        this.dbUsername = "client";
        this.dbPassword = "nohax123";

        this.loggedIn = false;

        this.allUsernames = new ArrayList<>();
        this.allHighscores = new ArrayList<>();
    }

    public int login(String username, String password) {
        try (Connection conn = DriverManager.getConnection(this.dbUrl, this.dbUsername, this.dbPassword)) {

            if(!userExists(conn, username)) {
                System.out.println("User existiert nicht");
                conn.close();
                return 2;
            }
            if(!passwordCorrect(conn, username, password)) {
                System.out.println("Passwort ist falsch");
                conn.close();
                return 3;
            }

            this.username = username;
            this.password = password;

            System.out.println("Login erfolgreich!");
            this.loggedIn = true;
            conn.close();
            return 0;
        } catch (Exception e) {
            System.out.println(e);
            return 1;
        }
    }

    public void logout() {
        this.loggedIn = false;
    }

    public int updateData(){
        try (Connection conn = DriverManager.getConnection(this.dbUrl, this.dbUsername, this.dbPassword)) {
            
            PreparedStatement statement;
            ResultSet rs;
            
            if (this.loggedIn) {
                // get eigener highscore
                // Befehl wird vorbereitet und ausgeführt
                statement = conn.prepareStatement("select highscore from users where username = '" + this.username + "';");
                rs = statement.executeQuery();
    
                // erste Zeile wird ausgewählt, wert aus der spalte "highscore" wird ausgelesen und zurückgegeben
                rs.next();
                this.highscore = rs.getInt("highscore");
            }

            // get alle highscores und usernames;
            // Befehl wird vorbereitet und ausgeführt
            statement = conn.prepareStatement("select username, highscore from users order by highscore desc");
            rs = statement.executeQuery();

            // aus allen verfügbaren zeilen werden die daten gespeichert
            this.allUsernames.clear();
            this.allHighscores.clear();
            for(int i = 0; i < 10 && rs.next(); i++) {
                this.allUsernames.add(rs.getString("username"));
                this.allHighscores.add(rs.getInt("highscore"));
            }

            conn.close();
            return 0;

        } catch (Exception e) {
            System.out.println(e);
            return 1;
        }
    }

    public int createUser(String username, String password) {
        try (Connection conn = DriverManager.getConnection(this.dbUrl, this.dbUsername, this.dbPassword)) {

            if(userExists(conn, username)) {
                System.out.println("User existiert bereits");
                conn.close();
                return 2;
            }
            
            PreparedStatement statement = conn.prepareStatement("insert into users values ('" + username + "', '" + password + "', 0);");
            statement.executeQuery();

            System.out.println("User erstellt");
            conn.close();
            return 0;
            
        } catch (Exception e) {
            System.out.println(e);
            return 1;
        }
    }
    
    public int setHighscore(int highscore){
        if (!loggedIn) {
            return 6;
        }

        try (Connection conn = DriverManager.getConnection(this.dbUrl, this.dbUsername, this.dbPassword)) {

            PreparedStatement statement = conn.prepareStatement("update users set highscore = " + highscore + " where username = '" + this.username + "';");
            statement.executeQuery();

            this.highscore = highscore;
            System.out.println("Highscore gesetzt: " + this.highscore);

            conn.close();
            return 0;
        } catch (Exception e) {
            System.out.println(e);
            return 1;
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

    public boolean getLoggedIn() {
        return this.loggedIn;
    }

    private boolean userExists(Connection conn, String username) throws SQLException{
        PreparedStatement statement = conn.prepareStatement("select username from users where username = '" + username + "'");
        ResultSet rs = statement.executeQuery();
    
        if (rs.next()) {
            return true;
        }
        return false;
    }
    
    private boolean passwordCorrect(Connection conn, String username, String password) throws SQLException{
        PreparedStatement statement = conn.prepareStatement("select password from users where username = '" + username + "'");
        ResultSet rs = statement.executeQuery();
    
        rs.next();
        if(rs.getString("password").equals(password)) {
            return true;
        }
        return false;
    }
}