package ecommerce.repository;

import ecommerce.entidades.Pedido;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
@ApplicationScoped
public class PedidoRepository {

    @PersistenceContext(unitName = "ecommercesysPU")
    private EntityManager em;

    @Transactional
    public Pedido save(Pedido pedido) {
        em.persist(pedido);
        em.flush();
        return pedido;

    }

    @Transactional
    public void delete(Pedido pedido) {
        Query query = em.createQuery("DELETE FROM Pedido p WHERE p.numeroPedido = :numeroPedido");
        query.setParameter("numeroPedido", pedido.getNumeroPedido());
        query.executeUpdate();
    }

    @Transactional
    public Pedido update(Pedido pedido) {

        em.merge(pedido);
        return pedido;

    }

    public Long ultimoPedido() {
        Query query = em.createQuery("SELECT MAX(p.numeroPedido) FROM Pedido p");
        return Long.valueOf(query.getSingleResult().toString());

    }
}
