
package model;

public class Pice extends StavkaMenija {

    private boolean sadrziAlkohol;

    public Pice(int id, String naziv, String opis,
                double cena, boolean sadrziAlkohol) {

        super(id, naziv, opis, cena);
        this.sadrziAlkohol = sadrziAlkohol;
    }

    public boolean isSadrziAlkohol() {
        return sadrziAlkohol;
    }

    public void setSadrziAlkohol(boolean sadrziAlkohol) {
        this.sadrziAlkohol = sadrziAlkohol;
    }

    @Override
    public void prikaziDetalje() {
        System.out.println("Piće: " + getNaziv());
        System.out.println("Opis: " + getOpis());
        System.out.println("Cena: " + getCena() + " RSD");
        System.out.println("Sadrži alkohol: " +
                (sadrziAlkohol ? "Da" : "Ne"));
    }
}
