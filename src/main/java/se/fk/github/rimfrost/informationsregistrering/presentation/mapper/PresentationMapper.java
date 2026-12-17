package se.fk.github.rimfrost.informationsregistrering.presentation.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.CreateInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.CreatePeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableCreatePeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableCreateInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.FysiskPersonDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableInformationsutbyteshandelseDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableNyPeriodiseringDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutablePeriodiseringPatchDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.IndividDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InformationsutbyteshandelseDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstAvKapitalDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstAvNaringsverksamhetDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstAvTjanstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstPatchDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableInkomstPatchDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.NyInkomstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableNyInkomstAvKapitalDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableNyInkomstAvNaringsverksamhetDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutableNyInkomstAvTjanstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.NyPeriodiseringDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PatchInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutablePatchInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PatchPeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.ImmutablePatchPeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PeriodiseringDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PeriodiseringPatchDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.enums.InkomstTyp;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.FysiskPerson;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.Individ;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.Informationsutbyteshandelse;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.Inkomst;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.InkomstAvKapital;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.InkomstAvNaringsverksamhet;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.InkomstAvTjanst;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.InkomstPatch;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.NyInkomst;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.NyInkomstAvKapital;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.NyInkomstAvNaringsverksamhet;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.NyInkomstAvTjanst;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.NyPeriodisering;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PatchInkomstRequest;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PatchPeriodiseringRequest;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.Periodisering;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PeriodiseringPatch;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PostInkomstRequest;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PostPeriodiseringRequest;

@ApplicationScoped
public class PresentationMapper
{
   public Individ toIndivid(IndividDTO individDTO)
   {
      var individ = new Individ();
      individ.setId(individDTO.id());
      individ.setFysiskPerson(toFysiskPerson(individDTO.fysiskPerson()));

      return individ;
   }

   public PatchInkomstRequestDTO toPatchInkomstRequestDTO(PatchInkomstRequest patchInkomstRequest)
   {
      return ImmutablePatchInkomstRequestDTO.builder().inkomstPatch(toInkomstPatchDTO(patchInkomstRequest.getInkomst()))
            .informationsutbyteshandelse(toInformationsutbyteshandelseDTO(patchInkomstRequest.getInformationsutbyteshandelse()))
            .build();
   }

   public CreateInkomstRequestDTO toCreateInkomstRequestDTO(PostInkomstRequest postInkomstRequest)
   {
      return ImmutableCreateInkomstRequestDTO.builder().nyInkomst(toNyInkomstDTO(postInkomstRequest.getInkomst()))
            .informationsutbyteshandelse(toInformationsutbyteshandelseDTO(postInkomstRequest.getInformationsutbyteshandelse()))
            .build();
   }

   public PatchPeriodiseringRequestDTO toPatchPeriodiseringRequest(PatchPeriodiseringRequest patchPeriodiseringRequest)
   {
      return ImmutablePatchPeriodiseringRequestDTO.builder()
            .periodiseringPatch(toPeriodiseringPatchDTO(patchPeriodiseringRequest.getPeriodisering()))
            .informationsutbyteshandelse(
                  toInformationsutbyteshandelseDTO(patchPeriodiseringRequest.getInformationsutbyteshandelse()))
            .build();
   }

   public CreatePeriodiseringRequestDTO toCreatePeriodiseringRequestDTO(PostPeriodiseringRequest postPeriodiseringRequest)
   {
      return ImmutableCreatePeriodiseringRequestDTO.builder()
            .periodisering(toNyPeriodiseringDTO(postPeriodiseringRequest.getPeriodisering())).informationsutbyteshandelse(
                  toInformationsutbyteshandelseDTO(postPeriodiseringRequest.getInformationsutbyteshandelse()))
            .build();
   }

   public Inkomst toInkomst(InkomstDTO inkomstDTO)
   {
      return switch(inkomstDTO){case InkomstAvKapitalDTO i->toInkomstAvKapital(i);case InkomstAvNaringsverksamhetDTO i->toInkomstAvNaringsverksamhet(i);case InkomstAvTjanstDTO i->toInkomstAvTjanst(i);default->throw new IllegalStateException("Unsupported inkomst type: "+inkomstDTO.getClass().getCanonicalName());};
   }

   public Periodisering toPeriodisering(PeriodiseringDTO periodiseringDTO)
   {
      var periodisering = new Periodisering();
      periodisering.setId(periodiseringDTO.id());
      periodisering.setVersion(periodiseringDTO.version());
      periodisering.setFrom(periodiseringDTO.fromDate());
      periodisering.setTom(periodiseringDTO.tomDate());
      periodisering.setSummaForPeriod(periodiseringDTO.summaForPeriod());

      return periodisering;
   }

   private FysiskPerson toFysiskPerson(FysiskPersonDTO fysiskPersonDTO)
   {
      var fysiskPerson = new FysiskPerson();
      fysiskPerson.setFornamn(fysiskPersonDTO.fornamn());
      fysiskPerson.setEfternamn(fysiskPersonDTO.efternamn());
      fysiskPerson.setPnr(fysiskPersonDTO.pnr());
      fysiskPerson.setKon(fysiskPersonDTO.kon());
      fysiskPerson.setInkomster(fysiskPersonDTO.inkomster().stream().map(this::toInkomst).toList());

      return fysiskPerson;
   }

   private InkomstAvKapital toInkomstAvKapital(InkomstAvKapitalDTO inkomstAvKapitalDTO)
   {
      var inkomstAvKapital = new InkomstAvKapital();
      inkomstAvKapital.setId(inkomstAvKapitalDTO.id());
      inkomstAvKapital.setVersion(inkomstAvKapitalDTO.version());
      inkomstAvKapital.setTyp(toInkomstTypEnum(inkomstAvKapitalDTO.typ()));
      inkomstAvKapital.setFrom(inkomstAvKapitalDTO.fromDate());
      inkomstAvKapital.setTom(inkomstAvKapitalDTO.tomDate());
      inkomstAvKapital.setDatum(inkomstAvKapitalDTO.datum());
      inkomstAvKapital.setBelopp(inkomstAvKapitalDTO.belopp());
      inkomstAvKapital.setBeskrivning(inkomstAvKapitalDTO.beskrivning());

      return inkomstAvKapital;
   }

   private InkomstAvNaringsverksamhet toInkomstAvNaringsverksamhet(InkomstAvNaringsverksamhetDTO inkomstAvNaringsverksamhetDTO)
   {
      var inkomstAvNaringsverksamhet = new InkomstAvNaringsverksamhet();
      inkomstAvNaringsverksamhet.setId(inkomstAvNaringsverksamhetDTO.id());
      inkomstAvNaringsverksamhet.setVersion(inkomstAvNaringsverksamhetDTO.version());
      inkomstAvNaringsverksamhet.setTyp(toInkomstTypEnum(inkomstAvNaringsverksamhetDTO.typ()));
      inkomstAvNaringsverksamhet.setFrom(inkomstAvNaringsverksamhetDTO.fromDate());
      inkomstAvNaringsverksamhet.setTom(inkomstAvNaringsverksamhetDTO.tomDate());
      inkomstAvNaringsverksamhet.setDatum(inkomstAvNaringsverksamhetDTO.datum());
      inkomstAvNaringsverksamhet.setBelopp(inkomstAvNaringsverksamhetDTO.belopp());
      inkomstAvNaringsverksamhet.setBeskrivning(inkomstAvNaringsverksamhetDTO.beskrivning());

      return inkomstAvNaringsverksamhet;
   }

   private InkomstAvTjanst toInkomstAvTjanst(InkomstAvTjanstDTO inkomstAvTjanstDTO)
   {
      var inkomstAvTjanst = new InkomstAvTjanst();
      inkomstAvTjanst.setId(inkomstAvTjanstDTO.id());
      inkomstAvTjanst.setVersion(inkomstAvTjanstDTO.version());
      inkomstAvTjanst.setTyp(toInkomstTypEnum(inkomstAvTjanstDTO.typ()));
      inkomstAvTjanst.setFrom(inkomstAvTjanstDTO.fromDate());
      inkomstAvTjanst.setTom(inkomstAvTjanstDTO.tomDate());
      inkomstAvTjanst.setDatum(inkomstAvTjanstDTO.datum());
      inkomstAvTjanst.setBelopp(inkomstAvTjanstDTO.belopp());
      inkomstAvTjanst.setBeskrivning(inkomstAvTjanstDTO.beskrivning());
      inkomstAvTjanst.setPeriodiseringar(inkomstAvTjanstDTO.periodiseringar().stream().map(this::toPeriodisering).toList());

      return inkomstAvTjanst;
   }

   private Inkomst.TypEnum toInkomstTypEnum(InkomstTyp inkomstTyp)
   {
        return switch(inkomstTyp) {
            case KAPITAL -> Inkomst.TypEnum.KAPITAL;
            case NARINGSVERKSAMHET -> Inkomst.TypEnum.NARINGSVERKSAMHET;
            case TJANST -> Inkomst.TypEnum.TJANST;
        };
   }

   private InkomstTyp toInkomstTyp(NyInkomst.TypEnum inkomstTypEnum)
   {
      return switch(inkomstTypEnum) {
         case KAPITAL -> InkomstTyp.KAPITAL;
         case NARINGSVERKSAMHET -> InkomstTyp.NARINGSVERKSAMHET;
         case TJANST -> InkomstTyp.TJANST;
      };
   }

   private InkomstPatchDTO toInkomstPatchDTO(InkomstPatch inkomstPatch)
   {
      return ImmutableInkomstPatchDTO.builder().fromDate(inkomstPatch.getFrom()).tomDate(inkomstPatch.getTom())
            .datum(inkomstPatch.getDatum()).belopp(inkomstPatch.getBelopp()).beskrivning(inkomstPatch.getBeskrivning()).build();
   }

   private InformationsutbyteshandelseDTO toInformationsutbyteshandelseDTO(
         Informationsutbyteshandelse informationsutbyteshandelse)
   {
      return ImmutableInformationsutbyteshandelseDTO.builder().id(informationsutbyteshandelse.getId())
            .externreferensId(informationsutbyteshandelse.getExternreferensId())
            .handelsedatum(informationsutbyteshandelse.getHandelsedatum())
            .handelsestatus(informationsutbyteshandelse.getHandelsestatus())
            .kanaltypId(informationsutbyteshandelse.getKanaltypId()).mottagare(informationsutbyteshandelse.getMottagare())
            .uppgiftslamnandeTypId(informationsutbyteshandelse.getUppgiftslamnandeTypId())
            .orsak(informationsutbyteshandelse.getOrsak()).build();
   }

   private NyInkomstDTO toNyInkomstDTO(NyInkomst nyInkomst)
   {
      return switch(nyInkomst){case NyInkomstAvKapital n->toNyInkomstAvKapitalDTO(n);case NyInkomstAvNaringsverksamhet n->toNyInkomstAvNaringsverksamhetDTO(n);case NyInkomstAvTjanst n->toNyInkomstAvTjanstDTO(n);default->throw new IllegalStateException("Unsupported new inkomst type: "+nyInkomst.getClass().getCanonicalName());};
   }

   private NyInkomstDTO toNyInkomstAvKapitalDTO(NyInkomstAvKapital nyInkomstAvKapital)
   {
      return ImmutableNyInkomstAvKapitalDTO.builder().typ(toInkomstTyp(nyInkomstAvKapital.getTyp()))
            .fromDate(nyInkomstAvKapital.getFrom())
            .tomDate(nyInkomstAvKapital.getTom()).datum(nyInkomstAvKapital.getDatum()).belopp(nyInkomstAvKapital.getBelopp())
            .beskrivning(nyInkomstAvKapital.getBeskrivning()).build();
   }

   private NyInkomstDTO toNyInkomstAvNaringsverksamhetDTO(NyInkomstAvNaringsverksamhet nyInkomstAvNaringsverksamhet)
   {
      return ImmutableNyInkomstAvNaringsverksamhetDTO.builder().typ(toInkomstTyp(nyInkomstAvNaringsverksamhet.getTyp()))
            .fromDate(nyInkomstAvNaringsverksamhet.getFrom())
            .tomDate(nyInkomstAvNaringsverksamhet.getTom()).datum(nyInkomstAvNaringsverksamhet.getDatum())
            .belopp(nyInkomstAvNaringsverksamhet.getBelopp())
            .beskrivning(nyInkomstAvNaringsverksamhet.getBeskrivning()).build();
   }

   private NyInkomstDTO toNyInkomstAvTjanstDTO(NyInkomstAvTjanst nyInkomstAvTjanst)
   {
      return ImmutableNyInkomstAvTjanstDTO.builder().typ(toInkomstTyp(nyInkomstAvTjanst.getTyp()))
            .fromDate(nyInkomstAvTjanst.getFrom())
            .tomDate(nyInkomstAvTjanst.getTom()).datum(nyInkomstAvTjanst.getDatum()).belopp(nyInkomstAvTjanst.getBelopp())
            .beskrivning(nyInkomstAvTjanst.getBeskrivning()).build();
   }

   private PeriodiseringPatchDTO toPeriodiseringPatchDTO(PeriodiseringPatch periodiseringPatch)
   {
      return ImmutablePeriodiseringPatchDTO.builder().fromDate(periodiseringPatch.getFrom()).tomDate(periodiseringPatch.getTom())
            .summaForPeriod(periodiseringPatch.getSummaForPeriod()).build();
   }

   private NyPeriodiseringDTO toNyPeriodiseringDTO(NyPeriodisering nyPeriodisering)
   {
      return ImmutableNyPeriodiseringDTO.builder().fromDate(nyPeriodisering.getFrom()).tomDate(nyPeriodisering.getTom())
            .summaForPeriod(nyPeriodisering.getSummaForPeriod()).build();
   }
}
