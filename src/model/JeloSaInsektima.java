
package model;

import interfaces.MozeSnizeno;

public class JeloSaInsektima extends StavkaMenija implements MozeSnizeno {

    private String vrstaInsekta;

    public JeloSaInsektima(int id, String naziv, String opis,
                           double cena, String vrstaInsekta) {

        super(id, naziv, opis, cena);
        setVrstaInsekta(vrstaInsekta);
    }

    public String getVrstaInsekta() {
        return vrstaInsekta;
    }

    public void setVrstaInsekta(String vrstaInsekta) {
        if (vrstaInsekta == null || vrstaInsekta.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Vrsta insekta nije uneta."
            );
        }
        this.vrstaInsekta = vrstaInsekta;
    }

    @Override
    public void prikaziDetalje() {
        System.out.println("Jelo: " + getNaziv());
        System.out.println("Opis: " + getOpis());
        System.out.println("Cena: " + getCena() + " RSD");
        System.out.println("Vrsta insekta: " + vrstaInsekta);
    }

    @Override
    public double obracunajPopust(double procenat) {
        if (Double.isNaN(procenat) || Double.isInfinite(procenat)
                || procenat < 0 || procenat > 100) {
            throw new IllegalArgumentException(
                "Procenat popusta mora biti između 0 i 100."
            );
        }

        return getCena() * (1 - procenat / 100);
    }
}
