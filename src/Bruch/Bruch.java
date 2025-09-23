package Bruch;

import java.sql.SQLOutput;

public class Bruch {

    int zaehler;

    int nenner;

    public void ausgeben() {

        System.out.println(zaehler + "/" + nenner);
    }

    public void erweitern(int i) {
        zaehler = zaehler * i;
        nenner = nenner * i;

    }

    public void multiplizieren(Bruch b) {
        this.zaehler = this.zaehler * b.zaehler;
        this.nenner = this.nenner * b.nenner;

    }

    public int getZaehler() {

        int z = this.zaehler;
        return(z);
    }
    public void setzen(int z,int n){
        this.zaehler=z;
        this.nenner=n;
    }

    public void setzten(int wert){
        this.zaehler=wert;
        this.nenner=wert;
    }
}
