package de.gmi.lkinfo.roguelike.model.entities;


public class AlpacaTear extends Projectile{

    public AlpacaTear(double x, double y){
        super(x, y, new double[2], -20, 0, false);
        setWidth(graphics.setImage("AlpacaTear.png")*2);
    }
}