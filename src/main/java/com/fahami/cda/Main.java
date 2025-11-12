package com.fahami.cda;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.UnsupportedTemporalTypeException;

public class Main {
    public static void main(String[] args) {
        /*
         * Exercice 2 – Utilisation de l’API Date & Time Java 8 (niveau intermédiaire)
            Objectif : Manipuler les classes modernes des dates/temps (LocalDate, LocalDateTime, ZoneId, Instant).
            Énoncé :
                Affiche la date actuelle avec LocalDate.
                Ajoute 10 jours à la date courante. Affiche la nouvelle date.
                Affiche l’heure actuelle avec LocalDateTime.
                Crée une date d’anniversaire (au choix) et calcule le nombre de jours qu’il reste avant cette date.
                Affiche la date et l’heure selon le fuseau horaire de Paris (ZoneId.of("Europe/Paris")).
         */

         try {
            // Déclaration des variables de date
            LocalDate today = LocalDate.now(); // date du jour
            LocalDate inTenDays = today.plusDays(10l);
            LocalDateTime thisMoment = LocalDateTime.now();
            LocalDate birthDate = LocalDate.of(1991, 11, 13);
            
            // Déclaration des variables de configuration du fuseau horaire de Paris
            ZoneId zoneParis = ZoneId.of("Europe/Paris");
            ZonedDateTime zonedDateTimeParis = ZonedDateTime.of(thisMoment, zoneParis);

            // Création des formatteur pour l'affichage des dates
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            DateTimeFormatter formatterMoment = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

            IO.println("Date de départ : " + formatter.format(today)); // affichage stringifié utilisant la méthode native toString()
            IO.println("Date formatée après ajout de 10 jours : " + formatter.format(inTenDays));
            IO.println("Date et heure de ce moment : " + formatterMoment.format(thisMoment));

            IO.println("Nombre de jour(s) restant(s) pour fêter l'anniversaire : " +getRemainingDaysAnniversary(birthDate) + " jour(s)");
         }catch (UnsupportedTemporalTypeException e){
            // e.printStackTrace(); // afficher dans la stack trace
            IO.println("Erreur : " + e.getMessage());
         }
    }

  public static long getRemainingDaysAnniversary(LocalDate birthDate) {
    LocalDate today = LocalDate.now();
    // Anniversaire pour l'année en cours
    LocalDate thisYearBirthday = birthDate.withYear(today.getYear());
    LocalDate target;
    
    if (!thisYearBirthday.isBefore(today)) {
            
        // Anniversaire à venir ou aujourd'hui dans l'année en cours
        target = thisYearBirthday;
        
    } else {
            // Anniversaire passé cette année, prendre l'année suivante
        target = birthDate.withYear(today.getYear() + 1);
    }

    return ChronoUnit.DAYS.between(today, target);
    }
}