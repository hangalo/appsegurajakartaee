
package ecommerce.repository;

import ecommerce.entidades.Cliente;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class ClienteRepository {
    
       @PersistenceContext(unitName = "ecommercesysPU")
    private EntityManager em;
    
    
    
    public List<Cliente> findByNome( String valor) {
        return em.createQuery("SELECT c FROM Cliente c WHERE c.nomeCliente LIKE :nome OR c.sobrenomeCliente LIKE :sobrenome ORDER BY c.nomeCliente ASC", Cliente.class)
                .setParameter("nome", "%" + valor + "%")
                .setParameter("sobrenome", "%" + valor + "%")
                .setMaxResults(20)
                .getResultList();
    }
}
