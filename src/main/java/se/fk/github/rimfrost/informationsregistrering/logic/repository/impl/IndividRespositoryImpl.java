package se.fk.github.rimfrost.informationsregistrering.logic.repository.impl;

import jakarta.enterprise.context.ApplicationScoped;
import se.fk.github.rimfrost.informationsregistrering.logic.entity.IndividEntity;
import se.fk.github.rimfrost.informationsregistrering.logic.repository.IndividRepository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class IndividRespositoryImpl implements IndividRepository
{
   private final Map<UUID, IndividEntity> store = new ConcurrentHashMap<>();

   @Override
   public IndividEntity save(IndividEntity individ)
   {
      store.put(individ.id(), individ);
      return individ;
   }

   @Override
   public Optional<IndividEntity> findById(UUID id)
   {
      return Optional.ofNullable(store.get(id));
   }

   @Override
   public Optional<IndividEntity> findByPnr(String pnr)
   {
      return store.values().stream().filter(i -> i.fysiskPerson().pnr().equals(pnr)).findFirst();
   }
}
