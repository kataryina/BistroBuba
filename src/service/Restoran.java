
package service;

import java.util.ArrayList;

import model.StavkaMenija;
import model.Gost;
import model.TematskiDogadjaj;
import model.Porudzbina;

public class Restoran {

    private String naziv;

    private ArrayList<StavkaMenija> meni;
    private ArrayList<Gost> gosti;
    private ArrayList<TematskiDogadjaj> dogadjaji;
    private ArrayList<Porudzbina> porudzbine;

    public Restoran(String naziv) {
        setNaziv(naziv);

        meni = new ArrayList<>();
        gosti = new ArrayList<>();
        dogadjaji = new ArrayList<>();
        porudzbine = new ArrayList<>();
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Naziv restorana ne sme biti prazan."
            );
        }
        this.naziv = naziv;
    }

    public void dodajStavkuMenija(StavkaMenija stavka) {
        if (stavka == null) {
            throw new IllegalArgumentException(
                "Stavka menija ne može biti null."
            );
        }
        meni.add(stavka);
    }

    public void dodajGosta(Gost gost) {
        if (gost == null) {
            throw new IllegalArgumentException(
                "Gost ne može biti null."
            );
        }
        gosti.add(gost);
    }

    public void dodajDogadjaj(TematskiDogadjaj dogadjaj) {
        if (dogadjaj == null) {
            throw new IllegalArgumentException(
                "Događaj ne može biti null."
            );
        }
        dogadjaji.add(dogadjaj);
    }

    public void dodajPorudzbinu(Porudzbina porudzbina) {
        if (porudzbina == null) {
            throw new IllegalArgumentException(
                "Porudžbina ne može biti null."
            );
        }
        porudzbine.add(porudzbina);
    }

    public ArrayList<StavkaMenija> getMeni() {
        return new ArrayList<>(meni);
    }

    public ArrayList<Gost> getGosti() {
        return new ArrayList<>(gosti);
    }

    public ArrayList<TematskiDogadjaj> getDogadjaji() {
        return new ArrayList<>(dogadjaji);
    }

    public ArrayList<Porudzbina> getPorudzbine() {
        return new ArrayList<>(porudzbine);
    }

    public Gost pronadjiGostaPoId(int id) {
        for (Gost gost : gosti) {
            if (gost.getGostId() == id) {
                return gost;
            }
        }
        return null;
    }

    public void prikaziMeni() {
        System.out.println("\n===== MENI BISTRO BUBE =====");

        for (StavkaMenija stavka : meni) {
            stavka.prikaziDetalje();
            System.out.println("----------------------");
        }
    }

    public void prikaziDogadjaje() {
        System.out.println("\n===== TEMATSKE VEČERI =====");

        for (TematskiDogadjaj dogadjaj : dogadjaji) {
            dogadjaj.prikaziDetaljeDogadjaja();
            System.out.println("----------------------");
        }
    }
}
