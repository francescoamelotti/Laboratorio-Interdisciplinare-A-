package cinemax;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class CineMax {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Benvenuto al Cinemax!\nPremere 1 per accedere al proprio account,\nPremere 2 per registrarsi,\nPremere 3 per accedere come ospite,\nPremere 0 per uscire: ");
        int scelta = scanner.nextInt();

        do {
            switch (scelta) {
                case 1:
                    GestoreDiUtenti.gestisciLogin(); 

                    System.out.println("Accesso effettuato con successo. Benvenuto!\nRuolo: " + GestoreDiUtenti.getRuolo() + "\nPremere 1 per cercare proiezioni. \nPremere 2 per visualizzare i dettagli delle proiezioni. \n");
                    int scelta = 0;
                    if (GestoreDiUtenti.getRuolo().equals("cliente")) {
                        System.out.println("Premere 3 per inserire una prenotazione. \nPremere 4 per visualizzare le prenotazioni. \nPremere 5 per modificare una prenotazione. \nPremere 6 per cancellare una prenotazione. \nPremere 0 per effettuare il logout: ");

                        scelta = scanner.nextInt();
                        do {
                            switch (scelta) {
                                case 1:
                                    GestoreDiProiezioni.cercaProiezioni();
                                    break;
                                case 2:
                                    GestoreDiProiezioni.visualizzaDettagliProiezioni();
                                break;
                                case 3:
                                    GestoreDiPrenotazioni.creaPrenotazione();
                                    break;
                                case 4:
                                    GestoreDiPrenotazioni.visualizzaPrenotazioni();
                                    break;
                                case 5:
                                    GestoreDiPrenotazioni.modificaPrenotazione();
                                    break;
                                case 6:
                                    GestoreDiPrenotazioni.cancellaPrenotazione();
                                    break;
                                case 0:
                                    System.out.println("Logout eseguito con successo.");
                                    break;
                                default:
                                    System.out.println("Scelta non valida. Inserire un altro numero.");
                                    break;
                            }
                        } while (scelta != 0);
                        break;
                    
                        else if (gestoreDiUtenti.getRuolo().equals("proiezionista"))
                        {
                            system.out.println("Premere 3 per inserire un film. \nPremere 4 per modificare la data di una proiezione. \nPremere 5 per cancellare una proiezione. \nPremere 0 per effettuare il logout: ");
                            scelta = scanner.nextInt();
                            do {
                                
                                switch (scelta) {
                                case 1:
                                    GestoreDiProiezioni.cercaProiezioni();
                                    break;
                                case 2:
                                    GestoreDiProiezioni.visualizzaDettagliProiezioni();
                                    break;
                                case 3:
                                    GestoreDiProiezioni.inserisciFilm();
                                    break;
                                case 4:
                                    GestoreDiProiezioni.modificaDataProiezione();
                                    break;
                                case 5:
                                    GestoreDiProiezioni.cancellaProiezione();
                                    break;
                                case 0:
                                    System.out.println("Logout eseguito con successo.");
                                    break;
                                default:
                                    System.out.println("Scelta non valida. Inserire un altro numero.");
                                    break;
                            } while (scelta != 0);

                        }

                        else 
                        {
                            system.out.println("Premere 3 per visualizzare le prenotazioni della data odierna. \nPremere 4 per cercare una prenotazione. \nPremere 0 per effettuare il logout");
                            scelta = scanner.nextInt();
                            do switch (scelta) {
                                case 1:
                                    GestoreDiProiezioni.cercaProiezioni();
                                    break;
                                case 2:
                                    GestoreDiProiezioni.visualizzaDettagliProiezioni();
                                    break;
                                case 3:
                                    GestoreDiPrenotazioni.visualizzaPrenotazioniOggi();
                                    break;
                                case 4:
                                    GestoreDiPrenotazioni.cercaPrenotazione();
                                    break;
                                case 0:
                                    System.out.println("Logout eseguito con successo.");
                                    break;
                                default:
                                    System.out.println("Scelta non valida. Inserire un altro numero.");
                                    break;
                            } while (scelta != 0);

                        }
                case 2:
                    GestoreDiUtenti.gestisciRegistrazione();
                    break;
                case 3:
                    System.out.println("Accesso come ospite. Alcune funzionalità potrebbero essere limitate. \nPremere 1 per cercare proiezioni. \nPremere 2 per visualizzare i dettagli delle proiezioni. \nPremere 3 per registrarsi. \nPremere 0 per tornare al menu principale: ");
                    scelta = scanner.nextInt();
                    do {
                        switch (scelta) {
                            case 1:
                                GestoreDiProiezioni.cercaProiezioni();
                                break;
                            case 2:
                                GestoreDiProiezioni.visualizzaDettagliProiezioni();
                                break;
                            case 3:
                                GestoreDiUtenti.gestisciRegistrazione();
                                break;
                            case 0:
                                System.out.println("Ritorno al menu principale.");
                                break;
                            default:
                                System.out.println("Scelta non valida. Inserire un altro numero.");
                                break;
                        }
                    } while (scelta != 0);

                break;
            case 0:
                System.out.println("Uscita dal programma.");
                break;
            default:
                System.out.println("Scelta non valida. Inserire un altro numero.");
                break;
        } while (scelta != 0);

        scanner.close();


    }

    

