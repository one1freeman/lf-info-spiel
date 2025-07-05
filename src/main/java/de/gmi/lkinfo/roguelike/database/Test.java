package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {
        String username = "TestUser";

        DatabaseClient db = new DatabaseClient();
        System.out.println(db.setHighscore(username, 10));
        db.updateData();
        System.out.println(db.getUsersAmount());
    }
}
