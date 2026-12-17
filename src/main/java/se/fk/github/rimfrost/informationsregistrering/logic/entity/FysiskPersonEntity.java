package se.fk.github.rimfrost.informationsregistrering.logic.entity;

import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
public interface FysiskPersonEntity
{
   String pnr();

   String fornamn();

   String efternamn();

   String kon();

   List<InkomstEntity> inkomster();
}
