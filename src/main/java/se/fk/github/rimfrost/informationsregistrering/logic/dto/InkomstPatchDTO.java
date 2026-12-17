package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import jakarta.annotation.Nullable;
import java.time.LocalDate;

@Value.Immutable
public interface InkomstPatchDTO
{
   @Nullable
   Double belopp();

   @Nullable
   LocalDate datum();

   @Nullable
   LocalDate fromDate();

   @Nullable
   LocalDate tomDate();

   @Nullable
   String beskrivning();
}
