
package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import model.StavkaMenija;
import model.Gost;
import model.TematskiDogadjaj;
import model.Porudzbina;
import service.Restoran;

public class GlavniProzor extends JFrame {

    private Restoran restoran;

    private JTextArea prikazMenija;
    private JTextArea prikazGostiju;
    private JTextArea prikazDogadjaja;
    private JTextArea prikazPorudzbina;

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
        setSize(850, 600);
        setMinimumSize(new Dimension(700, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ikonica aplikacije
        URL logoPutanja =
            getClass().getResource("/resources/buba.png");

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

        pozadina.setBorder(
            BorderFactory.createEmptyBorder(15, 18, 15, 18)
        );

        // Zaglavlje
        JPanel zaglavlje = new JPanel(new BorderLayout(12, 5));
        zaglavlje.setBackground(tamnoZelena);

        zaglavlje.setBorder(
            BorderFactory.createEmptyBorder(12, 18, 12, 18)
        );

        JLabel naslov = new JLabel(
            "BISTRO BUBA",
            SwingConstants.CENTER
        );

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

            logo.setBorder(
                BorderFactory.createEmptyBorder(0, 0, 0, 10)
            );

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

        kartice.addTab("Meni", napraviPanel(prikazMenija));
        kartice.addTab("Gosti", napraviPanel(prikazGostiju));
        kartice.addTab("Događaji", napraviPanel(prikazDogadjaja));
        kartice.addTab("Porudžbine", napraviPanel(prikazPorudzbina));

        kartice.setBorder(
            BorderFactory.createLineBorder(tamnoZelena, 2)
        );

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

    // Izgled tekstualnih prikaza
    private JTextArea napraviTekstualniPrikaz() {

        JTextArea prikaz = new JTextArea();

        prikaz.setEditable(false);
        prikaz.setFont(new Font("Serif", Font.PLAIN, 17));
        prikaz.setForeground(tamnoBraon);
        prikaz.setBackground(krem);

        prikaz.setLineWrap(true);
        prikaz.setWrapStyleWord(true);

        prikaz.setBorder(
            BorderFactory.createEmptyBorder(18, 22, 18, 22)
        );

        return prikaz;
    }

    // Panel za svaku karticu
    private JPanel napraviPanel(JTextArea prikaz) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(krem);

        panel.setBorder(
            BorderFactory.createLineBorder(bez, 3)
        );

        JScrollPane skrol = new JScrollPane(prikaz);

        skrol.setBorder(BorderFactory.createEmptyBorder());
        skrol.getViewport().setBackground(krem);

        panel.add(skrol, BorderLayout.CENTER);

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

                g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 25, 25
                );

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

        dugme.setBorder(
            BorderFactory.createEmptyBorder(11, 25, 11, 25)
        );

        dugme.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return dugme;
    }

    // Osvežavanje menija, gostiju, događaja i porudžbina
    private void osveziPrikaze() {

        StringBuilder meni = new StringBuilder();

        for (StavkaMenija stavka : restoran.getMeni()) {

            meni.append("✿  ")
                .append(stavka.getNaziv())
                .append("\nCena: ")
                .append(stavka.getCena())
                .append(" RSD\n\n");
        }

        prikazMenija.setText(
            meni.length() == 0
                ? "Meni je trenutno prazan."
                : meni.toString()
        );

        StringBuilder gosti = new StringBuilder();

        for (Gost gost : restoran.getGosti()) {

            gosti.append("Gost: ")
                .append(gost.getIme())
                .append("\nEmail: ")
                .append(gost.getEmail())
                .append("\nBroj poena: ")
                .append(gost.getBrojPoena())
                .append("\n\n");
        }

        prikazGostiju.setText(
            gosti.length() == 0
                ? "Nema registrovanih gostiju."
                : gosti.toString()
        );

        StringBuilder dogadjaji = new StringBuilder();

        for (TematskiDogadjaj dogadjaj : restoran.getDogadjaji()) {

            dogadjaji.append("✿  ")
                .append(dogadjaj.getNaziv())
                .append("\nOpis: ")
                .append(dogadjaj.getOpis())
                .append("\nDatum i vreme: ")
                .append(dogadjaj.getDatumIVreme())
                .append("\nCena karte: ")
                .append(dogadjaj.getCenaKarte())
                .append(" RSD\n\n");
        }

        prikazDogadjaja.setText(
            dogadjaji.length() == 0
                ? "Nema zakazanih događaja."
                : dogadjaji.toString()
        );

        StringBuilder porudzbine = new StringBuilder();

        for (Porudzbina porudzbina : restoran.getPorudzbine()) {

            porudzbine.append("Porudžbina broj: ")
                .append(porudzbina.getPorudzbinaId())
                .append("\nGost: ")
                .append(porudzbina.getGost().getIme())
                .append("\nStatus: ")
                .append(porudzbina.getStatus())
                .append("\nUkupno: ")
                .append(porudzbina.obracunajUkupnuCenu())
                .append(" RSD\n\n");
        }

        prikazPorudzbina.setText(
            porudzbine.length() == 0
                ? "Nema porudžbina."
                : porudzbine.toString()
        );
    }

    // Pozadinska slika
    private class PozadinaPanel extends JPanel {

        private Image pozadina;

        public PozadinaPanel() {

            URL putanja =
                getClass().getResource("/resources/b.jpg");

            if (putanja != null) {

                ImageIcon slika = new ImageIcon(putanja);
                pozadina = slika.getImage();

            } else {
                System.out.println(
                    "Pozadinska slika nije pronađena!"
                );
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

                g2.drawImage(
                    pozadina,
                    0, 0,
                    getWidth(), getHeight(),
                    this
                );

                g2.dispose();

            } else {
                g.setColor(krem);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        }
    }

    // Pokretanje aplikacije
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Restoran restoran = new Restoran("Bistro Buba");

            GlavniProzor prozor = new GlavniProzor(restoran);

            prozor.setVisible(true);
        });
    }
}
