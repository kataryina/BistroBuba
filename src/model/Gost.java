
package model;

public class Gost {

    private int gostId;
    private String ime;
    private String email;
    private int brojPoena;

    public Gost(int gostId, String ime, String email) {
        setGostId(gostId);
        setIme(ime);
        setEmail(email);
        this.brojPoena = 0;
    }

    public int getGostId() {
        return gostId;
    }

    public void setGostId(int gostId) {
        if (gostId <= 0) {
            throw new IllegalArgumentException(
                "ID gosta mora biti pozitivan."
            );
        }
        this.gostId = gostId;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Ime gosta ne sme biti prazno."
            );
        }
        this.ime = ime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")
                || !email.contains(".")) {
            throw new IllegalArgumentException(
                "Email adresa nije ispravna."
            );
        }
        this.email = email;
    }

    public int getBrojPoena() {
        return brojPoena;
    }

    public void dodajPoene(int poeni) {
        if (poeni <= 0) {
            throw new IllegalArgumentException(
                "Broj poena mora biti pozitivan."
            );
        }
        brojPoena += poeni;
    }

    public void prikaziInformacijeOGostu() {
        System.out.println("Gost: " + ime);
        System.out.println("Email: " + email);
        System.out.println("Broj poena: " + brojPoena);
    }
}
