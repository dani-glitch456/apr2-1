package Medien;

public class CD {

    //interpret

    String interpret;
    //anzahl an titeln

    int anzahl;

    //get anzahl
    public int getAnzahl(){
        int a =this.anzahl;
        return(a);
    }
    //abspielen ( interpret + titelanzahl ausgeben)
    public void abspielen(){
        System.out.println("Die CD von "+interpret+" mit "+ anzahl+" Liedern wird abgespielt.");
    }

}
