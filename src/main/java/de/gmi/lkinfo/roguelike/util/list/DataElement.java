package de.gmi.lkinfo.roguelike.util.list;

public interface DataElement
{ 
    public abstract void getInformation();
    public abstract boolean isSmallerThan(DataElement delement);
    public abstract boolean keyEquals(String comparison);
    public abstract String getKey();
}
