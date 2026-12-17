package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import jakarta.annotation.Nullable;
import java.time.LocalDate;

@Value.Immutable
public interface PeriodiseringPatchDTO
{
   @Nullable
   LocalDate fromDate();

   @Nullable
   LocalDate tomDate();

   @Nullable
   Double summaForPeriod();
}
