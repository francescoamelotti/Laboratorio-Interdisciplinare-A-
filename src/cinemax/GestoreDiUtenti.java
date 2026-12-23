package cinemax;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class GestoreDiUtenti {

    public static List<Utente> caricaUtentiDaCSV(String filePercorso) {
        List<Utente> utenti = new ArrayList<>();
        String riga;
        boolean primaRiga = true;

        try (BufferedReader br = new BufferedReader(new FileReader(filePercorso))) {

            while ((riga = br.readLine()) != null) {
                
                if (primaRiga) {
                    primaRiga = false;
                    continue;
                }

                if (riga.trim().isEmpty()) {
                    continue;
                }

                String[] dati = riga.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1); // Split CSV, considerando le virgolette e mantenendo i campi vuoti

                if (dati.length == 7) {
                    try {
                        String nome = pulisciStringa(dati[0]);
                        String cognome = pulisciStringa(dati[1]);
                        String username = pulisciStringa(dati[2]);
                        String password = pulisciStringa(dati[3]);
                        String dataStringa = pulisciStringa(dati[4]);
                        String dataNascita = null;
                        if (!dataStringa.isEmpty()) {
                            dataNascita = dataStringa; 
                        }
                        String domicilio = pulisciStringa(dati[5]);
                        String ruolo = pulisciStringa(dati[6]);

                        utenti.add(new Utente(nome, cognome, username, password, dataNascita, domicilio, ruolo));

                    } catch (Exception e) {
                        System.err.println("Riga utente malformata saltata: " + riga);
                    }
                } else {
                    System.err.println("Numero di campi errato nella riga: " + riga);
                }
            }

        } catch (IOException e) {
            System.err.println("Errore critico di lettura file utenti: " + e.getMessage());
        }

        return utenti;
    }

    
    public static void salvaNuovoUtenteSuCSV(String filePercorso, Utente nuovoUtente) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePercorso, true))) {
            String dataStr = (nuovoUtente.getDataNascita() != null) ? nuovoUtente.getDataNascita() : "";

            String rigaCsv = nuovoUtente.getNome() + "," +
                             nuovoUtente.getCognome() + "," +
                             nuovoUtente.getUsername() + "," +
                             nuovoUtente.getPassword() + "," +
                             dataStr + "," +
                             nuovoUtente.getDomicilio() + "," +
                             nuovoUtente.getRuolo();
                bw.write(rigaCsv);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Errore critico di scrittura file utenti: " + e.getMessage());
        }
    }

    private static String pulisciStringa(String input) { // Rimuove eventuali spazi bianchi e virgolette
        if (input == null) return "";
        return input.trim().replace("\"", "");
    }

    public static Utente gestisciLogin(Scanner scanner) {
    System.out.print("Inserisci username: ");
    String username = scanner.nextLine().trim();
    System.out.print("Inserisci password: ");
    String password = scanner.nextLine().trim();

    List<Utente> utenti = caricaUtentiDaCSV("data/utenti.csv");

    for (Utente utente : utenti) {
        if (utente.getUsername().equals(username) && utente.getPassword().equals(password)) {
            System.out.println("Login riuscito!\nBenvenuto, " + utente.getNome()
                    + " " + utente.getCognome() + ".");
            return utente;
        }
    }

    System.out.println("Username o password errati.");
    return null;
    }
}
