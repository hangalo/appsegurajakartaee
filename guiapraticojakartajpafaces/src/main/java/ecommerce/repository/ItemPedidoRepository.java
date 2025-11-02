package ecommerce.repository;

import ecommerce.entidades.ItemPedido;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class ItemPedidoRepository {

    @PersistenceContext(unitName = "ecommercesysPU")
    private EntityManager em;

    public ItemPedido findById(Long id) {
        return em.find(ItemPedido.class, id);
    }

    public List<ItemPedido> findAll() {
        return em.createQuery("SELECT time FROM ItemPedido item", ItemPedido.class)
                .getResultList();
    }

    public ItemPedido save(ItemPedido itemPedido) {
        em.persist(itemPedido);
        em.flush();
        return itemPedido;

    }

    public void delete(Long id) {

        ItemPedido itemPedido = findById(id);
        if (itemPedido != null) {
            em.remove(itemPedido);
        }

    }

    public ItemPedido update(ItemPedido itemPedido) {

        em.merge(itemPedido);
        return itemPedido;

    }
}
