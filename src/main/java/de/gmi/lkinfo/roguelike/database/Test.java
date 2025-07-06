package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {
        String username = "Marc";

        DatabaseClient db = new DatabaseClient();
        db.setHighscore(username, 50);
        db.updateData();
        System.out.println(db.getUsersAmount());

        for (int i = 0; i < db.getUsersAmount(); i++) {
            System.out.println(db.getFromNames(i) + " - " + db.getFromHighscores(i));
        }
    }
}
