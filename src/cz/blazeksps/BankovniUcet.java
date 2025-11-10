package cz.blazeksps;

public class BankovniUcet {

    private String cisloUctu;
    private String majitel;
    private double stavUctu;

    public BankovniUcet(String cisloUctu, String majitel) {
        this.cisloUctu = cisloUctu;
        this.majitel = majitel;
    }

    public String getCisloUctu() {
        return cisloUctu;
    }

    public String getMajitel() {
        return majitel;
    }

    public double getStavUctu() {
        return stavUctu;
    }

    public void setStavUctu(double stavUctu) {
        this.stavUctu = stavUctu;
    }

    public void setMajitel(String majitel) {
        this.majitel = majitel;
    }

    public boolean uloz(double castka){
        if (castka < 0) return false;
        stavUctu += castka;
        return true;
    }

    public boolean vyber(double castka){
        if (castka < 0 && stavUctu <= castka) return false;
        stavUctu -= castka;
        return false;
    }


    public void vypisInfo(){
        System.out.println("Číslo účtu: " + cisloUctu);
        System.out.println("Majitel: " + majitel);
        System.out.println("Stav účtu: " + stavUctu + "\n");
    }
}
