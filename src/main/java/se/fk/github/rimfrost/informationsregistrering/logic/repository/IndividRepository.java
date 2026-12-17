package se.fk.github.rimfrost.informationsregistrering.logic.repository;

import se.fk.github.rimfrost.informationsregistrering.logic.entity.IndividEntity;

import java.util.Optional;
import java.util.UUID;

public interface IndividRepository
{
   IndividEntity save(IndividEntity individ);

   Optional<IndividEntity> findById(UUID id);

   Optional<IndividEntity> findByPnr(String pnr);
}
