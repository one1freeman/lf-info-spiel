package de.gmi.lkinfo.roguelike.util.list;

/**
 * Element einer Liste
 * @author Daniel, Roman
 */
abstract class ListElement {

    public abstract int getRemainingLength();

    public abstract DataElement getEnd(DataElement dnew);

    public abstract ListElement remove(int i);

    public abstract ListElement removeDElement(DataElement oldelement);

    public abstract ListElement addEnd(DataElement dnew);

    public abstract DataElement search(String comparison);

    public abstract ListElement addBefore(DataElement dnew, DataElement comparison);

    public abstract ListElement addSorted(DataElement dnew);

    public abstract DataElement get(int i);

    public abstract void print();

}