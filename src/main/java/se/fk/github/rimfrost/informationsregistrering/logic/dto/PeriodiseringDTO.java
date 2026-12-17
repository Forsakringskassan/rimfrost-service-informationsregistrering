package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import java.time.LocalDate;
import java.util.UUID;

@Value.Immutable
public interface PeriodiseringDTO
{
   UUID id();

   int version();

   LocalDate fromDate();

   LocalDate tomDate();

   double summaForPeriod();
}
