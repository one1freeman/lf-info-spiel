package de.gmi.lkinfo.roguelike.util.list;

public interface DataElement
{ 
    public abstract void print();
    public abstract boolean isSmallerThan(DataElement delement);
    public abstract boolean keyEquals(String comparison);
    public abstract String getKey();
}
