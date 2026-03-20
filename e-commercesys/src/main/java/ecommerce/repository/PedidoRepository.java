package ecommerce.repository;

import ecommerce.entidades.Pedido;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.util.List;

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

    public List<Pedido> listaPedidoItems() {
        TypedQuery<Pedido> consulta = em.createQuery("SELECT distinct p FROM Pedido p", Pedido.class);
        consulta.setHint("jakarta.persistence.loadgraph", em.getEntityGraph("graph.Pedido.items"));
        return consulta.getResultList();

    }

    public List<Pedido> listaPedidoItemsI() {
        EntityGraph<Pedido> graph = em.createEntityGraph(Pedido.class);
        graph.addAttributeNodes("items");
        TypedQuery<Pedido> typedQuery = em.createQuery("SELECT distinct p  FROM Pedido p JOIN p.items it", Pedido.class);
        typedQuery.setHint("jakarta.persistence.loadgraph", graph);
        return typedQuery.getResultList();

    }

    public List<Pedido> findPedidoSemItens() {
        return em.createQuery("SELECT p FROM Pedido  p WHERE p.items is not empty", Pedido.class).getResultList();

    }

    public Pedido findPedidoDoCliente(Long pedidoCliente) {
        return em.createQuery("SELECT c FROM Cliente  c WHERE :pedido MEMBER OF c.pedidos", Pedido.class)
                .setParameter("pedido", pedidoCliente).getSingleResult();

    }

    public List<Pedido> findPedidoListados() {
        return em.createQuery("SELECT p FROM Pedido  p WHERE p.numeroPedido IN (1001, 1009, 2000, 3010)", Pedido.class).getResultList();

    }

    public Pedido findPedido20102(Long pedidoCliente) {
        return em.createQuery("SELECT c FROM Cliente  c WHERE '20102' MEMBER OF c.pedidos", Pedido.class).getSingleResult();

    }

    public Pedido findPedidoComProdutoCaro() {
        return em.createQuery("SELECT MAX(at.precoArtigo) FROM Pedido pd JOIN pd.items it JOIN it.artigo at JOIN pd.cliente WHERE pd.dataPedido ='2025-11-11' AND pd.cliente.nomeCliente ='Alássio Hangalo'", Pedido.class).getSingleResult();

    }

    public List<Pedido> findPedidoEClientes() {
        return em.createQuery("SELECT c, p FROM Cliente c INNER JOIN c.pedidos p ", Pedido.class).getResultList();

    }

    public List<Pedido> findPedidoQuantidadeItem() {
        return em.createQuery("SELECT p FROM Pedido p INNER JOIN p.items.artigo").getResultList();

    }

    public List<Pedido> findNumeroPedidosPorCliente() {
        return em.createQuery("SELECT p.cliente, COUNT(p) FROM Pedido p  GROUP By p.cliente").getResultList();

    }

    /*
     
     Find the OrderIDs where the maximum quantity in the order exceeds the average quantity of all orders.

SELECT OrderID
FROM OrderDetails
GROUP BY OrderID
HAVING MAX(Quantity) > ALL (SELECT AVG(Quantity) 
                            FROM OrderDetails 
                            GROUP BY OrderID);
     */
}
