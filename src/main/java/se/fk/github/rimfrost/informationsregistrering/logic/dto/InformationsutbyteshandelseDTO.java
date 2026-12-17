package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import java.time.OffsetDateTime;
import java.util.UUID;

@Value.Immutable
public interface InformationsutbyteshandelseDTO
{
   UUID id();

   OffsetDateTime handelsedatum();

   UUID handelsestatus();

   UUID mottagare();

   UUID externreferensId();

   UUID uppgiftslamnandeTypId();

   UUID kanaltypId();

   String orsak();
}
