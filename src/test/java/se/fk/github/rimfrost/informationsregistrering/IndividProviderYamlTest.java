package se.fk.github.rimfrost.informationsregistrering;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.fk.github.rimfrost.informationsregistrering.integration.config.IndividProvider;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Path;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IndividProviderYamlTest
{
   @Test
   @DisplayName("Config laddas från sökväg angiven via konfigurationsproperty")
   void init_loadsConfigFromApplicationConfigPath() throws Exception
   {
      var configPath = Path.of(getClass().getClassLoader().getResource("config-path-test.yaml").toURI());
      IndividProvider provider = new IndividProvider();
      setField(provider, "individConfigPath", Optional.of(configPath.toString()));

      invokeInit(provider);

      assertNotNull(provider.getIndivider());
      assertEquals(1, provider.getIndivider().size());

      var individ = provider.getIndivider().getFirst();
      assertNotNull(individ.getFysiskPerson());
      assertEquals(UUID.fromString("81efa1bf-e2be-4e22-92a7-a475b4abab15"), individ.getId());
      assertEquals("19900101-1234", individ.getFysiskPerson().getPnr());
      assertEquals("Lisa", individ.getFysiskPerson().getFornamn());
      assertEquals("Tass", individ.getFysiskPerson().getEfternamn());
      assertEquals("K", individ.getFysiskPerson().getKon());
   }

   @Test
   @DisplayName("Config utan individ laddas från sökväg angiven via konfigurationsproperty")
   void init_loadsConfigWithEmptyMapFromApplicationConfigPath() throws Exception
   {
      var configPath = Path.of(getClass().getClassLoader().getResource("config-empty-list-test.yaml").toURI());
      IndividProvider provider = new IndividProvider();
      setField(provider, "individConfigPath", Optional.of(configPath.toString()));

      invokeInit(provider);

      assertNotNull(provider.getIndivider());
      assertEquals(0, provider.getIndivider().size());
   }

   @Test
   @DisplayName("Config som inte uppfyller JSON Schema ska avvisas")
   void init_shouldFailWhenConfigViolatesSchema() throws Exception
   {
      var configPath = Path.of(getClass().getClassLoader().getResource("config-schema-invalid-test.yaml").toURI());
      IndividProvider provider = new IndividProvider();
      setField(provider, "individConfigPath", Optional.of(configPath.toString()));

      var ex = assertThrows(IllegalStateException.class, () -> invokeInit(provider));
      assertTrue(ex.getMessage().contains("Config violates JSON Schema"));
   }

   @Test
   @DisplayName("Config där obligatoriska sektioner saknas ska avvisas — tillämpas via JSON Schema required-attribut")
   void init_shouldFailWhenRequiredSectionIsMissing() throws Exception
   {
      var configPath = Path.of(getClass().getClassLoader().getResource("config-missing-section-test.yaml").toURI());
      IndividProvider provider = new IndividProvider();
      setField(provider, "individConfigPath", Optional.of(configPath.toString()));

      var ex = assertThrows(IllegalStateException.class, () -> invokeInit(provider));
      assertTrue(ex.getMessage().contains("Config violates JSON Schema"));
   }

   @Test
   @DisplayName("Classpath discovery ska försökas ifall property inte är satt")
   void init_shouldFallBackToClasspathDiscoveryWhenConfigPropNotSet() throws Exception
   {
      IndividProvider provider = new IndividProvider();
      setField(provider, "individConfigPath", Optional.empty());

      invokeInit(provider);

      assertNotNull(provider.getIndivider());
      assertEquals(2, provider.getIndivider().size());
   }

   @Test
   @DisplayName("Classpath discovery ska användas ifall filen på angiven sökväg saknas")
   void init_shouldFallBackToClasspathDiscoveryWhenConfigFileNotFound() throws Exception
   {
      IndividProvider provider = new IndividProvider();
      setField(provider, "individConfigPath", Optional.of("nonexistent/config.yaml"));

      invokeInit(provider);

      assertEquals(2, provider.getIndivider().size());
   }

   private static void setField(Object target, String fieldName, Optional<String> value) throws Exception
   {
      Field field = target.getClass().getDeclaredField(fieldName);
      field.setAccessible(true);
      field.set(target, value);
   }

   private static void invokeInit(IndividProvider provider) throws Exception
   {
      var method = IndividProvider.class.getDeclaredMethod("init");
      method.setAccessible(true);
      try
      {
         method.invoke(provider);
      }
      catch (InvocationTargetException e)
      {
         if (e.getCause() instanceof Exception cause)
         {
            throw cause;
         }
         throw e;
      }
   }
}
