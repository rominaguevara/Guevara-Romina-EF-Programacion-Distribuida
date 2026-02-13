package com.programacion.distribuida.client;

import com.programacion.distribuida.dto.DtoUser;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://users-api")
public interface UsersRestClient {


    @GET
    @Path("/{userId}")
    @Retry(maxRetries = 5, delay = 0)
    @Fallback(fallbackMethod = "findByIdFallback")
    DtoUser findById(@PathParam("userId") Integer userId);

    default DtoUser findByIdFallback(Integer userId ) {
        return DtoUser.builder().id(0).build();
    }
}
