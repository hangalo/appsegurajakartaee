package ecommerce.repository;

import ecommerce.entidades.Cliente;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TemporalType;
import jakarta.persistence.TypedQuery;
import java.lang.invoke.MethodHandles;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

@ApplicationScoped
public class ClienteRepository {

    private static final Logger logger = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
    @PersistenceContext(unitName = "ecommercesysPU")
    private EntityManager em;

    public List<Cliente> findAll() {
        return em.createQuery("SELECT c FROM Cliente c ", Cliente.class)
                .getResultList();
    }

    public Cliente save(Cliente cliente) {
        logger.log(Level.INFO, "Guardar cliente {0}", cliente.getNomeCliente());
        em.persist(cliente);

        return cliente;
    }

    public Optional<Cliente> findById(Long id) {
       
          logger.log(Level.INFO, "Buscar cliente com o id {0}", id);
        return Optional.ofNullable(em.find(Cliente.class, id));
    }

    public void delete(Long id) {
        
         logger.log(Level.INFO, "Eliminar o cliente com o id {0}", id);
        var cliente = findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Id inválido:" + id));
        em.remove(cliente);
    }

    public Cliente update(Cliente cliente) {
        
         logger.log(Level.INFO, "Actualizar o cliente com  {0}", cliente.getNomeCliente());
        return em.merge(cliente);
    }

    public List<Cliente> findClientesComAlgumPedido() {
        return em.createQuery("SELECT c FROM Cliente c WHERE EXISTS (SELECT p.cliente FROM Pedido p WHERE c.idCliente = p.cliente.idCliente)", Cliente.class)
                .getResultList();
    }

    public List<Cliente> findByNome(String valor) {
        return em.createQuery("SELECT c FROM Cliente c WHERE c.nomeCliente LIKE :nome OR c.sobrenomeCliente LIKE :sobrenome ORDER BY c.nomeCliente ASC", Cliente.class)
                .setParameter("nome", "%" + valor + "%")
                .setParameter("sobrenome", "%" + valor + "%")
                .setMaxResults(20)
                .getResultList();
    }

    public List<Cliente> buscaClientePeloNomeNascimento(String nome, Date nascimento) {
        TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c WHERE c.nomeCliente LIKE :nome OR c.sobrenomeCliente LIKE :sobrenome AND c.dataNascimento = : nascimento", Cliente.class);
        query.setParameter("nome", "%" + nome + "%");
        query.setParameter("sobrenome", "%" + nome + "%");
        query.setParameter("nascimento", nascimento, TemporalType.DATE);
        return query.getResultList();
    }

    private void todosClientes() {
        System.out.println("-- todos Clientes--");
        TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente ec", Cliente.class);
        List<Cliente> resultList = query.getResultList();
        resultList.forEach(System.out::println);
    }

}
