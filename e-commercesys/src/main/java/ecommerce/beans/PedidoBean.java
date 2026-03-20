package ecommerce.beans;

import ecommerce.entidades.Pedido;
import ecommerce.service.PedidoService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.List;

@Named(value = "pedidoBean")
@SessionScoped
public class PedidoBean implements Serializable {

    @Inject
    PedidoService pedidoService;
    
    private Pedido pedido= new Pedido();
      private List<Pedido> pedidos;
    
    @PostConstruct
    public void init() {
        pedidos = pedidoService.findAll();
    } 
    
    
    
    public void registarPedido() {
        this.pedidoService.save(this.pedido);
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
    
    

}
