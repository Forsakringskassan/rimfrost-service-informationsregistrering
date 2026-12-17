package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import se.fk.github.rimfrost.informationsregistrering.logic.enums.InkomstTyp;

import java.time.LocalDate;
import java.util.UUID;

public sealed

interface InkomstDTO
permits InkomstAvKapitalDTO, InkomstAvNaringsverksamhetDTO, InkomstAvTjanstDTO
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
