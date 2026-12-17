package se.fk.github.rimfrost.informationsregistrering.integration.config;

public class FysiskPerson
{
   private String pnr;

   private String fornamn;

   private String efternamn;

   private String kon;

   public FysiskPerson()
   {
      // required by SnakeYAML
   }

   public String getPnr()
   {
      return this.pnr;
   }

   public void setPnr(String pnr)
   {
      this.pnr = pnr;
   }

   public String getFornamn()
   {
      return this.fornamn;
   }

   public void setFornamn(String fornamn)
   {
      this.fornamn = fornamn;
   }

   public String getEfternamn()
   {
      return this.efternamn;
   }

   public void setEfternamn(String efternamn)
   {
      this.efternamn = efternamn;
   }

   public String getKon()
   {
      return this.kon;
   }

   public void setKon(String kon)
   {
      this.kon = kon;
   }
}
