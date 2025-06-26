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
        return next.getRemainingLength() + 1;
    }

    @Override
    public DataElement getEnd(DataElement dnew) {
        return next.getEnd(delement);
    }

    @Override
    public ListElement remove(int i) {
        if (i == 0) {
            return next;
        }
        next = next.remove(i - 1);
        return this;
    }

    @Override
    public ListElement removeDElement(DataElement oldelement) {
        if (delement.equals(oldelement)) {
            return next;
        }
        next = next.removeDElement(oldelement);
        return this;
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
    public DataElement get(int i) {
        if (i == 0) {
            return delement;
        }
        return next.get(i - 1);
    }  

    @Override
    public void print() {
        delement.print();
        next.print();
    }
}