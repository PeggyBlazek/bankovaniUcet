package cz.blazeksps;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        BankovniUcet bu01 = new BankovniUcet("121-25698172/0100",0 , "blazek");
        bu01.vypisInfo();
        bu01.uloz(50);
        bu01.vypisInfo();

        BankovniUcet bu02 = new BankovniUcet("121-2412412521/0100",0, "pepa");
        bu02.vypisInfo();
        bu02.uloz(2010);
        bu02.vypisInfo();
    }
}