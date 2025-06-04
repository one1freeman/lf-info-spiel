package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {
        String username = "TestUser";
        String password = "test";

        Database db = new Database();
        db.createUser(username, password);
        db.login(username, password);
        db.updateData();
        db.getHighscore();
        for (int i = 0; i < db.getUsersAmount(); i++) {
            System.out.println(db.getFromNames(i) + " - " + db.getFromHighscores(i));
        }
    }
}
