package se.fk.github.rimfrost.informationsregistrering.integration.config;

import java.util.List;

public class IndividConfig
{
   private List<Individ> individer;

   public IndividConfig()
   {
      // required by SnakeYAML
   }

   public List<Individ> getIndivider()
   {
      if (this.individer == null)
      {
         return List.of();
      }

      return List.copyOf(this.individer);
   }

   public void setIndivider(List<Individ> individer)
   {
      if (individer == null)
      {
         individer = List.of();
      }

      this.individer = List.copyOf(individer);
   }
}
