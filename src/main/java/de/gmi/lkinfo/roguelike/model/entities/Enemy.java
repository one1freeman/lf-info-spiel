package de.gmi.lkinfo.roguelike.model.entities;

public class Enemy extends Character
{
    public Enemy(int x, int y, int damage, int health, Weapon weapon)
    {
        super(x, y, damage, health, weapon);
        this.weapon = weapon;
    }
}
