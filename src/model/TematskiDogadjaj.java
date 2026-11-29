
package model;

import java.time.LocalDateTime;

public class TematskiDogadjaj {

    private int dogadjajId;
    private String naziv;
    private String opis;
    private LocalDateTime datumIVreme;
    private int kapacitet;
    private double cenaKarte;

    public TematskiDogadjaj(int dogadjajId, String naziv,
            String opis, LocalDateTime datumIVreme,
            int kapacitet, double cenaKarte) {

        setDogadjajId(dogadjajId);
        setNaziv(naziv);
        setOpis(opis);
        setDatumIVreme(datumIVreme);
        setKapacitet(kapacitet);
        setCenaKarte(cenaKarte);
    }

    public int getDogadjajId() {
        return dogadjajId;
    }

    public void setDogadjajId(int dogadjajId) {
        if (dogadjajId <= 0) {
            throw new IllegalArgumentException(
                "ID događaja mora biti pozitivan."
            );
        }
        this.dogadjajId = dogadjajId;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Naziv događaja ne sme biti prazan."
            );
        }
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        if (opis == null || opis.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Opis događaja ne sme biti prazan."
            );
        }
        this.opis = opis;
    }

    public LocalDateTime getDatumIVreme() {
        return datumIVreme;
    }

    public void setDatumIVreme(LocalDateTime datumIVreme) {
        if (datumIVreme == null ||
                !datumIVreme.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                "Datum i vreme događaja moraju biti u budućnosti."
            );
        }
        this.datumIVreme = datumIVreme;
    }

    public int getKapacitet() {
        return kapacitet;
    }

    public void setKapacitet(int kapacitet) {
        if (kapacitet <= 0) {
            throw new IllegalArgumentException(
                "Kapacitet mora biti veći od nule."
            );
        }
        this.kapacitet = kapacitet;
    }

    public double getCenaKarte() {
        return cenaKarte;
    }

    public void setCenaKarte(double cenaKarte) {
        if (Double.isNaN(cenaKarte) ||
                Double.isInfinite(cenaKarte) || cenaKarte < 0) {
            throw new IllegalArgumentException(
                "Cena karte ne može biti negativna niti neispravna."
            );
        }
        this.cenaKarte = cenaKarte;
    }

    public void prikaziDetaljeDogadjaja() {
        System.out.println("Događaj: " + naziv);
        System.out.println("Opis: " + opis);
        System.out.println("Datum i vreme: " + datumIVreme);
        System.out.println("Kapacitet: " + kapacitet);
        System.out.println("Cena karte: " + cenaKarte + " RSD");
    }
}
