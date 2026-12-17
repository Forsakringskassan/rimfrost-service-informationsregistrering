package se.fk.github.rimfrost.informationsregistrering.presentation.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import se.fk.github.rimfrost.informationsregistrering.logic.exception.InkomstUnsupportedOperationException;

@Provider
public class InkomstUnsupportedOperationExceptionMapper implements ExceptionMapper<InkomstUnsupportedOperationException>
{
   @Override
   public Response toResponse(InkomstUnsupportedOperationException exception)
   {
      return Response.status(Response.Status.BAD_REQUEST).build();
   }
}
