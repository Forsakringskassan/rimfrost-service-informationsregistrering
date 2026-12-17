package se.fk.github.rimfrost.informationsregistrering.logic.entity;

import se.fk.github.rimfrost.informationsregistrering.logic.enums.InkomstTyp;

import java.time.LocalDate;
import java.util.UUID;

public interface InkomstEntity
{
   UUID id();

   InkomstTyp typ();

   int version();

   double belopp();

   LocalDate datum();

   LocalDate fromDate();

   LocalDate tomDate();

   String beskrivning();
}
