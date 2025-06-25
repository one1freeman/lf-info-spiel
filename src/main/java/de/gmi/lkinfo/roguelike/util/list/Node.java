package de.gmi.lkinfo.roguelike.util.list;

class Node extends ListElement {
    private ListElement next;
    private DataElement delement;

    public Node(ListElement next, DataElement delement) {
        super();
        this.next = next;
        this.delement = delement;
    }

    @Override
    public int getRemainingLength() {
        return next.getRemainingLength() +1;
    }

    @Override
    public DataElement getEnd(DataElement dnew) {
        return next.getEnd(delement);
    }

    @Override
    public ListElement remove(DataElement dnew) {
        if (delement == dnew)
        {
            return next;
        } else {
            next = next.remove(dnew);
            return this;
        }
    }

    @Override
    public ListElement addEnd(DataElement dnew) {
        next = next.addEnd(dnew);
        return this;
    }

    @Override
    public DataElement search(String comparison) {
        if(delement.keyEquals(comparison))
        {
           return delement;
        } else {
            return next.search(comparison);
        }
    }

    @Override
    public ListElement addBefore(DataElement dnew, DataElement comparison) {
        if(delement == comparison)
        {
            return new Node(this, dnew);
        } else {
            next = next.addBefore(dnew, comparison);
            return this;
        }
    }

    @Override
    public ListElement addSorted(DataElement dnew) {
        if (delement.isSmallerThan(dnew))
        {
            return new Node(this, dnew);
        } else {
            next.addSorted(dnew);
            return this;
        }
    }

    @Override
    public DataElement get(int i, int currentI) {
        if (currentI == i) {
            return delement;
        }
        return next.get(i, currentI + 1);
    }  

    @Override
    public void print() {
        delement.print();
        next.print();
    }
}