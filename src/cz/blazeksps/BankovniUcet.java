package cz.blazeksps;

public class BankovniUcet {

    private String cisloUctu;
    private String majitel;
    private double stavUctu;

    public BankovniUcet(String cisloUctu, double sravUctu, String majitel) {
        this.cisloUctu = cisloUctu;
        this.majitel = majitel;
        this.stavUctu = 0;
    }
    public void vypisInfo(){
        System.out.println("Číslo účtu: " + cisloUctu);
        System.out.println("Majitel: " + majitel);
        System.out.println("Stav účtu: " + stavUctu);
    }


}
