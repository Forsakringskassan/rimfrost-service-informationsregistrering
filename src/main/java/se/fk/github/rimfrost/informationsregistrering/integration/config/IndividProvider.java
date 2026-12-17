package se.fk.github.rimfrost.informationsregistrering.integration.config;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class IndividProvider
{
   private static final Logger LOGGER = LoggerFactory.getLogger(IndividProvider.class);

   private IndividConfig individConfig;

   @ConfigProperty(name = "individ.config.path")
   Optional<String> individConfigPath;

   @PostConstruct
   void init()
   {
      if (individConfigPath != null && individConfigPath.isPresent()
            && !individConfigPath.get().isEmpty())
      {
         try
         {
            this.individConfig = YamlConfigLoader.loadFromFile(Path.of(individConfigPath.get()),
                  IndividConfig.class);
         }
         catch (FileNotFoundException e)
         {
            LOGGER.warn("Config file {} not found, falling back to classpath discovery", individConfigPath.get());

            // Set individConfigPath to null to fall back to classpath loading
            individConfigPath = Optional.empty();
         }
      }

      if (individConfigPath == null || individConfigPath.isEmpty() || individConfigPath.get().isEmpty())
      {
         LOGGER.info("No config file path configured. Falling back to classpath discovery.");
         this.individConfig = YamlConfigLoader.loadFromClasspath("config.yaml", IndividConfig.class);
      }
   }

   public List<Individ> getIndivider()
   {
      if (this.individConfig == null)
      {
         return List.of();
      }

      return this.individConfig.getIndivider();
   }
}
