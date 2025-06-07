package de.gmi.lkinfo.roguelike.List;

public class List
{
    private Listelement start;

    public  List() {
        start = new Abschluss();
    }
    public int givelenght () {
        return start.giveRemainingLenght();
    }

    public Dataelement removeEnd () {
        Dataelement tmp = start.giveEnd(null);
        start = start.remove(tmp);
        return tmp;
    }

    public void addStart (Dataelement dnew){
        start = new Knoten(this.start, dnew);
    }

    public void addEnd (Dataelement dnew)
    {
        start = start.addEnd(dnew);
    }

    public Dataelement search (String comparison){
        return start.search(comparison);
    }

    public void addBefore (Dataelement dnew, Dataelement comparison){
        start = start.addBefore(dnew, comparison);
    }

    public void addSorted (Dataelement dnew){
        start = start.addSorted(dnew);
    }


    public void giveInformation () {
        start.giveInformation();
    }
}
//wir brauchen Wahrscheinlich noch andere Methoden für andere Zwecke