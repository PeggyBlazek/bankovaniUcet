package cz.blazeksps;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        BankovniUcet bu01 = new BankovniUcet("121-25698172/0100",0 , "blazek");
        bu01.vypisInfo();
        bu01.uloz(50);
        bu01.vypisInfo();
    }
}