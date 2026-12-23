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

public class Prenotazione {
    private String codice;
    private String username;
    private String titolo;
    private LocalDateTime dataOra;
    private int numPosti;

    public Prenotazione(String codice, String username, String titolo, LocalDateTime dataOra, int numPosti) {
        this.codice = codice;
        this.username = username;
        this.titolo = titolo;
        this.dataOra = dataOra;
        this.numPosti = numPosti;
    }

    public String getCodice() { return codice; }
    public String getUsername() { return username; }
    public String getTitolo() { return titolo; }
    public LocalDateTime getDataOra() { return dataOra; }
    public int getNumPosti() { return numPosti; }

    @Override
    public String toString() {
        return "Codice: " + codice + " | " + titolo + " | " + dataOra + " | posti: " + numPosti;
    }
}

