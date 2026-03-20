package ecommerce.service;

import ecommerce.entidades.Pedido;
import ecommerce.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    @Transactional
    public Pedido save(Pedido pedido) {
        pedidoRepository.save(pedido);
        return pedido;
    }

    @Transactional
    public void delete(Pedido pedido) {
        pedidoRepository.delete(pedido);
    }

    @Transactional
    public Pedido update(Pedido pedido) {
        pedidoRepository.update(pedido);
        return pedido;
    }

    public Long ultimoPedido() {
        return pedidoRepository.ultimoPedido();
    }
    
     
      public List<Pedido> findAll() {
        return pedidoRepository.listaPedidoItemsI();
    }
}
