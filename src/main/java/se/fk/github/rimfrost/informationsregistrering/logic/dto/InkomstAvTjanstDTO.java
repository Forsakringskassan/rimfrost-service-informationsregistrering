package se.fk.github.rimfrost.informationsregistrering.logic.dto;

import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
public non-sealed interface InkomstAvTjanstDTO extends InkomstDTO
{
   List<PeriodiseringDTO> periodiseringar();
}
