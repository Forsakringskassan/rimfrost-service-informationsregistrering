package se.fk.github.rimfrost.informationsregistrering.presentation.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import se.fk.github.rimfrost.informationsregistrering.logic.exception.InkomstNotFoundException;

@Provider
public class InkomstNotFoundExceptionMapper implements ExceptionMapper<InkomstNotFoundException>
{
   @Override
   public Response toResponse(InkomstNotFoundException exception)
   {
      return Response.status(Response.Status.NOT_FOUND).build();
   }
}
