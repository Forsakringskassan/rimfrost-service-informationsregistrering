package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import se.fk.github.rimfrost.informationsregistrering.logic.enums.InkomstTyp;

import java.time.LocalDate;

public sealed

interface NyInkomstDTO
permits NyInkomstAvKapitalDTO, NyInkomstAvNaringsverksamhetDTO, NyInkomstAvTjanstDTO
{

   InkomstTyp typ();

   LocalDate fromDate();

   LocalDate tomDate();

   LocalDate datum();

   double belopp();

   String beskrivning();
}
