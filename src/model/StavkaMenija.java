
package model;

public abstract class StavkaMenija {

    private int id;
    private String naziv;
    private String opis;
    private double cena;
    private boolean dostupna;

    public StavkaMenija(int id, String naziv, String opis, double cena) {
        setId(id);
        setNaziv(naziv);
        setOpis(opis);
        setCena(cena);
        this.dostupna = true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                "ID stavke menija mora biti pozitivan."
            );
        }
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Naziv stavke ne sme biti prazan."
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
                "Opis stavke ne sme biti prazan."
            );
        }
        this.opis = opis;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        if (Double.isNaN(cena) || Double.isInfinite(cena) || cena < 0) {
            throw new IllegalArgumentException(
                "Cena ne sme biti negativna niti neispravna."
            );
        }
        this.cena = cena;
    }

    public boolean isDostupna() {
        return dostupna;
    }

    public void setDostupna(boolean dostupna) {
        this.dostupna = dostupna;
    }

    public abstract void prikaziDetalje();
}
