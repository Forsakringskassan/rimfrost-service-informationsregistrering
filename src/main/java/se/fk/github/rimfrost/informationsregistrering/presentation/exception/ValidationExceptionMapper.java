package se.fk.github.rimfrost.informationsregistrering.presentation.exception;

import io.quarkus.hibernate.validator.runtime.jaxrs.ResteasyReactiveViolationException;
import jakarta.validation.ElementKind;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.validation.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.StreamSupport;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ValidationException>
{
   Logger LOGGER = LoggerFactory.getLogger(ValidationExceptionMapper.class);

   @Override
   public Response toResponse(ValidationException exception)
   {
      LOGGER.error("Request terminated by ValidationException", exception);

      var response = Response.Status.INTERNAL_SERVER_ERROR;

      if (exception instanceof ResteasyReactiveViolationException ex)
      {
         boolean returnValueViolation = ex.getConstraintViolations().stream()
               .flatMap(v -> StreamSupport.stream(v.getPropertyPath().spliterator(), false))
               .anyMatch(node -> node.getKind() == ElementKind.RETURN_VALUE);

         if (!returnValueViolation)
         {
            response = Response.Status.BAD_REQUEST;
         }
      }

      return Response.status(response).build();
   }
}
