
package model;

public class LaznoJeloSaInsektima extends StavkaMenija {

    private String izgled;

    public LaznoJeloSaInsektima(int id, String naziv, String opis,
                                double cena, String izgled) {

        super(id, naziv, opis, cena);
        setIzgled(izgled);
    }

    public String getIzgled() {
        return izgled;
    }

    public void setIzgled(String izgled) {
        if (izgled == null || izgled.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Izgled jela nije unet."
            );
        }

        this.izgled = izgled;
    }

    @Override
    public void prikaziDetalje() {
        System.out.println("Jelo: " + getNaziv());
        System.out.println("Opis: " + getOpis());
        System.out.println("Cena: " + getCena() + " RSD");
        System.out.println("Izgled: " + izgled);
        System.out.println("Napomena: Jelo ne sadrži prave insekte!");
    }
}
