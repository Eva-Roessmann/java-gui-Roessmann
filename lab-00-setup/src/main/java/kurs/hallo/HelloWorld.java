package kurs.hallo; // Gibt an, zu welchem Paket (Ordner) diese Datei gehört

import java.time.LocalDate; // Lädt die Werkzeuge für das aktuelle Datum aus Java

public class HelloWorld
{ // Beginnt die öffentliche Klasse "HelloWorld" (muss genau so heißen wie die Datei)
    
    public static void main(String[] args)
    { // Der Startpunkt des Programms: Hier fängt Java an auszuführen
        
        System.out.println("Name: Eva Rößmann"); // Gibt den Text "Name: Eva Rößmann" auf dem Bildschirm aus
        
        System.out.println("Datum: " + LocalDate.now()); // Holt das aktuelle Datum und druckt es hinter "Datum: " aus
        
    } // Hier endet die main-Methode
    
} // Hier endet die Klasse HelloWorld