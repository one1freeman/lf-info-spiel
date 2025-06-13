package de.gmi.lkinfo.roguelike.util.list;

public class List
{
    private ListElement start;

    public List() {
        start = new ListTerminator();
    }
    public int getLength () {
        return start.getRemainingLength();
    }

    public DataElement removeEnd () {
        DataElement tmp = start.getEnd(null);
        start = start.remove(tmp);
        return tmp;
    }

    public void addStart (DataElement dnew){
        start = new Node(this.start, dnew);
    }

    public void addEnd (DataElement dnew)
    {
        start = start.addEnd(dnew);
    }

    public DataElement search (String comparison){
        return start.search(comparison);
    }

    public void addBefore (DataElement dnew, DataElement comparison){
        start = start.addBefore(dnew, comparison);
    }

    public void addSorted (DataElement dnew){
        start = start.addSorted(dnew);
    }

    public void getInformation () {
        start.getInformation();
    }
}
//wir brauchen Wahrscheinlich noch andere Methoden für andere Zwecke