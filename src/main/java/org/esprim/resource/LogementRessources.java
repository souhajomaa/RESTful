package rest.resource;


import entities.Logement;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Path("/logements")
@Produces(MediaType.APPLICATION_JSON)
@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
public class LogementRessources {

    private static List<Logement> logements = new ArrayList<>();

    @POST
    public Response addwLogement(Logement l) {
        logements.add(l);
        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    public List<Logement> getLogements(@QueryParam("delegation") String delegation,
                                       @QueryParam("reference") Integer ref) {
        if (delegation != null) {
            return logements.stream()
                    .filter(l -> l.getDelegation().equalsIgnoreCase(delegation))
                    .collect(Collectors.toList());
        } else if (ref != null) {
            return logements.stream()
                    .filter(l -> l.getReference() == ref)
                    .collect(Collectors.toList());
        }
        return logements;
    }

    @PUT
    @Path("/{id}")
    public Response updateLogement(@PathParam("id") int id, Logement l) {
        Optional<Logement> opt = logements.stream().filter(x -> x.getReference() == id).findFirst();
        if (opt.isPresent()) {
            logements.remove(opt.get());
            logements.add(l);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteLogement(@PathParam("id") int id) {
        boolean removed = logements.removeIf(l -> l.getReference() == id);
        return removed ? Response.ok().build() : Response.status(Response.Status.NOT_FOUND).build();
    }
}

