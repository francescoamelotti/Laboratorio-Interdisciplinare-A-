package cinemax;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class Proiezione {
  private LocalDateTime dataOraProiezione;
  private String titolo;
  private String genere;
  private String regista;
  private int anno;
  private int durataMinuti;
  private int etaMinimaPubblico;
  private double costoBiglietto;

public Proiezione(LocalDateTime dataOraProiezione, String titolo, String genere, String regista, int anno, int durataMinuti, int etaMinimaPubblico, double costoBiglietto) {
        this.dataOraProiezione = dataOraProiezione;
        this.titolo = titolo;
        this.genere = genere;
        this.regista = regista;
        this.anno = anno;
        this.durataMinuti = durataMinuti;
        this.etaMinimaPubblico = etaMinimaPubblico;
        this.costoBiglietto = costoBiglietto;
    }

    public LocalDateTime getDataOraProiezione() { return dataOraProiezione; }
    public String getTitolo() { return titolo; }
    public String getGenere() { return genere; }
    public String getRegista() { return regista; }
    public int getAnno() { return anno; }
    public int getDurataMinuti() { return durataMinuti; }
    public int getEtaMinimaPubblico() { return etaMinimaPubblico; }
    public double getCostoBiglietto() { return costoBiglietto; }
}

public class GestoreDiProiezioni {

    public static void main(String[] args) {
        String percorsoFile = "proiezioni.csv"; 
        List<Proiezione> listaProiezioni = caricaProiezioniDaCSV(percorsoFile);
    }

    public static List<FilmProiezione> caricaProiezioniDaCSV(String filePercorso) {
        List<FilmProiezione> proiezioni = new ArrayList<>();
        String riga;
        String separatoreCsv = ","; 
        boolean primaRiga = true;   

        try (BufferedReader br = new BufferedReader(new FileReader(filePercorso))) {
            
            while ((riga = br.readLine()) != null) {
                if (primaRiga) {
                    primaRiga = false; 
                    continue;
                }

                String[] dati = riga.split("(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1); 

                if (dati.length == 8) {
                    try {
                        LocalDateTime dataOra = LocalDateTime.parse(pulisciStringa(dati[0]), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                        String titolo = pulisciStringa(dati[1]);
                        String genere = pulisciStringa(dati[2]);
                        String regista = pulisciStringa(dati[3]);
                        int anno = Integer.parseInt(pulisciStringa(dati[4]));
                        int durata = Integer.parseInt(pulisciStringa(dati[5]));
                        int etaMinima = Integer.parseInt(pulisciStringa(dati[6]));
                        double costo = Double.parseDouble(pulisciStringa(dati[7]));

                        proiezioni.add(new FilmProiezione(dataOra, titolo, genere, regista, anno, durata, etaMinima, costo));
                        
                        } catch (Exception e) 
      {
          System.err.println("Riga malformata saltata: " + riga);
      }
      
      } catch (IOException e) 
      {
            System.err.println("Errore critico di lettura file: " + e.getMessage());
      }

        return proiezioni;
}

public static void ScirviNuovaProiezioneSuCSV(String filePercorso, FilmProiezione nuovaProiezione) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePercorso, true))) {
            String rigaCsv = nuovaProiezione.getDataOra().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) + "," +
                             nuovaProiezione.getTitolo() + "," +
                             nuovaProiezione.getGenere() + "," +
                             nuovaProiezione.getRegista() + "," +
                             String.valueOf(nuovaProiezione.getAnno()) + "," +
                             String.valueOf(nuovaProiezione.getDurata()) + "," +
                             String.valueOf(nuovaProiezione.getEtaMinima()) + "," +
                             String.valueOf(nuovaProiezione.getCosto());
            bw.write(rigaCsv);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Errore critico di scrittura file proiezioni: " + e.getMessage());
        }
    }

    private static String pulisciStringa(String input) { // Rimuove eventuali spazi bianchi e virgolette
        if (input == null) return "";
        return input.trim().replace("\"", "");
    }
}

public static List<Proiezione> cercaProiezioni() {
        Scanner scanner = new Scanner(System.in);
        new ArrayList<RisultatoProiezioni>();
        
        System.out.println("Inserisci 1 per cercare per titolo. \nInserisci 2 per cercare per tipologia. \nInserisci 3 per cercare per intervallo di date. \nInserisci 4 per cercare per costo del biglietto. \nInserisci 5 per resettare la ricerca. \nInserisci 0 per terminare la ricerca: ");
        scelta = scanner.nextInt();
        do{
            switch (scelta) {
                case 1:
                    System.out.println("Inserisci il titolo del film da cercare: ");
                    String titolo = scanner.nextLine();

                    for(Proiezione proiezione : titolo) {
                        if (proiezione.getTitolo().toLowerCase().contains(titolo.toLowerCase())) {
                            RisultatoProiezioni.add(proiezione);
                        }
                    }
                    break;
                
                case 2:
                    System.out.println("Inserisci la tipologia del film da cercare: ");
                    String tipologia = scanner.nextLine();

                    for(Proiezione proiezione : tipologia) {
                        if (proiezione.getGenere().toLowerCase().equals(tipologia.toLowerCase())) {
                            RisultatoProiezioni.add(proiezione);
                        }
                    }
                    break;
                
                case 3:
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                        System.out.println("Inserisci la data di inizio (yyyy-MM-dd) o premi Invio per saltare: ");
                        String inputInizio = scanner.nextLine();
                        LocalDate dataInizio = null;
                        if (!inputInizio.isEmpty()) {
                        dataInizio = LocalDate.parse(inputInizio, formatter);
                        }

                        System.out.println("Inserisci la data di fine (yyyy-MM-dd) o premi Invio per saltare: ");
                        String inputFine = scanner.nextLine();
                        LocalDate dataFine = null;
                        if (!inputFine.isEmpty()) {
                            dataFine = LocalDate.parse(inputFine, formatter);
                        }

                        List<Proiezione> listaFiltrata = new ArrayList<>();

                        for (Proiezione proiezione : RisultatoProiezioni) {
        
                            LocalDate dataProiezione = proiezione.getDataOraProiezione().toLocalDate();
                            boolean ok = true;

                            if (dataInizio != null && dataProiezione.isBefore(dataInizio)) {
                                ok = false;
                            }
                            if (dataFine != null && dataProiezione.isAfter(dataFine)) {
                                ok = false;
                            }

                            if (ok) {
                                listaFiltrata.add(proiezione);
                            }
                        }
                    

                        RisultatoProiezioni = listaFiltrata;
                        break;
                        
                case 4:
                    GestoreDiProiezioni.cercaPerCostoBiglietto();
                    System.out.println("Inserisci il costo del biglietto: ");
                    double costoBiglietto = scanner.nextLine();

                    for(Proiezione proiezione : costoBiglietto) {
                        if (proiezione.getPrezzo == costoBiglietto)
                            RisultatoProiezioni.add(proiezione);
                    }
                    break;
                case 5:
                    RisultatoProiezioni.clear();    
                    break;
                case 0:
                    System.out.println("Ricerca terminata.");
                    break;
                default:
                    System.out.println("Scelta non valida. Inserire un altro numero.");
                    break;
            }
            
            if(RisultatoProiezioni.isEmpty()) {
                System.out.println("Nessuna proiezione trovata con i criteri di ricerca inseriti.");
            }
            else {
                System.out.println("Lista aggiornata delle proiezioni trovate:");
                for (Proiezione risultato : RisultatoProiezioni) {
                    System.out.println(risultato);
                }
            }

        }while()   
        public static visualizzaProiezioni(){
        System.out.println("Inserisci il titolo del film da cercare: ");
                    String titolo = scanner.nextLine();

        System.out.println("Il titolo di questo film e':  ", getTitolo);
        System.out.println("Il genere di questo film e':  ", getGenere);
        System.out.println("Il regista di questo film e':  ", getRegista);
        System.out.println("L'anno di uscita di questo film e':  ", getAnno);
        System.out.println("Il minutaggio di questa proiezione e':  ", getDurataMinuti);
        System.out.println("L'eta' minima consentita per la visione di questo film e':  ", getEtaMinimaPubblico);
        System.out.println("Il costo del biglietto di questo film e':  ", getCostoBiglietto);
       }
       public static  String gestionePrenotazioni(String titolo, List postiScelti<>){
        int conta=200;
        String risultato;
        boolean disponibili=true;
        for(int i = 0; i<20; i++){
           for(int j = 0; j<10 ; j++){
               if(dipolibili == true)
                  conta--;
           
           }
         }
        if(conta==0)
          String = 'I posti per la proiezione di questo film sono esauriti';
          return risultato;
               
        
      }
