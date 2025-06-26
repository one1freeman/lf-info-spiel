package de.gmi.lkinfo.roguelike.util.list;

import javax.xml.crypto.Data;

/**
 * Abschluss einer Liste
 * @author Daniel, Roman
 */
class ListTerminator extends ListElement {

    /**
     * Erzeugt ein neues Objekt der Klasse ListTerminator
     */
    public ListTerminator() {
        super();
    }

    /**
     * Gibt die verbleibende Restänge (konst. 0) zurück
     * @return
     */
    @Override
    public int getRemainingLength() {
        return 0;
    }

    /**
     * Gibt das Listenende (das gegebene DataElement) zurück
     * @param dnew das vorherige DataElement
     * @return das letzte DataElement
     */
    @Override
    public DataElement getEnd(DataElement dnew) {
        return dnew;
    }

    @Override
    public ListElement remove(int i) {
        System.err.println("remove: Index out of bounds!");
        return this;
    }

    @Override
    public ListElement removeDElement(DataElement oldelement) {
        System.err.println("remove: Index out of bounds!");
        return this;
    }

    @Override
    public ListElement addEnd(DataElement dnew) {
        return new Node(this, dnew);
    }

    @Override
    public DataElement search(String comparison) {
        return null;
    }

    @Override
    public ListElement addBefore(DataElement dnew, DataElement comparison) {
        return this.addEnd(dnew);
    }

    @Override
    public ListElement addSorted(DataElement dnew) {
        return this.addEnd(dnew);
    }

    @Override
    public DataElement get(int i) {
        System.err.println("get: Index out of bounds!");
        return null;
    }

    @Override
    public void print() {
        
    }
}