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
}
