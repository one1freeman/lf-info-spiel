package de.gmi.lkinfo.roguelike.util.list;

/**
 * Liste
 * @author Daniel, Roman
 */
public class List
{
    private ListElement start;

    /**
     * Erzeugt ein neues Objekt der Klasse Liste
     */
    public List() {
        start = new ListTerminator();
    }

    /**
     * Gibt die Laenge der List zurück
     * @return die List-Laenge
     */
    public int getLength () {
        return start.getRemainingLength();
    }

    /**
     * Entfernt ein DataElement aus der List
     * @param Index
     */
    public void remove(int i) {
        start = start.remove(i);
    }


    public void removeDElement(DataElement oldelement){
        start = start.removeDElement(oldelement);
    }

    /**
     * Entfernt alle DataElements aus der List
     */
    public void clear()
    {
        start = new ListTerminator();
    }
    
    /**
     * Fuegt am Anfang der List ein DataElement ein
     * @param dnew das hinzuzufuegende DataElement
     */
    public void addStart (DataElement dnew){
        if(dnew != null) start = new Node(this.start, dnew);
    }

    /**
     * Fuegt am Ende der List ein DataElement ein
     * @param dnew das hinzuzufuegende DataElement
     */
    public void addEnd (DataElement dnew)
    {
        if(dnew != null) start = start.addEnd(dnew);
    }
    
    /**
     * Sucht nach einem DataElement, das einen bestimmten String enthält
     * @param comparison der zu suchende String
     * @return
     */
    public DataElement search (String comparison){
        return start.search(comparison);
    }

    /**
     * Fuegt ein DataElement vor einem bestimmten anderen DataElement ein
     * @param dnew das einzufuegende DataElement
     * @param comparison das DataElement, vor dem eingefuegt werden soll
     */
    public void addBefore (DataElement dnew, DataElement comparison){
        start = start.addBefore(dnew, comparison);
    }

    /**
     * Fuegt ein DataElement lexikographisch sortiert ein
     * @param dnew das einzufuegende DataElement
     */
    public void addSorted (DataElement dnew){
        start = start.addSorted(dnew);
    }

    public DataElement get(int i) {
        return start.get(i);
    }

    public void print() {
        start.print();
    }


}
//wir brauchen Wahrscheinlich noch andere Methoden für andere Zwecke