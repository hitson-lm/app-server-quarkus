package org.hlm.quarkus.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.hlm.quarkus.model.Person;
import org.hlm.quarkus.services.GreetingServicesImpl;

@Path("/api/v1")
public class GreetingResource {

    private final GreetingServicesImpl greetingServices;

    public GreetingResource(GreetingServicesImpl greetingServices) {
        this.greetingServices = greetingServices;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/hello")
    public String hello() {

        return "Hello from Quarkus REST";
    }

    @GET
    @Path("/persons")
    @Produces(MediaType.APPLICATION_JSON)
    public Person getPerson() {
        return greetingServices.getPerson();
    }
}
