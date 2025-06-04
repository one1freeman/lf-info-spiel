/**
 * @author Gerry
 */

package de.gmi.lkinfo.roguelike.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Database {
    
    private final String dbUrl;
    private final String dbUsername;
    private final String dbPassword;

    private String username;
    private boolean loggedIn;
    private int highscore;

    private ArrayList<String> allUsernames;
    private ArrayList<Integer> allHighscores;

    public Database() {
        this.dbUrl = "jdbc:mariadb://megarouter3000.myfritz.link:3306/game";
        this.dbUsername = "client";
        this.dbPassword = "nohax123";

        this.loggedIn = false;

        this.allUsernames = new ArrayList<>();
        this.allHighscores = new ArrayList<>();
    }

    
    /** 
     * Überprüft ob die angegeben Anmeldedaten korrekt sind und setzt den "Angemeldet"-Status sowie den spezifischen Benutzernamen für die spätere Dateneinholung.
     * @param username
     * @param password
     * @return int (Fehlercode)
     */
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

            System.out.println("Login erfolgreich!");
            this.loggedIn = true;
            conn.close();
            return 0;
        } catch (Exception e) {
            System.out.println(e);
            return 1;
        }
    }

    /** 
     * Setzt "Angemeldet"-Status auf falsch, um ds einholen persönlicher Daten zu verhindern.
     */
    public void logout() {
        this.loggedIn = false;
    }

    
    /** 
     * Verbindet sich mit dem Datennbankserver und holt die (bei erfolgter Anmeldung auch persönliche) Daten ein / aktualisiert sie.
     * @return int (Fehlercode)
     */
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
            while (rs.next()) {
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

    
    /** 
     * Registriert einen neuen Benutzer, insofern kein Benutzer mit diesem Benutzernamen existiert.
     * @param username
     * @param password
     * @return Fehlercode
     */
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
    
    
    /** 
     * Schreibt einen neuen Highscore in die Datenbank, überprüft NICHT ob der neue Wert größer ist.
     * @param highscore
     * @return Fehlercode
     */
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

    
    /** 
     * @param i
     * @return jeweiligen Benutzernamen aus der absteigenden Liste der höchsten Highscores
     */
    public String getFromNames(int i) {
        return this.allUsernames.get(i);
    }
    
    
    /** 
     * @param i
     * @return jeweiligen Highscore aus der absteigenden Liste der höchsten Highscores
     */
    public int getFromHighscores(int i) {
        return this.allHighscores.get(i);
    }

    
    /** 
     * @return Anzahl der Einträge in die Datenbank, d.h. Anzahl der User.
     */
    public int getUsersAmount() {
        return this.allHighscores.size();
    }

    
    /** 
     * @return eigener Highscore
     */
    public int getHighscore() {
        return this.highscore;
    }

    
    /** 
     * @return "Angemeldet"-Status
     */
    public boolean getLoggedIn() {
        return this.loggedIn;
    }

    private boolean userExists(Connection conn, String username) throws SQLException{
        PreparedStatement statement = conn.prepareStatement("select username from users where username = '" + username + "'");
        ResultSet rs = statement.executeQuery();
    
        // Wenn es einen Eintrag mit dem Benutzernamen gibt, wird true zurückgegeben
        if (rs.next()) {
            return true;
        }
        return false;
    }
    
    private boolean passwordCorrect(Connection conn, String username, String password) throws SQLException{
        PreparedStatement statement = conn.prepareStatement("select password from users where username = '" + username + "'");
        ResultSet rs = statement.executeQuery();
        
        // Wenn das Passwort im diesem Eintrag mit dem angegeben Passwort übereinstimmt wird true zurückgegeben.
        rs.next();
        if(rs.getString("password").equals(password)) {
            return true;
        }
        return false;
    }
}