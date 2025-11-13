package com.fahami.cda;


import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.zone.ZoneRulesException;

public class Main {
    public static void main(String[] args) {
        try {
            // Création des objets date
            LocalDate date1 = LocalDate.of(2023, 10, 23);
            LocalDate date2 = LocalDate.of(2025, 05, 10);

            LocalDateTime date3 = LocalDateTime.now();
            LocalDateTime date4 = LocalDateTime.of(2025, 11, 30, 23, 55, 23);

            // Création d'une période de différence entre date1 et date2
            Period diffPeriod = Period.between(date1, date2); // Periode fonctionne uniquement avec les LocalDate
            IO.println("Différence : " + diffPeriod.getYears() + " année " + diffPeriod.getMonths() + " mois et " + diffPeriod.getDays() + " jours ");
            
            // Calcul de la durée entre deux instants précis
            Duration diffDuration = Duration.between(date3, date4);
            IO.println("Différence : " + diffDuration.toMinutes() + " minutes et " + diffDuration.toSecondsPart() + " secondes" );
        
            // Formatage de date
            ZoneId zoneParis = ZoneId.of("Europe/Paris");
            ZonedDateTime zonedDateTimeParis = ZonedDateTime.of(date4, zoneParis);

            DateTimeFormatter formatter = DateTimeFormatter.ISO_ZONED_DATE_TIME;
            IO.println("Date formatée : " + formatter.format(zonedDateTimeParis));  
        } catch(ZoneRulesException e){
            // e.printStackTrace();
            IO.println("Erreur : Valeur de fuseau horaire invalide");
        }catch (DateTimeException e) {
            // e.printStackTrace();
            IO.println("Erreur : valeur invalide sur la date");
        }
       
    }
}