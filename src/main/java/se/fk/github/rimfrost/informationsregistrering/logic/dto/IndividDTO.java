package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import java.util.UUID;

@Value.Immutable
public interface IndividDTO
{
   UUID id();

   FysiskPersonDTO fysiskPerson();
}
