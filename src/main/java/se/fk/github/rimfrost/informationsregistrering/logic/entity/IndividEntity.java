package se.fk.github.rimfrost.informationsregistrering.logic.entity;

import org.immutables.value.Value;

import java.util.UUID;

@Value.Immutable
public interface IndividEntity
{
   UUID id();

   FysiskPersonEntity fysiskPerson();
}
