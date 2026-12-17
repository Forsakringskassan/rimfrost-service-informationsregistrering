package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

@Value.Immutable
public interface PatchPeriodiseringRequestDTO
{
   PeriodiseringPatchDTO periodiseringPatch();

   InformationsutbyteshandelseDTO informationsutbyteshandelse();
}
