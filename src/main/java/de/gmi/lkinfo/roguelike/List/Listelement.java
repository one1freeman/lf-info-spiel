package de.gmi.lkinfo.roguelike.List;

public abstract class Listelement {
    public abstract int giveRemainingLenght();

    public abstract Dataelement giveEnd(Dataelement dnew);

    public abstract Listelement remove(Dataelement dnew);

    public abstract Listelement addEnd(Dataelement dnew);

    public abstract Dataelement search(String comparison);

    public abstract Listelement addBefore(Dataelement dnew, Dataelement comparison);

    public abstract Listelement addSorted(Dataelement dnew);

    public abstract void giveInformation();

}