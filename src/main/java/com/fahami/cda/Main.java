package com.fahami.cda;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
public class Main {
    public static void main(String[] args) {
/*
 * Exercice 1 – Découverte et opérations de base sur les dates (niveau simple)
Objectif : Comprendre les classes stanard des dates.
Énoncé :
    Utilise la classe java.util.Date et affiche la date du jour.
    Crée deux objets Date différents puis vérifie lequel est le plus récent.
    Affiche la date au format timestamp (nombre de millisecondes depuis le 1er janvier 1970).
    Transforme la date du jour en une chaîne de caractères formatée avec jour/mois/année.
 */
   
    
    try {
        // Afficher la date du jour
        Date today = new Date(); // API dépréciée depuis Java8+
        // IO.println(today);
        
        SimpleDateFormat format = new SimpleDateFormat("'Le' dd MMMM yyyy 'à' HH:mm:ss Z");
        IO.println(format.format(today));

        // Vérifier la date la plus récente (usage moderne avec le package java.time.*)
        LocalDateTime date1 = LocalDateTime.of(2025, 10, 03, 10,00,15);
            LocalDateTime date2 = LocalDateTime.of(2025, 05, 06, 14,00,15);
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            Timestamp timestamp = Timestamp.valueOf(date1);

            if(date2.isBefore(date1)){
                IO.println("Le " + formatter.format(date2) + " est avant le " + formatter.format(date1));
                IO.println("TimeStamp Unix depuis 1970 du " + formatter.format(date2) + ": " + timestamp.getTime());     
            }else {
                IO.println("Le " + formatter.format(date2) + " est après le " + formatter.format(date1));
                IO.println("TimeStamp Unix depuis 1970 du " + formatter.format(date1) + ": " + timestamp.getTime());     
            };

        
    }catch(DateTimeException e){
        // e.printStackTrace();
        IO.println("Erreur de parsing de la date: " + e.getMessage());
    }
    


}
}