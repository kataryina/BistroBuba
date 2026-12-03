package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import interfaces.MozeSnizeno;
import model.Gost;
import model.JeloSaInsektima;
import model.LaznoJeloSaInsektima;
import model.ObicnoJelo;
import model.Pice;
import model.Porudzbina;
import model.StavkaMenija;
import model.TematskiDogadjaj;
import service.Restoran;

public class GlavniProzor extends JFrame {

    private Restoran restoran;

    private JTextArea prikazMenija;
    private JTextArea prikazGostiju;
    private JTextArea prikazDogadjaja;
    private JTextArea prikazPorudzbina;

    private static final DateTimeFormatter FORMAT_DATUMA =
        DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private static final String[] STATUSI = {
        "Na čekanju", "U pripremi", "Servirano", "Plaćeno"
    };

    // Boje Bistro Bube
    private final Color tamnoZelena = new Color(38, 61, 43);
    private final Color jakaZelena = new Color(82, 116, 67);
    private final Color braon = new Color(112, 69, 47);
    private final Color tamnoBraon = new Color(77, 46, 32);
    private final Color bez = new Color(232, 214, 185);
    private final Color krem = new Color(247, 239, 222);
    private final Color bela = new Color(255, 250, 240);

    public GlavniProzor(Restoran restoran) {

        this.restoran = restoran;

        setTitle("Bistro Buba");
        setSize(900, 650);
        setMinimumSize(new Dimension(780, 540));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ikonica aplikacije
        URL logoPutanja = getClass().getResource("/resources/buba.png");

        if (logoPutanja != null) {
            ImageIcon logo = new ImageIcon(logoPutanja);
            Image malaIkonica = logo.getImage().getScaledInstance(
                48, 48, Image.SCALE_SMOOTH
            );
            setIconImage(malaIkonica);
        }

        // Glavni panel sa pozadinom
        PozadinaPanel pozadina = new PozadinaPanel();

        setContentPane(pozadina);
        pozadina.setLayout(new BorderLayout(12, 12));
        pozadina.setBorder(BorderFactory.createEmptyBorder(15, 18, 15, 18));

        // Zaglavlje
        JPanel zaglavlje = new JPanel(new BorderLayout(12, 5));
        zaglavlje.setBackground(tamnoZelena);
        zaglavlje.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));

        JLabel naslov = new JLabel("BISTRO BUBA", SwingConstants.CENTER);
        naslov.setFont(new Font("Serif", Font.BOLD, 34));
        naslov.setForeground(bez);

        JLabel podnaslov = new JLabel(
            "Dobro došli u naš neobični restoran",
            SwingConstants.CENTER
        );
        podnaslov.setFont(new Font("Serif", Font.ITALIC, 16));
        podnaslov.setForeground(krem);

        JPanel tekstZaglavlja = new JPanel(new BorderLayout(3, 3));
        tekstZaglavlja.setBackground(tamnoZelena);
        tekstZaglavlja.add(naslov, BorderLayout.CENTER);
        tekstZaglavlja.add(podnaslov, BorderLayout.SOUTH);

        // Logo
        if (logoPutanja != null) {
            ImageIcon originalniLogo = new ImageIcon(logoPutanja);
            Image logoSlika = originalniLogo.getImage()
                .getScaledInstance(65, 65, Image.SCALE_SMOOTH);

            JLabel logo = new JLabel(new ImageIcon(logoSlika));
            logo.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
            zaglavlje.add(logo, BorderLayout.WEST);
        }

        zaglavlje.add(tekstZaglavlja, BorderLayout.CENTER);
        pozadina.add(zaglavlje, BorderLayout.NORTH);

        // Kartice
        JTabbedPane kartice = new JTabbedPane();

        kartice.setFont(new Font("Serif", Font.BOLD, 15));
        kartice.setForeground(tamnoZelena);
        kartice.setBackground(krem);

        prikazMenija = napraviTekstualniPrikaz();
        prikazGostiju = napraviTekstualniPrikaz();
        prikazDogadjaja = napraviTekstualniPrikaz();
        prikazPorudzbina = napraviTekstualniPrikaz();

        // Dugmad po karticama
        JButton dugmeNovaStavka = napraviDugme("✿  Dodaj stavku");
        dugmeNovaStavka.addActionListener(e -> dodajStavkuMenija());

        JButton dugmeDostupnost = napraviDugme("✿  Promeni dostupnost");
        dugmeDostupnost.addActionListener(e -> promeniDostupnost());

        JButton dugmeNoviGost = napraviDugme("✿  Dodaj gosta");
        dugmeNoviGost.addActionListener(e -> dodajGosta());

        JButton dugmePoeni = napraviDugme("✿  Dodaj poene");
        dugmePoeni.addActionListener(e -> dodajPoeneGostu());

        JButton dugmeNoviDogadjaj = napraviDugme("✿  Dodaj događaj");
        dugmeNoviDogadjaj.addActionListener(e -> dodajDogadjaj());

        JButton dugmeNovaPorudzbina = napraviDugme("✿  Nova porudžbina");
        dugmeNovaPorudzbina.addActionListener(e -> napraviPorudzbinu());

        JButton dugmeStatus = napraviDugme("✿  Promeni status");
        dugmeStatus.addActionListener(e -> promeniStatus());

        kartice.addTab("Meni",
            napraviPanel(prikazMenija, dugmeNovaStavka, dugmeDostupnost));
        kartice.addTab("Gosti",
            napraviPanel(prikazGostiju, dugmeNoviGost, dugmePoeni));
        kartice.addTab("Događaji",
            napraviPanel(prikazDogadjaja, dugmeNoviDogadjaj));
        kartice.addTab("Porudžbine",
            napraviPanel(prikazPorudzbina, dugmeNovaPorudzbina, dugmeStatus));

        kartice.setBorder(BorderFactory.createLineBorder(tamnoZelena, 2));

        pozadina.add(kartice, BorderLayout.CENTER);

        // Donji panel
        JPanel donjiPanel = new JPanel();
        donjiPanel.setOpaque(false);

        JButton dugmeOsvezi = napraviDugme("✿  Osveži prikaz");
        dugmeOsvezi.addActionListener(e -> osveziPrikaze());

        donjiPanel.add(dugmeOsvezi);
        pozadina.add(donjiPanel, BorderLayout.SOUTH);

        osveziPrikaze();
    }

    // IZGLED 

    private JTextArea napraviTekstualniPrikaz() {

        JTextArea prikaz = new JTextArea();

        prikaz.setEditable(false);
        prikaz.setFont(new Font("Serif", Font.PLAIN, 17));
        prikaz.setForeground(tamnoBraon);
        prikaz.setBackground(krem);
        prikaz.setLineWrap(true);
        prikaz.setWrapStyleWord(true);
        prikaz.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        return prikaz;
    }

    // Panel za svaku karticu: tekst u sredini, dugmad ispod
    private JPanel napraviPanel(JTextArea prikaz, JButton... dugmad) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(krem);
        panel.setBorder(BorderFactory.createLineBorder(bez, 3));

        JScrollPane skrol = new JScrollPane(prikaz);
        skrol.setBorder(BorderFactory.createEmptyBorder());
        skrol.getViewport().setBackground(krem);

        JPanel traka = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        traka.setBackground(krem);

        for (JButton dugme : dugmad) {
            traka.add(dugme);
        }

        panel.add(skrol, BorderLayout.CENTER);
        panel.add(traka, BorderLayout.SOUTH);

        return panel;
    }

    // Zaobljena dugmad
    private JButton napraviDugme(String tekst) {

        JButton dugme = new JButton(tekst) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                if (getModel().isPressed()) {
                    g2.setColor(tamnoBraon);
                } else if (getModel().isRollover()) {
                    g2.setColor(jakaZelena);
                } else {
                    g2.setColor(braon);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.dispose();

                super.paintComponent(g);
            }
        };

        dugme.setFont(new Font("Serif", Font.BOLD, 16));
        dugme.setForeground(bela);
        dugme.setFocusPainted(false);
        dugme.setContentAreaFilled(false);
        dugme.setBorderPainted(false);
        dugme.setOpaque(false);
        dugme.setBorder(BorderFactory.createEmptyBorder(11, 25, 11, 25));
        dugme.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return dugme;
    }

    // POMOĆNE METODE 

    private boolean prikaziFormu(String naslov, JPanel forma) {
        int izbor = JOptionPane.showConfirmDialog(
            this, forma, naslov,
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );
        return izbor == JOptionPane.OK_OPTION;
    }

    private void prikaziGresku(String poruka) {
        JOptionPane.showMessageDialog(
            this, poruka, "Greška", JOptionPane.ERROR_MESSAGE
        );
    }

    private void prikaziPoruku(String poruka) {
        JOptionPane.showMessageDialog(
            this, poruka, "Bistro Buba", JOptionPane.INFORMATION_MESSAGE
        );
    }

    private JPanel napraviFormu() {
        return new JPanel(new GridLayout(0, 2, 10, 10));
    }

    private double parsirajBroj(String tekst) {
        return Double.parseDouble(tekst.trim().replace(',', '.'));
    }

    private int sledeciIdStavke() {
        int max = 0;
        for (StavkaMenija s : restoran.getMeni()) {
            max = Math.max(max, s.getId());
        }
        return max + 1;
    }

    private int sledeciIdGosta() {
        int max = 0;
        for (Gost g : restoran.getGosti()) {
            max = Math.max(max, g.getGostId());
        }
        return max + 1;
    }

    private int sledeciIdDogadjaja() {
        int max = 0;
        for (TematskiDogadjaj d : restoran.getDogadjaji()) {
            max = Math.max(max, d.getDogadjajId());
        }
        return max + 1;
    }

    private int sledeciIdPorudzbine() {
        int max = 0;
        for (Porudzbina p : restoran.getPorudzbine()) {
            max = Math.max(max, p.getPorudzbinaId());
        }
        return max + 1;
    }

    // MENI

    private void dodajStavkuMenija() {

        String[] tipovi = {
            "Obično jelo", "Jelo sa insektima",
            "Lažno jelo sa insektima", "Piće"
        };

        JComboBox<String> tip = new JComboBox<>(tipovi);
        JTextField naziv = new JTextField();
        JTextField opis = new JTextField();
        JTextField cena = new JTextField();
        JLabel dodatnoOznaka = new JLabel("Dodatno:");
        JTextField dodatno = new JTextField();
        JCheckBox oznaka = new JCheckBox("Vegetarijansko");

        // Prilagođavanje polja izabranom tipu stavke
        Runnable prilagodi = () -> {
            switch (tip.getSelectedIndex()) {
                case 0:
                    dodatnoOznaka.setText("Dodatno:");
                    dodatno.setEnabled(false);
                    oznaka.setText("Vegetarijansko");
                    oznaka.setEnabled(true);
                    break;
                case 1:
                    dodatnoOznaka.setText("Vrsta insekta:");
                    dodatno.setEnabled(true);
                    oznaka.setText("(nije potrebno)");
                    oznaka.setEnabled(false);
                    break;
                case 2:
                    dodatnoOznaka.setText("Izgled jela:");
                    dodatno.setEnabled(true);
                    oznaka.setText("(nije potrebno)");
                    oznaka.setEnabled(false);
                    break;
                default:
                    dodatnoOznaka.setText("Dodatno:");
                    dodatno.setEnabled(false);
                    oznaka.setText("Sadrži alkohol");
                    oznaka.setEnabled(true);
                    break;
            }
        };

        tip.addActionListener(e -> prilagodi.run());
        prilagodi.run();

        JPanel forma = napraviFormu();
        forma.add(new JLabel("Vrsta stavke:"));
        forma.add(tip);
        forma.add(new JLabel("Naziv:"));
        forma.add(naziv);
        forma.add(new JLabel("Opis:"));
        forma.add(opis);
        forma.add(new JLabel("Cena (RSD):"));
        forma.add(cena);
        forma.add(dodatnoOznaka);
        forma.add(dodatno);
        forma.add(new JLabel("Svojstvo:"));
        forma.add(oznaka);

        if (!prikaziFormu("Nova stavka menija", forma)) {
            return;
        }

        try {
            int id = sledeciIdStavke();
            double c = parsirajBroj(cena.getText());
            StavkaMenija stavka;

            switch (tip.getSelectedIndex()) {
                case 0:
                    stavka = new ObicnoJelo(id, naziv.getText(),
                        opis.getText(), c, oznaka.isSelected());
                    break;
                case 1:
                    stavka = new JeloSaInsektima(id, naziv.getText(),
                        opis.getText(), c, dodatno.getText());
                    break;
                case 2:
                    stavka = new LaznoJeloSaInsektima(id, naziv.getText(),
                        opis.getText(), c, dodatno.getText());
                    break;
                default:
                    stavka = new Pice(id, naziv.getText(),
                        opis.getText(), c, oznaka.isSelected());
                    break;
            }

            restoran.dodajStavkuMenija(stavka);
            osveziPrikaze();

        } catch (NumberFormatException ex) {
            prikaziGresku("Cena mora biti broj (npr. 450 ili 450.50).");
        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    private void promeniDostupnost() {

        ArrayList<StavkaMenija> meni = restoran.getMeni();

        if (meni.isEmpty()) {
            prikaziPoruku("Meni je prazan.");
            return;
        }

        JComboBox<String> izbor = new JComboBox<>();
        for (StavkaMenija s : meni) {
            izbor.addItem(s.getNaziv() + (s.isDostupna()
                ? "  (dostupno)" : "  (nedostupno)"));
        }

        JPanel forma = napraviFormu();
        forma.add(new JLabel("Stavka:"));
        forma.add(izbor);

        if (!prikaziFormu("Promena dostupnosti", forma)) {
            return;
        }

        StavkaMenija stavka = meni.get(izbor.getSelectedIndex());
        stavka.setDostupna(!stavka.isDostupna());
        osveziPrikaze();
    }

    // GOSTI 

    private void dodajGosta() {

        JTextField ime = new JTextField();
        JTextField email = new JTextField();

        JPanel forma = napraviFormu();
        forma.add(new JLabel("Ime i prezime:"));
        forma.add(ime);
        forma.add(new JLabel("Email:"));
        forma.add(email);

        if (!prikaziFormu("Novi gost", forma)) {
            return;
        }

        try {
            Gost gost = new Gost(sledeciIdGosta(),
                ime.getText(), email.getText());
            restoran.dodajGosta(gost);
            osveziPrikaze();

        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    private void dodajPoeneGostu() {

        ArrayList<Gost> gosti = restoran.getGosti();

        if (gosti.isEmpty()) {
            prikaziPoruku("Nema registrovanih gostiju.");
            return;
        }

        JComboBox<String> izbor = new JComboBox<>();
        for (Gost g : gosti) {
            izbor.addItem(g.getIme() + "  (" + g.getBrojPoena() + " poena)");
        }

        JTextField poeni = new JTextField();

        JPanel forma = napraviFormu();
        forma.add(new JLabel("Gost:"));
        forma.add(izbor);
        forma.add(new JLabel("Broj poena:"));
        forma.add(poeni);

        if (!prikaziFormu("Dodavanje poena", forma)) {
            return;
        }

        try {
            int p = Integer.parseInt(poeni.getText().trim());
            gosti.get(izbor.getSelectedIndex()).dodajPoene(p);
            osveziPrikaze();

        } catch (NumberFormatException ex) {
            prikaziGresku("Broj poena mora biti ceo broj.");
        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    // DOGAĐAJI 

    private void dodajDogadjaj() {

        JTextField naziv = new JTextField();
        JTextField opis = new JTextField();
        JTextField datum = new JTextField(
            LocalDateTime.now().plusDays(7).format(FORMAT_DATUMA)
        );
        JTextField kapacitet = new JTextField();
        JTextField cenaKarte = new JTextField();

        JPanel forma = napraviFormu();
        forma.add(new JLabel("Naziv:"));
        forma.add(naziv);
        forma.add(new JLabel("Opis:"));
        forma.add(opis);
        forma.add(new JLabel("Datum (dd.MM.yyyy HH:mm):"));
        forma.add(datum);
        forma.add(new JLabel("Kapacitet:"));
        forma.add(kapacitet);
        forma.add(new JLabel("Cena karte (RSD):"));
        forma.add(cenaKarte);

        if (!prikaziFormu("Novi tematski događaj", forma)) {
            return;
        }

        try {
            LocalDateTime vreme = LocalDateTime.parse(
                datum.getText().trim(), FORMAT_DATUMA
            );

            TematskiDogadjaj dogadjaj = new TematskiDogadjaj(
                sledeciIdDogadjaja(),
                naziv.getText(),
                opis.getText(),
                vreme,
                Integer.parseInt(kapacitet.getText().trim()),
                parsirajBroj(cenaKarte.getText())
            );

            restoran.dodajDogadjaj(dogadjaj);
            osveziPrikaze();

        } catch (DateTimeParseException ex) {
            prikaziGresku("Datum mora biti u formatu dd.MM.yyyy HH:mm "
                + "(npr. 15.12.2026 20:00).");
        } catch (NumberFormatException ex) {
            prikaziGresku("Kapacitet mora biti ceo broj, a cena broj.");
        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    //  PORUDŽBINE 

    private void napraviPorudzbinu() {

        ArrayList<Gost> gosti = restoran.getGosti();

        ArrayList<StavkaMenija> dostupne = new ArrayList<>();
        for (StavkaMenija s : restoran.getMeni()) {
            if (s.isDostupna()) {
                dostupne.add(s);
            }
        }

        if (gosti.isEmpty()) {
            prikaziPoruku("Prvo dodaj bar jednog gosta.");
            return;
        }

        if (dostupne.isEmpty()) {
            prikaziPoruku("Nema dostupnih stavki menija.");
            return;
        }

        JComboBox<String> izborGosta = new JComboBox<>();
        for (Gost g : gosti) {
            izborGosta.addItem(g.getIme());
        }

        JList<String> listaStavki = new JList<>();
        String[] nazivi = new String[dostupne.size()];
        for (int i = 0; i < dostupne.size(); i++) {
            StavkaMenija s = dostupne.get(i);
            nazivi[i] = s.getNaziv() + "  -  " + s.getCena() + " RSD";
        }
        listaStavki.setListData(nazivi);
        listaStavki.setSelectionMode(
            ListSelectionModel.MULTIPLE_INTERVAL_SELECTION
        );
        listaStavki.setVisibleRowCount(8);

        JScrollPane skrol = new JScrollPane(listaStavki);
        skrol.setPreferredSize(new Dimension(360, 180));

        JPanel forma = new JPanel(new BorderLayout(10, 10));

        JPanel gore = new JPanel(new GridLayout(1, 2, 10, 10));
        gore.add(new JLabel("Gost:"));
        gore.add(izborGosta);

        JPanel sredina = new JPanel(new BorderLayout(5, 5));
        sredina.add(new JLabel(
            "Izaberi stavke (Ctrl + klik za više):"), BorderLayout.NORTH);
        sredina.add(skrol, BorderLayout.CENTER);

        forma.add(gore, BorderLayout.NORTH);
        forma.add(sredina, BorderLayout.CENTER);

        if (!prikaziFormu("Nova porudžbina", forma)) {
            return;
        }

        int[] izabrane = listaStavki.getSelectedIndices();

        if (izabrane.length == 0) {
            prikaziGresku("Porudžbina mora imati bar jednu stavku.");
            return;
        }

        try {
            Gost gost = gosti.get(izborGosta.getSelectedIndex());
            Porudzbina porudzbina =
                new Porudzbina(sledeciIdPorudzbine(), gost);

            for (int indeks : izabrane) {
                porudzbina.dodajStavku(dostupne.get(indeks));
            }

            restoran.dodajPorudzbinu(porudzbina);

            // Gost dobija po 1 poen na svakih 100 RSD
            int poeni = (int) (porudzbina.obracunajUkupnuCenu() / 100);
            if (poeni > 0) {
                gost.dodajPoene(poeni);
            }

            osveziPrikaze();

        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    private void promeniStatus() {

        ArrayList<Porudzbina> porudzbine = restoran.getPorudzbine();

        if (porudzbine.isEmpty()) {
            prikaziPoruku("Nema porudžbina.");
            return;
        }

        JComboBox<String> izborPorudzbine = new JComboBox<>();
        for (Porudzbina p : porudzbine) {
            izborPorudzbine.addItem("Br. " + p.getPorudzbinaId() + " - "
                + p.getGost().getIme() + " (" + p.getStatus() + ")");
        }

        JComboBox<String> izborStatusa = new JComboBox<>(STATUSI);

        JPanel forma = napraviFormu();
        forma.add(new JLabel("Porudžbina:"));
        forma.add(izborPorudzbine);
        forma.add(new JLabel("Novi status:"));
        forma.add(izborStatusa);

        if (!prikaziFormu("Promena statusa", forma)) {
            return;
        }

        try {
            porudzbine.get(izborPorudzbine.getSelectedIndex())
                .setStatus((String) izborStatusa.getSelectedItem());
            osveziPrikaze();

        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    // PRIKAZ 

    private void osveziPrikaze() {

        StringBuilder meni = new StringBuilder();

        for (StavkaMenija stavka : restoran.getMeni()) {

            meni.append("✿  ").append(stavka.getNaziv());

            if (!stavka.isDostupna()) {
                meni.append("  (trenutno nedostupno)");
            }

            meni.append("\n").append(stavka.getOpis())
                .append("\nCena: ").append(stavka.getCena())
                .append(" RSD");

            // Specifični detalji zavise od stvarnog tipa objekta
            if (stavka instanceof JeloSaInsektima) {
                meni.append("\nVrsta insekta: ")
                    .append(((JeloSaInsektima) stavka).getVrstaInsekta());
                meni.append("\nAkcijska cena (-10%): ")
                .append(((JeloSaInsektima) stavka).obracunajPopust(10))
                .append(" RSD");
            } else if (stavka instanceof LaznoJeloSaInsektima) {
                meni.append("\nIzgled: ")
                    .append(((LaznoJeloSaInsektima) stavka).getIzgled())
                    .append(" (bez pravih insekata)");
            } else if (stavka instanceof ObicnoJelo) {
                meni.append(((ObicnoJelo) stavka).isVegetarijansko()
                    ? "\nVegetarijansko" : "\nNije vegetarijansko");
            } else if (stavka instanceof Pice) {
                meni.append(((Pice) stavka).isSadrziAlkohol()
                    ? "\nSadrži alkohol" : "\nBez alkohola");
            }

            meni.append("\n\n");
        }

        prikazMenija.setText(
            meni.length() == 0 ? "Meni je trenutno prazan." : meni.toString()
        );
        prikazMenija.setCaretPosition(0);

        StringBuilder gosti = new StringBuilder();

        for (Gost gost : restoran.getGosti()) {
            gosti.append("Gost: ").append(gost.getIme())
                .append("\nEmail: ").append(gost.getEmail())
                .append("\nBroj poena: ").append(gost.getBrojPoena())
                .append("\n\n");
        }

        prikazGostiju.setText(
            gosti.length() == 0
                ? "Nema registrovanih gostiju." : gosti.toString()
        );
        prikazGostiju.setCaretPosition(0);

        StringBuilder dogadjaji = new StringBuilder();

        for (TematskiDogadjaj d : restoran.getDogadjaji()) {
            dogadjaji.append("✿  ").append(d.getNaziv())
                .append("\nOpis: ").append(d.getOpis())
                .append("\nDatum i vreme: ")
                .append(d.getDatumIVreme().format(FORMAT_DATUMA))
                .append("\nKapacitet: ").append(d.getKapacitet())
                .append("\nCena karte: ").append(d.getCenaKarte())
                .append(" RSD\n\n");
        }

        prikazDogadjaja.setText(
            dogadjaji.length() == 0
                ? "Nema zakazanih događaja." : dogadjaji.toString()
        );
        prikazDogadjaja.setCaretPosition(0);

        StringBuilder porudzbine = new StringBuilder();

        for (Porudzbina p : restoran.getPorudzbine()) {
            porudzbine.append("Porudžbina broj: ").append(p.getPorudzbinaId())
                .append("\nGost: ").append(p.getGost().getIme())
                .append("\nStatus: ").append(p.getStatus())
                .append("\nStavke: ");

            ArrayList<StavkaMenija> stavke = p.getStavke();
            for (int i = 0; i < stavke.size(); i++) {
                if (i > 0) {
                    porudzbine.append(", ");
                }
                porudzbine.append(stavke.get(i).getNaziv());
            }

            porudzbine.append("\nUkupno: ").append(p.obracunajUkupnuCenu())
                .append(" RSD\n\n");
        }

        prikazPorudzbina.setText(
            porudzbine.length() == 0
                ? "Nema porudžbina." : porudzbine.toString()
        );
        prikazPorudzbina.setCaretPosition(0);
    }

    //POZADINA 

    private class PozadinaPanel extends JPanel {

        private Image pozadina;

        public PozadinaPanel() {

            URL putanja = getClass().getResource("/resources/b.jpg");

            if (putanja != null) {
                pozadina = new ImageIcon(putanja).getImage();
            } else {
                System.out.println("Pozadinska slika nije pronađena!");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            if (pozadina != null) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR
                );

                g2.drawImage(pozadina, 0, 0, getWidth(), getHeight(), this);
                g2.dispose();

            } else {
                g.setColor(krem);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }

    // Pokretanje
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Restoran restoran = new Restoran("Bistro Buba");

            // Početni podaci da aplikacija ne bude prazna
            restoran.dodajStavkuMenija(new JeloSaInsektima(
                1, "Pohovani popci",
                "Hrskavi popci sa sosom od belog luka",
                890, "Popac"));
            restoran.dodajStavkuMenija(new LaznoJeloSaInsektima(
                2, "Čokoladna bubamara",
                "Desert od čokolade i malina",
                520, "Izgleda kao bubamara"));
            restoran.dodajStavkuMenija(new ObicnoJelo(
                3, "Šumska supa",
                "Supa od pečuraka i povrća",
                450, true));
            restoran.dodajStavkuMenija(new Pice(
                4, "Čaj od nane",
                "Topli čaj iz bistro bašte",
                180, false));

            restoran.dodajGosta(new Gost(1, "Ana Anić", "ana@mail.com"));

            restoran.dodajDogadjaj(new TematskiDogadjaj(
                1, "Veče pod lampionima",
                "Večera uz muziku i svetla među drvećem",
                LocalDateTime.now().plusDays(14),
                30, 1500));
            
         // ---- Demonstracija polimorfizma i interfejsa ----
            restoran.prikaziMeni();

            for (StavkaMenija s : restoran.getMeni()) {
                if (s instanceof MozeSnizeno) {
                    System.out.println(s.getNaziv() + " sa 10% popusta: "
                        + ((MozeSnizeno) s).obracunajPopust(10) + " RSD");
                }
            }
      
            new GlavniProzor(restoran).setVisible(true);
        });
    }
}
