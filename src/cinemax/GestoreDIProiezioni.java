package cinemax;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class GestoreDiProiezioni {

    public static void main(String[] args) {

        String percorsoFile = "proiezioni.csv";

        List<Proiezione> listaProiezioni =
                caricaProiezioniDaCSV(percorsoFile);

        cercaProiezioni(listaProiezioni);
    }


    // CARICAMENTO DELLE PROIEZIONI DAL CSV

    public static List<Proiezione> caricaProiezioniDaCSV(
            String filePercorso) {

        List<Proiezione> proiezioni = new ArrayList<>();

        String riga;
        boolean primaRiga = true;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        try (BufferedReader br =
                     new BufferedReader(new FileReader(filePercorso))) {

            while ((riga = br.readLine()) != null) {

                if (primaRiga) {
                    primaRiga = false;
                    continue;
                }

                String[] dati = riga.split(",", -1);

                if (dati.length == 8) {

                    try {

                        LocalDateTime dataOra = LocalDateTime.parse(
                                pulisciStringa(dati[0]), formatter);

                        String titolo = pulisciStringa(dati[1]);
                        String genere = pulisciStringa(dati[2]);
                        String regista = pulisciStringa(dati[3]);

                        int anno = Integer.parseInt(
                                pulisciStringa(dati[4]));

                        int durata = Integer.parseInt(
                                pulisciStringa(dati[5]));

                        int etaMinima = Integer.parseInt(
                                pulisciStringa(dati[6]));

                        double costo = Double.parseDouble(
                                pulisciStringa(dati[7]));

                        Proiezione nuovaProiezione = new Proiezione(
                                dataOra, titolo, genere, regista,
                                anno, durata, etaMinima, costo);

                        proiezioni.add(nuovaProiezione);

                    } catch (Exception e) {

                        System.err.println(
                                "Riga malformata saltata: " + riga);
                    }

                } else {

                    System.err.println(
                            "Numero di campi errato: " + riga);
                }
            }

        } catch (IOException e) {

            System.err.println(
                    "Errore di lettura file: " + e.getMessage());
        }

        return proiezioni;
    }

    public static void scriviNuovaProiezioneSuCSV(
            String filePercorso, Proiezione nuovaProiezione) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(filePercorso, true))) {

            String rigaCsv =
                    nuovaProiezione.getDataOraProiezione()
                            .format(formatter) + "," +
                    nuovaProiezione.getTitolo() + "," +
                    nuovaProiezione.getGenere() + "," +
                    nuovaProiezione.getRegista() + "," +
                    nuovaProiezione.getAnno() + "," +
                    nuovaProiezione.getDurataMinuti() + "," +
                    nuovaProiezione.getEtaMinimaPubblico() + "," +
                    nuovaProiezione.getCostoBiglietto();

            bw.write(rigaCsv);
            bw.newLine();

        } catch (IOException e) {

            System.err.println(
                    "Errore di scrittura file: " + e.getMessage());
        }
    }

    private static String pulisciStringa(String input) {

        if (input == null) {
            return "";
        }

        return input.trim().replace("\"", "");
    }

    public static List<Proiezione> cercaProiezioni(
            List<Proiezione> listaProiezioni) {

        Scanner scanner = new Scanner(System.in);

        List<Proiezione> risultatoProiezioni =
                new ArrayList<>(listaProiezioni);

        int scelta;

        do {

            System.out.println("\nMENU RICERCA");
            System.out.println("1 - Cerca per titolo");
            System.out.println("2 - Cerca per tipologia");
            System.out.println("3 - Cerca per intervallo di date");
            System.out.println("4 - Cerca per costo del biglietto");
            System.out.println("5 - Resetta la ricerca");
            System.out.println("0 - Termina la ricerca");

            System.out.print("Inserisci la scelta: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Inserire un numero valido.");
                scanner.nextLine();
                scelta = -1;
                continue;
            }

            scelta = scanner.nextInt();
            scanner.nextLine();

            List<Proiezione> listaFiltrata = new ArrayList<>();

            switch (scelta) {

                case 1:

                    System.out.println(
                            "Inserisci il titolo del film:");

                    String titolo = scanner.nextLine();

                    for (Proiezione proiezione : risultatoProiezioni) {

                        if (proiezione.getTitolo().toLowerCase()
                                .contains(titolo.toLowerCase())) {

                            listaFiltrata.add(proiezione);
                        }
                    }

                    risultatoProiezioni = listaFiltrata;

                    break;

                case 2:

                    System.out.println(
                            "Inserisci la tipologia del film:");

                    String tipologia = scanner.nextLine();

                    for (Proiezione proiezione : risultatoProiezioni) {

                        if (proiezione.getGenere()
                                .equalsIgnoreCase(tipologia)) {

                            listaFiltrata.add(proiezione);
                        }
                    }

                    risultatoProiezioni = listaFiltrata;

                    break;

                case 3:

                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("yyyy-MM-dd");

                    try {

                        System.out.println(
                                "Inserisci la data di inizio "
                                + "(yyyy-MM-dd) o premi Invio:");

                        String inputInizio = scanner.nextLine();

                        LocalDate dataInizio = null;

                        if (!inputInizio.isEmpty()) {

                            dataInizio = LocalDate.parse(
                                    inputInizio, formatter);
                        }

                        System.out.println(
                                "Inserisci la data di fine "
                                + "(yyyy-MM-dd) o premi Invio:");

                        String inputFine = scanner.nextLine();

                        LocalDate dataFine = null;

                        if (!inputFine.isEmpty()) {

                            dataFine = LocalDate.parse(
                                    inputFine, formatter);
                        }

                        if (dataInizio != null && dataFine != null
                                && dataInizio.isAfter(dataFine)) {

                            System.out.println(
                                    "Intervallo di date non valido.");

                            break;
                        }

                        for (Proiezione proiezione
                                : risultatoProiezioni) {

                            LocalDate dataProiezione =
                                    proiezione.getDataOraProiezione()
                                            .toLocalDate();

                            boolean ok = true;

                            if (dataInizio != null &&
                                    dataProiezione.isBefore(dataInizio)) {

                                ok = false;
                            }

                            if (dataFine != null &&
                                    dataProiezione.isAfter(dataFine)) {

                                ok = false;
                            }

                            if (ok) {
                                listaFiltrata.add(proiezione);
                            }
                        }

                        risultatoProiezioni = listaFiltrata;

                    } catch (DateTimeParseException e) {

                        System.out.println("Formato della data errato.");
                    }

                    break;

                case 4:

                    System.out.println(
                            "Inserisci il costo del biglietto:");

                    if (!scanner.hasNextDouble()) {

                        System.out.println("Costo non valido.");
                        scanner.nextLine();
                        break;
                    }

                    double costoBiglietto = scanner.nextDouble();
                    scanner.nextLine();

                    for (Proiezione proiezione : risultatoProiezioni) {

                        if (proiezione.getCostoBiglietto()
                                == costoBiglietto) {

                            listaFiltrata.add(proiezione);
                        }
                    }

                    risultatoProiezioni = listaFiltrata;

                    break;

                case 5:

                    risultatoProiezioni =
                            new ArrayList<>(listaProiezioni);

                    System.out.println("Ricerca resettata.");

                    break;

                case 0:

                    System.out.println("Ricerca terminata.");

                    break;


                default:

                    System.out.println("Scelta non valida.");

                    break;
            }

            if (scelta != 0) {

                if (risultatoProiezioni.isEmpty()) {

                    System.out.println(
                            "Nessuna proiezione trovata.");

                } else {

                    System.out.println(
                            "\nLista delle proiezioni trovate:");

                    for (Proiezione risultatop : risultatoProiezioni) {

                        visualizzaProiezioni(risultatop);
                    }
                }
            }

        } while (scelta != 0);

        scanner.close();

        return risultatoProiezioni;
    }


    public static void visualizzaProiezioni(Proiezione proiezione) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("------------------------------");

        System.out.println("Titolo: "
                + proiezione.getTitolo());

        System.out.println("Genere: "
                + proiezione.getGenere());

        System.out.println("Regista: "
                + proiezione.getRegista());

        System.out.println("Anno di uscita: "
                + proiezione.getAnno());

        System.out.println("Durata: "
                + proiezione.getDurataMinuti() + " minuti");

        System.out.println("Eta minima: "
                + proiezione.getEtaMinimaPubblico());

        System.out.println("Costo del biglietto: "
                + proiezione.getCostoBiglietto() + " euro");

        System.out.println("Data e ora: "
                + proiezione.getDataOraProiezione()
                        .format(formatter));

        System.out.println("------------------------------");
    }


    public static String gestionePrenotazioni(
            String titolo, List<Integer> postiScelti) {

        int conta = 200 - postiScelti.size();

        String risultato ;

        if (conta <= 0) {

            risultato = "I posti per il film " + titolo + " sono esauriti.";

        } 
        else {
              risultato = "Posti disponibili per il film " + titolo + ": " + conta;
        }

        return risultato;
    }

}