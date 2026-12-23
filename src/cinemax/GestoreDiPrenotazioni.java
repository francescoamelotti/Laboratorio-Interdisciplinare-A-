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

public class GestoreDiPrenotazioni {

    
}
public static void creaPrenotazione() {
        System.out.print("Inserisci il titolo del film: ");
        String titoloFilm = scanner.nextLine();
        System.out.print("Inserisci la data della proiezione (formato: YYYY-MM-DD): ");
        String dataProiezione = scanner.nextLine();
        System.out.print("Inserisci l'orario della proiezione (formato: HH:MM): ");
        String orarioProiezione = scanner.nextLine();
        System.out.print("Inserisci il numero di posti da prenotare: ");
        int numeroPosti = scanner.nextInt();

        System.out.println("Prenotazione effettuata con successo per il film '" + titoloFilm + "' il " + dataProiezione + " alle " + orarioProiezione + " per " + numeroPosti + " posti.");
    }

    public static String controllaDisponibilita(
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
