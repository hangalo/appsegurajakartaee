
package ecommerce.beans.api.resource;

import ecommerce.dto.ArtigoDTO;
import ecommerce.entidades.Artigo;
import ecommerce.service.ArtigoService;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceException;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


@Path("artigos")
public class ArtigoResource {
    private final Logger logger = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

    @Inject
    private ArtigoService artigoService;

    @GET
    @Path("{id}")
    @Produces("application/json")
    public Artigo findArtigo(@PathParam("id") Long id) {
        logger.log(Level.INFO, "Buscar artigo pelo id {0}", id);
        return artigoService.findById(id).orElseThrow(() -> new WebApplicationException(Response.Status.NOT_FOUND));
    }

    @GET
    @Produces("application/json")
    public List<ArtigoDTO> findAll() {
        logger.info("Mostra todos os produtos");
        return artigoService.listaArtigos();
    }

    @POST
    @Consumes("application/json")
    @Produces("application/json")
    public Artigo save(Artigo artigo) {
        logger.log(Level.INFO, "Guardar artigo {0}", artigo.getNomeArtigo());
        try{
            return artigoService.save(artigo);
        }catch (PersistenceException ex){
            logger.log(Level.INFO, "Erro ao guardar artigo {0}", artigo.getNomeArtigo());
            throw new WebApplicationException(Response.Status.BAD_REQUEST);
        }
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Long id) {
        logger.log(Level.INFO, "Eliminar artigo com o id {0}", id);
        try{
            artigoService.delete(id);
        }catch (IllegalArgumentException e){
            logger.log(Level.INFO, "Erro ao eliminar artigo com o id {0}", id);
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
    }


    @PUT
    @Consumes("application/json")
    @Produces("application/json")
    public Artigo update(Artigo artigo) {
        logger.log(Level.INFO, "Actualizar artigo {0}", artigo.getNomeArtigo());
        try{
            return artigoService.update(artigo);
        }catch (PersistenceException ex){
            logger.log(Level.INFO, "Erro ao actualizar artigo {0}", artigo.getNomeArtigo());
            throw new WebApplicationException(Response.Status.BAD_REQUEST);
        }
    } 
}
