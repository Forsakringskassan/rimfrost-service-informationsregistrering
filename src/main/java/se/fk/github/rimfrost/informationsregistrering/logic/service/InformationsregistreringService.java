package se.fk.github.rimfrost.informationsregistrering.logic.service;

import se.fk.github.rimfrost.informationsregistrering.logic.dto.CreateInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.CreatePeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.IndividDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.InkomstDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PatchInkomstRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PatchPeriodiseringRequestDTO;
import se.fk.github.rimfrost.informationsregistrering.logic.dto.PeriodiseringDTO;

import java.util.UUID;

public interface InformationsregistreringService
{
   IndividDTO getIndivid(UUID id);

   InkomstDTO patchInkomst(UUID individId, UUID inkomstId, PatchInkomstRequestDTO patchInkomstRequest);

   InkomstDTO createInkomst(UUID individId, CreateInkomstRequestDTO createInkomstRequest);

   PeriodiseringDTO patchPeriodisering(UUID individId, UUID inkomstId, UUID periodiseringId,
         PatchPeriodiseringRequestDTO patchPeriodiseringRequest);

   PeriodiseringDTO createPeriodisering(UUID individId, UUID inkomstId, CreatePeriodiseringRequestDTO createPeriodiseringRequest);
}
