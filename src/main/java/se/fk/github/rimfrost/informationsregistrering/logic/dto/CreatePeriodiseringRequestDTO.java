package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

@Value.Immutable
public interface CreatePeriodiseringRequestDTO
{
   NyPeriodiseringDTO periodisering();

   InformationsutbyteshandelseDTO informationsutbyteshandelse();
}
