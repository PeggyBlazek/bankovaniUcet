package cz.blazeksps;

public class Main {
    public static void main(String[] args) {

        BankovniUcet bu01 = new BankovniUcet("121-25698172/0100","blazek");
        bu01.vypisInfo();
        bu01.uloz(50);
        bu01.vypisInfo();
        bu01.vyber(20);
        bu01.vypisInfo();

        UcetPlaceni up01 = new UcetPlaceni("121-255746321/0100", "blazek" , 2);
        up01.uloz(2000);
        up01.vypisInfo();
        up01.vyber(2000);
        up01.vypisInfo();
        up01.uloz(100);



    }
}