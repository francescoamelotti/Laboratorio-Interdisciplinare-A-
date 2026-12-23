package cinemax;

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

        // Logica per salvare la prenotazione nel sistema
        System.out.println("Prenotazione effettuata con successo per il film '" + titoloFilm + "' il " + dataProiezione + " alle " + orarioProiezione + " per " + numeroPosti + " posti.");
    }
