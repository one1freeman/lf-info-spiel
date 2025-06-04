package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {
        String username = "MarcoNeu";
        String password = "etst";

        Database db = new Database();
        db.login(username, password);
        db.updateData();
        db.getHighscore();
        for (int i = 0; i < db.getUsersAmount(); i++) {
            System.out.println(db.getFromNames(i) + " - " + db.getFromHighscores(i));
        }
    }
}
