package Bruch;

public class Bruchtest {
    public static void main(String[] args) {
        Bruch bruch1 = new Bruch();
        bruch1.zaehler= 1;
        bruch1.nenner=3;

        Bruch bruch2 = new Bruch();
        bruch2.zaehler= 2;
        bruch2.nenner=4;



      bruch1.erweitern(2);
      bruch1.ausgeben();

        bruch1.multiplizieren(bruch2);
       bruch1.ausgeben();

        int z = bruch1.getZaehler();
        System.out.println(z);


        bruch1.setzen(2,5);
        bruch1.ausgeben();

        bruch1.setzten(4);
        bruch1.ausgeben();


    }
}
