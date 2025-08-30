/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.corsojava.Esercizi.GestionaleStudenti;

import java.util.Scanner;

/**
 *
 * @author david
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner scanner = new Scanner(System.in);

        //Creo array di Studente
        Studente[] studenti = new Studente[3];

        //Aggiungo elementi nell'array
        studenti[0] = new Studente("Davide", "Gatta", 22, "032604");
        studenti[1] = new Studente("Carlo", "Rosso", 17, "89011");
        studenti[2] = new Studente("Ernesto", "Verde", 25, "77895");

        for (int i = 0; i < studenti.length; i++) {
            System.out.println(studenti[i].toString());
        }

        System.out.println("Desideri cercare la matricola nell'array?\n");

        System.out.println("yes: per cercare la matricola");
        System.out.println("no: per non cercare la matricola");

        String scelta = scanner.nextLine();

        switch (scelta) {
            case "yes":
                System.out.println("Inserisci la matricola");
                String cercaMatricola = "032604";
                boolean trovato = false;

                for (int i = 0; i < studenti.length; i++) {
                    if (studenti[i].getMatricola().equals(cercaMatricola)) {
                        trovato = true;
                        System.out.println("Matricola trovata: " + studenti[i].getNome() + studenti[i].getCognome() + studenti[i].getMatricola());
                        break;
                    }
                    if (!trovato) {
                        System.out.println("Studente non trovato");
                    }
                }
                break;
            case "no":
                System.err.println("STOP!");
                break;
            default:
                System.out.println("opzione non disponibile");
        }

    }

}
