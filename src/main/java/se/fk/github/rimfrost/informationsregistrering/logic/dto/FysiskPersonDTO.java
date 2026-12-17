package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
public interface FysiskPersonDTO
{
   String pnr();

   String fornamn();

   String efternamn();

   String kon();

   List<InkomstDTO> inkomster();
}
