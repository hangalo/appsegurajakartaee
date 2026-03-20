
package ecommerce.service;

import ecommerce.entidades.ItemPedido;
import ecommerce.repository.ItemPedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;


@ApplicationScoped
public class ItemPedidoService {
    
     @Inject
    private ItemPedidoRepository itemPedidoRepository;
    
    @Transactional
    public ItemPedido save(ItemPedido itemPedido) {
        itemPedidoRepository.save(itemPedido);
        return itemPedido;
    }

    public void delete(Long id) {
        itemPedidoRepository.delete(id);
    }

    @Transactional
    public ItemPedido update(ItemPedido itemPedido) {
        itemPedidoRepository.update(itemPedido);
        return itemPedido;
    }
}
