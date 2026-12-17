package se.fk.github.rimfrost.informationsregistrering.logic.service.impl;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import se.fk.github.rimfrost.informationsregistrering.integration.config.IndividProvider;
import se.fk.github.rimfrost.informationsregistrering.logic.exception.IndividNotFoundException;
import se.fk.github.rimfrost.informationsregistrering.logic.exception.InkomstNotFoundException;
import se.fk.github.rimfrost.informationsregistrering.logic.exception.InkomstUnsupportedOperationException;
import se.fk.github.rimfrost.informationsregistrering.logic.exception.PeriodiseringNotFoundException;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.CreateInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.CreatePeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.IndividDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstPatchDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.NyInkomstAvKapitalDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.NyInkomstAvNaringsverksamhetDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.NyInkomstAvTjanstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.NyInkomstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.NyPeriodiseringDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PatchInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PatchPeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PeriodiseringDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PeriodiseringPatchDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.ImmutableFysiskPersonEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.ImmutableIndividEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.ImmutableInkomstAvKapitalEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.ImmutableInkomstAvNaringsverksamhetEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.ImmutableInkomstAvTjanstEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.ImmutablePeriodiseringEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstAvKapitalEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstAvNaringsverksamhetEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstAvTjanstEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.InkomstEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.PeriodiseringEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.mapper.LogicMapper;
import se.fk.github.rimfrost.informationsregistrering.logic.repository.IndividRepository;
import se.fk.github.rimfrost.informationsregistrering.logic.service.InformationsregistreringService;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class InformationsregistreringServiceImpl implements InformationsregistreringService
{
   @Inject
   IndividRepository individRepository;

   @Inject
   LogicMapper mapper;

   @Inject
   IndividProvider individProvider;

   @PostConstruct
   void init()
   {
      var configIndivider = individProvider.getIndivider();

      for (var configIndivid : configIndivider)
      {
         var fysiskPerson = ImmutableFysiskPersonEntity.builder().pnr(configIndivid.getFysiskPerson().getPnr())
               .fornamn(configIndivid.getFysiskPerson().getFornamn()).efternamn(configIndivid.getFysiskPerson().getEfternamn())
               .kon(configIndivid.getFysiskPerson().getKon()).inkomster(List.of()).build();
         var individ = ImmutableIndividEntity.builder().id(configIndivid.getId()).fysiskPerson(fysiskPerson).build();

         individRepository.save(individ);
      }
   }

   @Override
   public IndividDTO getIndivid(UUID id)
   {
      var individ = individRepository.findById(id)
            .orElseThrow(() -> new IndividNotFoundException("Individ with id " + id + " not found"));
      return mapper.toIndividDTO(individ);
   }

   @Override
   public InkomstDTO patchInkomst(UUID individId, UUID inkomstId, PatchInkomstRequestDTO patchInkomstRequest)
   {
      var individ = individRepository.findById(individId)
            .orElseThrow(() -> new IndividNotFoundException("Individ with id: " + individId + " not found"));
      var inkomst = individ.fysiskPerson().inkomster().stream().filter(i -> i.id().equals(inkomstId)).findFirst()
            .orElseThrow(() -> new InkomstNotFoundException("Inkomst with id: " + inkomstId + " not found"));

      var updatedInkomst = patchInkomstEntity(inkomst, patchInkomstRequest.inkomstPatch());
      var updatedFysiskPerson = ImmutableFysiskPersonEntity.builder().from(individ.fysiskPerson()).inkomster(individ
            .fysiskPerson().inkomster().stream().map(i -> i.id().equals(updatedInkomst.id()) ? updatedInkomst : i).toList())
            .build();
      var updatedIndivid = ImmutableIndividEntity.builder().from(individ).fysiskPerson(updatedFysiskPerson).build();

      individRepository.save(updatedIndivid);

      return mapper.toInkomstDTO(updatedInkomst);
   }

   @Override
   public InkomstDTO createInkomst(UUID individId, CreateInkomstRequestDTO createInkomstRequest)
   {
      var individ = individRepository.findById(individId)
            .orElseThrow(() -> new IndividNotFoundException("Individ with id: " + individId + " not found"));
      var inkomst = createInkomstEntity(createInkomstRequest.nyInkomst());

      var updatedFysiskPerson = ImmutableFysiskPersonEntity.builder().from(individ.fysiskPerson()).addInkomster(inkomst).build();
      var updatedIndivid = ImmutableIndividEntity.builder().from(individ).fysiskPerson(updatedFysiskPerson).build();

      individRepository.save(updatedIndivid);

      return mapper.toInkomstDTO(inkomst);
   }

   @Override
   public PeriodiseringDTO patchPeriodisering(UUID individId, UUID inkomstId, UUID periodiseringId,
         PatchPeriodiseringRequestDTO patchPeriodiseringRequest)
   {
      var individ = individRepository.findById(individId)
            .orElseThrow(() -> new IndividNotFoundException("Individ with id: " + individId + " not found"));
      var inkomst = individ.fysiskPerson().inkomster().stream().filter(i -> i.id().equals(inkomstId)).findFirst()
            .orElseThrow(() -> new InkomstNotFoundException("Inkomst with id: " + inkomstId + " not found"));

      if (!(inkomst instanceof InkomstAvTjanstEntity))
      {
         throw new InkomstUnsupportedOperationException("Inkomst with id: " + inkomstId + " does not support this operation");
      }

      var inkomstAvTjanst = (InkomstAvTjanstEntity) inkomst;
      var periodisering = inkomstAvTjanst.periodiseringar().stream().filter(p -> p.id().equals(periodiseringId)).findFirst()
            .orElseThrow(() -> new PeriodiseringNotFoundException("Periodisering with id: " + periodiseringId + " not found"));

      var updatedPeriodisering = patchPeriodiseringEntity(periodisering, patchPeriodiseringRequest.periodiseringPatch());
      var updatedInkomstAvTjanst = ImmutableInkomstAvTjanstEntity.builder().from(inkomstAvTjanst).periodiseringar(inkomstAvTjanst
            .periodiseringar().stream().map(p -> p.id().equals(periodiseringId) ? updatedPeriodisering : p).toList()).build();
      var updatedFysiskPerson = ImmutableFysiskPersonEntity.builder().from(individ.fysiskPerson())
            .inkomster(
                  individ.fysiskPerson().inkomster().stream().map(i -> i.id().equals(inkomstId) ? updatedInkomstAvTjanst : i)
                        .toList())
            .build();
      var updatedIndivid = ImmutableIndividEntity.builder().from(individ).fysiskPerson(updatedFysiskPerson).build();

      individRepository.save(updatedIndivid);

      return mapper.toPeriodiseringDTO(updatedPeriodisering);
   }

   @Override
   public PeriodiseringDTO createPeriodisering(UUID individId, UUID inkomstId,
         CreatePeriodiseringRequestDTO createPeriodiseringRequest)
   {
      var individ = individRepository.findById(individId)
            .orElseThrow(() -> new IndividNotFoundException("Individ with id: " + individId + " not found"));
      var inkomst = individ.fysiskPerson().inkomster().stream().filter(i -> i.id().equals(inkomstId)).findFirst()
            .orElseThrow(() -> new InkomstNotFoundException("Inkomst with id: " + inkomstId + " not found"));

      if (!(inkomst instanceof InkomstAvTjanstEntity))
      {
         throw new InkomstUnsupportedOperationException("Inkomst with id: " + inkomstId + " does not support this operation");
      }

      var inkomstAvTjanst = (InkomstAvTjanstEntity) inkomst;
      var periodisering = createPeriodiseringEntity(createPeriodiseringRequest.periodisering());

      var updatedInkomstAvTjanst = ImmutableInkomstAvTjanstEntity.builder().from(inkomstAvTjanst)
            .addPeriodiseringar(periodisering).build();
      var updatedFysiskPerson = ImmutableFysiskPersonEntity.builder().from(individ.fysiskPerson())
            .inkomster(
                  individ.fysiskPerson().inkomster().stream().map(i -> i.id().equals(inkomstId) ? updatedInkomstAvTjanst : i)
                        .toList())
            .build();
      var updatedIndivid = ImmutableIndividEntity.builder().from(individ).fysiskPerson(updatedFysiskPerson).build();

      individRepository.save(updatedIndivid);

      return mapper.toPeriodiseringDTO(periodisering);
   }

   private InkomstEntity patchInkomstEntity(InkomstEntity inkomstEntity, InkomstPatchDTO inkomstPatchDTO)
   {
      return switch(inkomstEntity){case InkomstAvKapitalEntity i->patchInkomstEntity(i,inkomstPatchDTO);case InkomstAvNaringsverksamhetEntity i->patchInkomstEntity(i,inkomstPatchDTO);case InkomstAvTjanstEntity i->patchInkomstEntity(i,inkomstPatchDTO);default->throw new IllegalStateException("Unsupported inkomst type: "+inkomstEntity.getClass().getCanonicalName());};
   }

   private InkomstEntity patchInkomstEntity(InkomstAvKapitalEntity inkomstAvKapitalEntity, InkomstPatchDTO inkomstPatchDTO)
   {
      var builder = ImmutableInkomstAvKapitalEntity.builder().from(inkomstAvKapitalEntity);

      var patchFromDate = inkomstPatchDTO.fromDate();
      if (patchFromDate != null)
      {
         builder.fromDate(patchFromDate);
      }

      var patchTomDate = inkomstPatchDTO.tomDate();
      if (patchTomDate != null)
      {
         builder.tomDate(patchTomDate);
      }

      var patchDatum = inkomstPatchDTO.datum();
      if (patchDatum != null)
      {
         builder.datum(patchDatum);
      }

      var patchBelopp = inkomstPatchDTO.belopp();
      if (patchBelopp != null)
      {
         builder.belopp(patchBelopp);
      }

      var patchBeskrivning = inkomstPatchDTO.beskrivning();
      if (patchBeskrivning != null)
      {
         builder.beskrivning(patchBeskrivning);
      }

      // TODO: Replace with version from patch data if it is added to API
      builder.version(inkomstAvKapitalEntity.version() + 1);

      return builder.build();
   }

   private InkomstEntity patchInkomstEntity(InkomstAvNaringsverksamhetEntity inkomstAvNaringsverksamhetEntity,
         InkomstPatchDTO inkomstPatchDTO)
   {
      var builder = ImmutableInkomstAvNaringsverksamhetEntity.builder().from(inkomstAvNaringsverksamhetEntity);

      var patchFromDate = inkomstPatchDTO.fromDate();
      if (patchFromDate != null)
      {
         builder.fromDate(patchFromDate);
      }

      var patchTomDate = inkomstPatchDTO.tomDate();
      if (patchTomDate != null)
      {
         builder.tomDate(patchTomDate);
      }

      var patchDatum = inkomstPatchDTO.datum();
      if (patchDatum != null)
      {
         builder.datum(patchDatum);
      }

      var patchBelopp = inkomstPatchDTO.belopp();
      if (patchBelopp != null)
      {
         builder.belopp(patchBelopp);
      }

      var patchBeskrivning = inkomstPatchDTO.beskrivning();
      if (patchBeskrivning != null)
      {
         builder.beskrivning(patchBeskrivning);
      }

      // TODO: Replace with version from patch data if it is added to API
      builder.version(inkomstAvNaringsverksamhetEntity.version() + 1);

      return builder.build();
   }

   private InkomstEntity patchInkomstEntity(InkomstAvTjanstEntity inkomstAvTjanstEntity, InkomstPatchDTO inkomstPatchDTO)
   {
      var builder = ImmutableInkomstAvTjanstEntity.builder().from(inkomstAvTjanstEntity);

      var patchFromDate = inkomstPatchDTO.fromDate();
      if (patchFromDate != null)
      {
         builder.fromDate(patchFromDate);
      }

      var patchTomDate = inkomstPatchDTO.tomDate();
      if (patchTomDate != null)
      {
         builder.tomDate(patchTomDate);
      }

      var patchDatum = inkomstPatchDTO.datum();
      if (patchDatum != null)
      {
         builder.datum(patchDatum);
      }

      var patchBelopp = inkomstPatchDTO.belopp();
      if (patchBelopp != null)
      {
         builder.belopp(patchBelopp);
      }

      var patchBeskrivning = inkomstPatchDTO.beskrivning();
      if (patchBeskrivning != null)
      {
         builder.beskrivning(patchBeskrivning);
      }

      // TODO: Replace with version from patch data if it is added to API
      builder.version(inkomstAvTjanstEntity.version() + 1);

      return builder.build();
   }

   private InkomstEntity createInkomstEntity(NyInkomstDTO nyInkomstDTO)
   {
      return switch(nyInkomstDTO){case NyInkomstAvKapitalDTO n->createInkomstAvKapitalEntity(n);case NyInkomstAvNaringsverksamhetDTO n->createInkomstAvNaringsverksamhetEntity(n);case NyInkomstAvTjanstDTO n->createInkomstAvTjanstEntity(n);};
   }

   private InkomstEntity createInkomstAvKapitalEntity(NyInkomstAvKapitalDTO nyInkomstAvKapitalDTO)
   {
      return ImmutableInkomstAvKapitalEntity.builder().id(UUID.randomUUID()).version(1).typ(nyInkomstAvKapitalDTO.typ())
            .fromDate(nyInkomstAvKapitalDTO.fromDate()).tomDate(nyInkomstAvKapitalDTO.tomDate())
            .datum(nyInkomstAvKapitalDTO.datum())
            .belopp(nyInkomstAvKapitalDTO.belopp()).beskrivning(nyInkomstAvKapitalDTO.beskrivning()).build();
   }

   private InkomstEntity createInkomstAvNaringsverksamhetEntity(NyInkomstAvNaringsverksamhetDTO nyInkomstAvNaringsverksamhetDTO)
   {
      return ImmutableInkomstAvNaringsverksamhetEntity.builder().id(UUID.randomUUID()).version(1)
            .typ(nyInkomstAvNaringsverksamhetDTO.typ())
            .fromDate(nyInkomstAvNaringsverksamhetDTO.fromDate()).tomDate(nyInkomstAvNaringsverksamhetDTO.tomDate())
            .datum(nyInkomstAvNaringsverksamhetDTO.datum())
            .belopp(nyInkomstAvNaringsverksamhetDTO.belopp()).beskrivning(nyInkomstAvNaringsverksamhetDTO.beskrivning()).build();
   }

   private InkomstEntity createInkomstAvTjanstEntity(NyInkomstAvTjanstDTO nyInkomstAvTjanstDTO)
   {
      return ImmutableInkomstAvTjanstEntity.builder().id(UUID.randomUUID()).version(1).typ(nyInkomstAvTjanstDTO.typ())
            .fromDate(nyInkomstAvTjanstDTO.fromDate()).tomDate(nyInkomstAvTjanstDTO.tomDate()).datum(nyInkomstAvTjanstDTO.datum())
            .belopp(nyInkomstAvTjanstDTO.belopp()).beskrivning(nyInkomstAvTjanstDTO.beskrivning()).periodiseringar(List.of())
            .build();
   }

   private PeriodiseringEntity patchPeriodiseringEntity(PeriodiseringEntity periodiseringEntity,
         PeriodiseringPatchDTO periodiseringPatchDTO)
   {
      var builder = ImmutablePeriodiseringEntity.builder().from(periodiseringEntity);

      var patchFromDate = periodiseringPatchDTO.fromDate();
      if (patchFromDate != null)
      {
         builder.fromDate(patchFromDate);
      }

      var patchTomDate = periodiseringPatchDTO.tomDate();
      if (patchTomDate != null)
      {
         builder.tomDate(patchTomDate);
      }

      var patchSummaForPeriod = periodiseringPatchDTO.summaForPeriod();
      if (patchSummaForPeriod != null)
      {
         builder.summaForPeriod(patchSummaForPeriod);
      }

      // TODO: Replace with version from patch data if it is added to API
      builder.version(periodiseringEntity.version() + 1);

      return builder.build();
   }

   private PeriodiseringEntity createPeriodiseringEntity(NyPeriodiseringDTO nyPeriodiseringDTO)
   {
      return ImmutablePeriodiseringEntity.builder().id(UUID.randomUUID()).version(1).fromDate(nyPeriodiseringDTO.fromDate())
            .tomDate(nyPeriodiseringDTO.tomDate())
            .summaForPeriod(nyPeriodiseringDTO.summaForPeriod()).build();
   }
}
