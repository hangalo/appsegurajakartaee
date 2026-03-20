
package ecommerce.beans.api.resource;

import ecommerce.entidades.FamiliaArtigo;
import ecommerce.service.FamiliaArtigoService;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


@Path("familias")
public class FamiliaArtigoResource {
     private final Logger logger = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

    @Inject
    private FamiliaArtigoService  familiaArtigoService ;

    @GET
    @Path("{id}")
    @Produces("application/json")
    public FamiliaArtigo findCoffee(@PathParam("id") Long id) {
         logger.log(Level.INFO, "Busca familia de artgio com id {0}",id);
        return familiaArtigoService.findById(id)
            .orElseThrow(() -> new WebApplicationException(Response.Status.NOT_FOUND));
    }

    @GET
    @Produces("application/json")
    public List<FamiliaArtigo> findAll() {
        logger.info("busca todas as familias");
        return familiaArtigoService.findAll();
    }

    @POST
    @Consumes("application/json")
    @Produces("application/json")
    public FamiliaArtigo save(FamiliaArtigo familia) {
            
         logger.log(Level.INFO, "Guarda familia de artgio {0}",familia.getFamiliaArtigo());
        try{
            return familiaArtigoService.save(familia);
        }catch (PersistenceException ex){
           logger.log(Level.INFO, "Erro ao guardar familia de artgio {0}",familia.getFamiliaArtigo());
            throw new WebApplicationException(Response.Status.BAD_REQUEST);
        }
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Long id) {
       logger.log(Level.INFO, "Eliminar familia de artgio com o id {0}",id);
        try{
            familiaArtigoService.delete(id);
        }catch (IllegalArgumentException e){
             logger.log(Level.INFO, "Erro ao eliminar familia com o id {0}",id);
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
    }


    @PUT
    @Consumes("application/json")
    @Produces("application/json")
    public FamiliaArtigo update(FamiliaArtigo familia) {
         logger.log(Level.INFO, "Actualizar familia de artgio {0}",familia.getFamiliaArtigo());
        try{
            return familiaArtigoService.update(familia);
        }catch (PersistenceException ex){
             logger.log(Level.INFO, "Erro ao actualizar familia de artgio  {0}",familia.getFamiliaArtigo());
            throw new WebApplicationException(Response.Status.BAD_REQUEST);
        }
    }
    
}
