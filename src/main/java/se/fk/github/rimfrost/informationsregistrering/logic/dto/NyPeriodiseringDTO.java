package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import java.time.LocalDate;

@Value.Immutable
public interface NyPeriodiseringDTO
{
   LocalDate fromDate();

   LocalDate tomDate();

   Double summaForPeriod();
}
