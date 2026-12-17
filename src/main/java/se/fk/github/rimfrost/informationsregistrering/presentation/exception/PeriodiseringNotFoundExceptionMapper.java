package se.fk.github.rimfrost.informationsregistrering.presentation.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import se.fk.github.rimfrost.informationsregistrering.logic.exception.PeriodiseringNotFoundException;

@Provider
public class PeriodiseringNotFoundExceptionMapper implements ExceptionMapper<PeriodiseringNotFoundException>
{
   @Override
   public Response toResponse(PeriodiseringNotFoundException exception)
   {
      return Response.status(Response.Status.NOT_FOUND).build();
   }
}
