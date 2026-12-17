package se.fk.github.rimfrost.informationsregistrering.presentation;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import org.jboss.resteasy.reactive.ResponseStatus;
import se.fk.github.rimfrost.informationsregistrering.logic.service.InformationsregistreringService;
import se.fk.github.rimfrost.informationsregistrering.presentation.mapper.PresentationMapper;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.IndividControllerApi;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.InkomstControllerApi;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.PeriodiseringControllerApi;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.Individ;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.Inkomst;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PatchInkomstRequest;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PatchPeriodiseringRequest;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.Periodisering;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PostInkomstRequest;
import se.fk.rimfrost.informationsregistrering.jaxrsspec.controllers.generatedsource.model.PostPeriodiseringRequest;

import java.util.UUID;

@Path("")
public class InformationsregistreringController implements IndividControllerApi, InkomstControllerApi, PeriodiseringControllerApi
{
   @Inject
   InformationsregistreringService service;

   @Inject
   PresentationMapper mapper;

   @Override
   public @Valid Individ getIndivid(UUID id)
   {
      var individ = service.getIndivid(id);
      return mapper.toIndivid(individ);
   }

   @Override
   public @Valid Inkomst patchInkomst(UUID individId, UUID inkomstId, PatchInkomstRequest patchInkomstRequest)
   {
      var inkomst = service.patchInkomst(individId, inkomstId, mapper.toPatchInkomstRequestDTO(patchInkomstRequest));
      return mapper.toInkomst(inkomst);
   }

   @POST
   @Path("/individ/{individId}/inkomst")
   @Consumes(
   {
         "application/json"
   })
   @Produces(
   {
         "application/json"
   })
   @ResponseStatus(201)
   @Override
   public @Valid Inkomst postInkomst(UUID individId, PostInkomstRequest postInkomstRequest)
   {
      var inkomst = service.createInkomst(individId, mapper.toCreateInkomstRequestDTO(postInkomstRequest));
      return mapper.toInkomst(inkomst);
   }

   @Override
   public @Valid Periodisering patchPeriodisering(UUID individId, UUID inkomstId, UUID periodiseringId,
         PatchPeriodiseringRequest patchPeriodiseringRequest)
   {
      var periodisering = service.patchPeriodisering(individId, inkomstId, periodiseringId,
            mapper.toPatchPeriodiseringRequest(patchPeriodiseringRequest));
      return mapper.toPeriodisering(periodisering);
   }

   @POST
   @Path("/individ/{individId}/inkomst/{inkomstId}/periodisering")
   @Consumes(
   {
         "application/json"
   })
   @Produces(
   {
         "application/json"
   })
   @ResponseStatus(201)
   @Override
   public @Valid Periodisering postPeriodisering(UUID individId, UUID inkomstId,
         PostPeriodiseringRequest postPeriodiseringRequest)
   {
      var periodisering = service.createPeriodisering(individId, inkomstId,
            mapper.toCreatePeriodiseringRequestDTO(postPeriodiseringRequest));
      return mapper.toPeriodisering(periodisering);
   }
}
