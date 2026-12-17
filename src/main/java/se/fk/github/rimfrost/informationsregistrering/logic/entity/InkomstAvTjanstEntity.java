package se.fk.github.rimfrost.informationsregistrering.logic.entity;

import org.immutables.value.Value;

import java.util.List;

@Value.Immutable
public interface InkomstAvTjanstEntity extends InkomstEntity
{
   List<PeriodiseringEntity> periodiseringar();
}
