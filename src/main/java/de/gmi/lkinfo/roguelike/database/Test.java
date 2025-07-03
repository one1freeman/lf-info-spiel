package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {
        String username = "TestUser";

        DatabaseClient db = new DatabaseClient();
        db.updateData();
        System.out.println(db.getUsersAmount());
    }
}
