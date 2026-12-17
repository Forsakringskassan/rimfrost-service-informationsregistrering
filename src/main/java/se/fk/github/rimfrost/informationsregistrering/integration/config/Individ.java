package se.fk.github.rimfrost.informationsregistrering.integration.config;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

import java.util.UUID;

public class Individ
{
   private UUID id;

   private FysiskPerson fysiskPerson;

   public Individ()
   {
      // required by SnakeYAML
   }

   public UUID getId()
   {
      return this.id;
   }

   public void setId(UUID id)
   {
      this.id = id;
   }

   @SuppressFBWarnings("EI_EXPOSE_REP")
   public FysiskPerson getFysiskPerson()
   {
      return fysiskPerson;
   }

   @SuppressFBWarnings("EI_EXPOSE_REP2")
   public void setFysiskPerson(FysiskPerson fysiskPerson)
   {
      this.fysiskPerson = fysiskPerson;
   }
}
