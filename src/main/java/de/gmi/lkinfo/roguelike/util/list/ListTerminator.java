package de.gmi.lkinfo.roguelike.util.list;

public class ListTerminator extends ListElement {

    public ListTerminator() {
        super();
    }

    @Override
    public int getRemainingLength() {
        return 0;
    }

    @Override
    public DataElement getEnd(DataElement dnew) {
        return dnew;
    }

    @Override
    public ListElement remove(DataElement dnew) {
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
    public void getInformation() {
        
    }
}