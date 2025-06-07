package de.gmi.lkinfo.roguelike.List;

public interface Dataelement {
    public abstract void giveInformation();
    public abstract boolean isSmallerThan(Dataelement delement);
    public abstract boolean keyEquals(String comparison);
    public abstract String giveKey();

}
