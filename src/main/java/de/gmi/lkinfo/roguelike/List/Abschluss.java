package de.gmi.lkinfo.roguelike.List;

//Muss man noch richtig Übersetzen
public class Abschluss extends Listelement{

    public Abschluss(){
        super();
    }

    @Override
    public int giveRemainingLenght() {
        return 0;
    }

    @Override
    public Dataelement giveEnd(Dataelement dnew) {
        return dnew;
    }

    @Override
    public Listelement remove
            (Dataelement dnew) {
        return  this;
    }

    @Override
    public Listelement addEnd(Dataelement dnew) {
        return new Knoten(this, dnew);
    }

    @Override
    public Dataelement search(String comparison) {
        return null;
    }

    @Override
    public Listelement addBefore(Dataelement dnew, Dataelement comparison){
        return this.addEnd(dnew);
    }

    @Override
    public Listelement addSorted(Dataelement dnew){
        return this.addEnd(dnew);
    }

    @Override
    public void giveInformation(){
           }
}