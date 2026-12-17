package se.fk.github.rimfrost.informationsregistrering.logic.entity;

import org.immutables.value.Value;

import java.time.LocalDate;
import java.util.UUID;

@Value.Immutable
public interface PeriodiseringEntity
{
   UUID id();

   int version();

   LocalDate fromDate();

   LocalDate tomDate();

   double summaForPeriod();
}
