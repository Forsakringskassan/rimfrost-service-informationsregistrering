package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

@Value.Immutable
public interface CreateInkomstRequestDTO
{
   NyInkomstDTO nyInkomst();

   InformationsutbyteshandelseDTO informationsutbyteshandelse();
}
