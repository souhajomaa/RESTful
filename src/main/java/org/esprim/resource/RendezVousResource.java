package rest.resource;

import entities.Logement;
import entities.RendezVous;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Path("/rendezvous")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RendezVousResource {

    private static List<RendezVous> rendezVousList = new ArrayList<>();

    // 1) Création d’un nouveau rendez-vous
    @POST
    public Response addRendezVous(RendezVous rdv) {
        rendezVousList.add(rdv);
        return Response.status(Response.Status.CREATED).build();
    }

    // 2) Récupération de la liste de tous les rendez-vous
    @GET
    public List<RendezVous> getRendezVous(@QueryParam("refLogement") Integer refLogement) {
        if (refLogement != null) {
            return rendezVousList.stream()
                    .filter(r -> r.getLogement() != null && r.getLogement().getReference() == refLogement)
                    .collect(Collectors.toList());
        }
        return rendezVousList;
    }

    // 3) Récupération d’un rendez-vous par id
    @GET
    @Path("/{id}")
    public Response getRendezVousById(@PathParam("id") int id) {
        Optional<RendezVous> opt = rendezVousList.stream().filter(r -> r.getId() == id).findFirst();
        return opt.map(r -> Response.ok(r).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    // 4) Modification d’un rendez-vous
    @PUT
    @Path("/{id}")
    public Response updateRendezVous(@PathParam("id") int id, RendezVous rdv) {
        Optional<RendezVous> opt = rendezVousList.stream().filter(r -> r.getId() == id).findFirst();
        if (opt.isPresent()) {
            rendezVousList.remove(opt.get());
            rendezVousList.add(rdv);
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    // 5) Suppression d’un rendez-vous
    @DELETE
    @Path("/{id}")
    public Response deleteRendezVous(@PathParam("id") int id) {
        boolean removed = rendezVousList.removeIf(r -> r.getId() == id);
        return removed ? Response.ok().build() : Response.status(Response.Status.NOT_FOUND).build();
    }
}
