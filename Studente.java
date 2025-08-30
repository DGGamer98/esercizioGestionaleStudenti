/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.corsojava.Esercizi.GestionaleStudenti;

/**
 *
 * @author david
 */
public class Studente {

    private String nome;
    private String cognome;
    private int eta;
    private String matricola;

    public Studente(String nome, String cognome, int eta, String matricola) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
        this.matricola = matricola;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public String getMatricola() {
        return matricola;
    }

    public void setMatricola(String matricola) {
        this.matricola = matricola;
    }

    @Override
    public String toString() {
        return "Dati dello studente [" + " Nome " + nome + " Cognome " + cognome + " eta " + eta + " matricola " + matricola + "]";
    }

    //Confronto studenti in base alla matricola
    //TO-DO: Da controllare il metodo equals "java.lang.ClassCastException"
    @Override
    public boolean equals(Object obj) { // 🔹 Caso 1: se il riferimento è lo stesso, sono sicuramente uguali 
        if (this == obj) {
            return true;
        } // 🔹 Caso 2: se obj NON è un'istanza di Studente → non ha senso confrontarli 
        if (!(obj instanceof Studente)) {
            return false;
        } // 🔹 Caso 3: faccio il cast (da Object a Studente) perché so che obj è uno Studente 
        Studente studente = (Studente) obj;
         // 🔹 Caso 4: confronto le matricole (criterio scelto per stabilire uguaglianza) 
        if (matricola.equals(studente.getMatricola())) {
            return true;
        } else {
            return false;
        }
    }

    public void controlloEta() {
        if (eta <= 17) {
            System.out.println("Lo studente è minorenne");
        } else {
            System.out.println("Lo studente è maggiorene");
        }
    }

}
