
package model;

public class ObicnoJelo extends StavkaMenija {

    private boolean vegetarijansko;

    public ObicnoJelo(int id, String naziv, String opis,
                      double cena, boolean vegetarijansko) {

        super(id, naziv, opis, cena);
        this.vegetarijansko = vegetarijansko;
    }

    public boolean isVegetarijansko() {
        return vegetarijansko;
    }

    public void setVegetarijansko(boolean vegetarijansko) {
        this.vegetarijansko = vegetarijansko;
    }

    @Override
    public void prikaziDetalje() {
        System.out.println("Jelo: " + getNaziv());
        System.out.println("Opis: " + getOpis());
        System.out.println("Cena: " + getCena() + " RSD");
        System.out.println("Vegetarijansko: " +
                (vegetarijansko ? "Da" : "Ne"));
    }
}
