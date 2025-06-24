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
     * @return das entfernte DataElement
     */
    public DataElement remove (String dnew) {
        DataElement tmp = start.search(dnew);
        start = start.remove(tmp);
        return tmp;
    }

    /**
     * Fuegt am Anfang der List ein DataElement ein
     * @param dnew das hinzuzufuegende DataElement
     */
    public void addStart (DataElement dnew){
        start = new Node(this.start, dnew);
    }

    /**
     * Fuegt am Ende der List ein DataElement ein
     * @param dnew das hinzuzufuegende DataElement
     */
    public void addEnd (DataElement dnew)
    {
        start = start.addEnd(dnew);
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
        return start.get(i, 0);
    }

    public void print() {
        start.print();
    }


}
//wir brauchen Wahrscheinlich noch andere Methoden für andere Zwecke