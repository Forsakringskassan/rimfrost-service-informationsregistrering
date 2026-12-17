package se.fk.github.rimfrost.informationsregistrering.logic.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.FysiskPersonDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableFysiskPersonDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableIndividDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableInkomstAvKapitalDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableInkomstAvNaringsverksamhetDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableInkomstAvTjanstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutablePeriodiseringDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.IndividDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstAvKapitalDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstAvNaringsverksamhetDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstAvTjanstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PeriodiseringDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.FysiskPersonEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.IndividEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstAvKapitalEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstAvNaringsverksamhetEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstAvTjanstEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.PeriodiseringEntity;

@ApplicationScoped
public class LogicMapper
{
   public IndividDTO toIndividDTO(IndividEntity individEntity)
   {
      return ImmutableIndividDTO.builder().id(individEntity.id()).fysiskPerson(toFysiskPersonDTO(individEntity.fysiskPerson()))
            .build();
   }

   public InkomstDTO toInkomstDTO(InkomstEntity inkomstEntity)
   {
      return switch(inkomstEntity){case InkomstAvKapitalEntity i->toInkomstAvKapitalDTO(i);case InkomstAvNaringsverksamhetEntity i->toInkomstAvNaringsverksamhetDTO(i);case InkomstAvTjanstEntity i->toInkomstAvTjanstDTO(i);default->throw new IllegalStateException("Unsupported inkomst type: "+inkomstEntity.getClass().getCanonicalName());};
   }

   public PeriodiseringDTO toPeriodiseringDTO(PeriodiseringEntity periodiseringEntity)
   {
      return ImmutablePeriodiseringDTO.builder().id(periodiseringEntity.id()).version(periodiseringEntity.version())
            .fromDate(periodiseringEntity.fromDate()).tomDate(periodiseringEntity.tomDate())
            .summaForPeriod(periodiseringEntity.summaForPeriod()).build();
   }

   private FysiskPersonDTO toFysiskPersonDTO(FysiskPersonEntity fysiskPersonEntity)
   {
      return ImmutableFysiskPersonDTO.builder().pnr(fysiskPersonEntity.pnr()).fornamn(fysiskPersonEntity.fornamn())
            .efternamn(fysiskPersonEntity.efternamn()).kon(fysiskPersonEntity.kon())
            .inkomster(fysiskPersonEntity.inkomster().stream().map(this::toInkomstDTO).toList()).build();
   }

   private InkomstAvKapitalDTO toInkomstAvKapitalDTO(InkomstAvKapitalEntity inkomstAvKapitalEntity)
   {
      return ImmutableInkomstAvKapitalDTO.builder().id(inkomstAvKapitalEntity.id()).version(inkomstAvKapitalEntity.version())
            .fromDate(inkomstAvKapitalEntity.fromDate()).tomDate(inkomstAvKapitalEntity.tomDate())
            .typ(inkomstAvKapitalEntity.typ()).datum(inkomstAvKapitalEntity.datum()).belopp(inkomstAvKapitalEntity.belopp())
            .beskrivning(inkomstAvKapitalEntity.beskrivning()).build();
   }

   private InkomstAvNaringsverksamhetDTO toInkomstAvNaringsverksamhetDTO(
         InkomstAvNaringsverksamhetEntity inkomstAvNaringsverksamhetEntity)
   {
      return ImmutableInkomstAvNaringsverksamhetDTO.builder().id(inkomstAvNaringsverksamhetEntity.id())
            .version(inkomstAvNaringsverksamhetEntity.version()).typ(inkomstAvNaringsverksamhetEntity.typ())
            .fromDate(inkomstAvNaringsverksamhetEntity.fromDate()).tomDate(inkomstAvNaringsverksamhetEntity.tomDate())
            .datum(inkomstAvNaringsverksamhetEntity.datum()).belopp(inkomstAvNaringsverksamhetEntity.belopp())
            .beskrivning(inkomstAvNaringsverksamhetEntity.beskrivning()).build();
   }

   private InkomstAvTjanstDTO toInkomstAvTjanstDTO(InkomstAvTjanstEntity inkomstAvTjanstEntity)
   {
      return ImmutableInkomstAvTjanstDTO.builder().id(inkomstAvTjanstEntity.id()).version(inkomstAvTjanstEntity.version())
            .typ(inkomstAvTjanstEntity.typ()).fromDate(inkomstAvTjanstEntity.fromDate()).tomDate(inkomstAvTjanstEntity.tomDate())
            .datum(inkomstAvTjanstEntity.datum()).belopp(inkomstAvTjanstEntity.belopp())
            .beskrivning(inkomstAvTjanstEntity.beskrivning())
            .periodiseringar(inkomstAvTjanstEntity.periodiseringar().stream().map(this::toPeriodiseringDTO).toList()).build();
   }
}
