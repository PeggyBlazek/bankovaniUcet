package cz.blazeksps;

public class UcetPlaceni extends BankovniUcet {
    private double poplatekZaVyber;

    public UcetPlaceni(String cisloUctu, String majitel, double poplatekZaVyber) {
        super(cisloUctu, majitel);
        this.poplatekZaVyber = poplatekZaVyber;
    }

    @Override
    public void vypisInfo() {
        super.vypisInfo();
        System.out.println("Poplatek za výběr: " + poplatekZaVyber);
    }



    @Override
    public boolean vyber(double castka) {
        if (castka < 0 || super.getStavUctu() <= (castka + poplatekZaVyber)) return false;
        double vysledek = super.getStavUctu() - (castka + poplatekZaVyber);
        super.setStavUctu(vysledek);
        return true;
    }
}
