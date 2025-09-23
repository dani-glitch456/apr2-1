package Medien;

import java.lang.management.MonitorInfo;

public class Radio {
    public static void main(String[] args) {
        CD cd1= new CD();
        cd1.interpret= "Daniel";
        cd1.anzahl= 34;

        int anzahl= cd1.getAnzahl();
        System.out.println("Anzahl der Lieder: "+ anzahl);

        cd1.abspielen();
    }
}
