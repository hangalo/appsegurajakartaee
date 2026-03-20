
package ecommerce.beans.api.resource;

import ecommerce.entidades.Cliente;
import ecommerce.service.ClienteService;
import jakarta.inject.Inject;
import jakarta.persistence.PersistenceException;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


@Path("clientes")
public class ClienteResource {
    private final Logger logger = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());

    @Inject
    private ClienteService clienteService;
    
    

    @GET
    @Path("{id}")
    @Produces("application/json")
    public Cliente findCliente(@PathParam("id") Long id) {
        logger.log(Level.INFO, "Buscar cliente pelo id {0}", id);
        return clienteService.findById(id).orElseThrow(() -> new WebApplicationException(Response.Status.NOT_FOUND));
    }

    @GET
    @Produces("application/json")
    public List<Cliente> findAll() {
        logger.info("Lista todos os clientes");
        return clienteService.findAll();
    }

    @POST
    @Consumes("application/json")
    @Produces("application/json")
    public Cliente save(Cliente cliente) {
        logger.log(Level.INFO, "Guardar cliente {0}", cliente.getNomeCliente());
        try{
            return clienteService.save(cliente);
        }catch (PersistenceException ex){
            logger.log(Level.INFO, "Erro ao guardar cliente {0}", cliente.getNomeCliente());
            throw new WebApplicationException(Response.Status.BAD_REQUEST);
        }
    }

    @DELETE
    @Path("{id}")
    public void delete(@PathParam("id") Long id) {
        logger.log(Level.INFO, "Eliminar cliente com o id {0}", id);
        try{
            clienteService.delete(id);
        }catch (IllegalArgumentException e){
            logger.log(Level.INFO, "Erro ao eliminar cliente com o id {0}", id);
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
    }


    @PUT
    @Consumes("application/json")
    @Produces("application/json")
    public Cliente update(Cliente cliente) {
        logger.log(Level.INFO, "Actualizar cliente {0}", cliente.getNomeCliente());
        try{
            return clienteService.update(cliente);
        }catch (PersistenceException ex){
            logger.log(Level.INFO, "Erro ao actualizar artigo {0}", cliente.getNomeCliente());
            throw new WebApplicationException(Response.Status.BAD_REQUEST);
        }
    } 
}
