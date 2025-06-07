package de.gmi.lkinfo.roguelike.List;

//Muss man noch Übersetzten
public class Knoten extends Listelement {
    private Listelement next;
    private Dataelement delement;

    public Knoten(Listelement next, Dataelement delement){
        super();
        this.next = next;
        this.delement = delement;
    }

    @Override
    public int giveRemainingLenght(){
        return next.giveRemainingLenght();
    }

    @Override
    public Dataelement giveEnd(Dataelement dnew){
        return next.giveEnd(dnew);
    }

    @Override
    public Listelement remove(Dataelement dnew){
        if (delement == dnew)
        {
            return next;
        } else {
            next = next.remove(dnew);
            return this;
        }
    }

    @Override
    public Listelement addEnd(Dataelement dnew){
        next = next.addEnd(dnew);
        return this;
    }

    @Override
    public Dataelement search(String comparison){
        if(delement.keyEquals(comparison))
        {
           return delement;
        } else {
            return next.search(comparison);
        }
    }

    @Override
    public Listelement addBefore(Dataelement dnew, Dataelement comparison){
        if(delement == comparison)
        {
            return new Knoten(this, dnew);
        } else {
            next = next.addBefore(dnew, comparison);
            return this;
        }
    }

    @Override
    public Listelement addSorted(Dataelement dnew){
        if (delement.isSmallerThan(dnew))
        {
            return new Knoten(this, dnew);
        } else {
            next.addSorted(dnew);
            return this;
        }
    }

    @Override
    public void giveInformation(){
        delement.giveInformation();
        next.giveInformation();

    }
}