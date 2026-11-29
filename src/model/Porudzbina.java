
package model;

import java.util.ArrayList;

public class Porudzbina {

    private int porudzbinaId;
    private Gost gost;
    private ArrayList<StavkaMenija> stavke;
    private String status;

    public Porudzbina(int porudzbinaId, Gost gost) {
        setPorudzbinaId(porudzbinaId);
        setGost(gost);
        this.stavke = new ArrayList<>();
        this.status = "Na čekanju";
    }

    public int getPorudzbinaId() {
        return porudzbinaId;
    }

    public void setPorudzbinaId(int porudzbinaId) {
        if (porudzbinaId <= 0) {
            throw new IllegalArgumentException(
                "ID porudžbine mora biti pozitivan."
            );
        }
        this.porudzbinaId = porudzbinaId;
    }

    public Gost getGost() {
        return gost;
    }

    public void setGost(Gost gost) {
        if (gost == null) {
            throw new IllegalArgumentException(
                "Porudžbina mora imati gosta."
            );
        }
        this.gost = gost;
    }

    public ArrayList<StavkaMenija> getStavke() {
        return new ArrayList<>(stavke);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Status ne sme biti prazan."
            );
        }
        this.status = status;
    }

    public void dodajStavku(StavkaMenija stavka) {
        if (stavka == null) {
            throw new IllegalArgumentException(
                "Stavka menija ne može biti null."
            );
        }

        if (!stavka.isDostupna()) {
            throw new IllegalArgumentException(
                "Stavka trenutno nije dostupna."
            );
        }

        stavke.add(stavka);
    }

    public double obracunajUkupnuCenu() {
        double ukupnaCena = 0;

        for (StavkaMenija stavka : stavke) {
            ukupnaCena += stavka.getCena();
        }

        return ukupnaCena;
    }

    public void prikaziDetaljePorudzbine() {
        System.out.println("Porudžbina broj: " + porudzbinaId);
        System.out.println("Gost: " + gost.getIme());
        System.out.println("Status: " + status);

        System.out.println("Naručene stavke:");

        for (StavkaMenija stavka : stavke) {
            stavka.prikaziDetalje();
        }

        System.out.println(
            "Ukupno: " + obracunajUkupnuCenu() + " RSD"
        );
    }
}
