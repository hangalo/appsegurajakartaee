package ecommerce.beans;

import ecommerce.entidades.Pedido;
import ecommerce.service.PedidoService;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import java.io.Serializable;

@Named(value = "pedidoBean")
@SessionScoped
public class PedidoBean implements Serializable {

    @Inject
    PedidoService pedidoService;
    
    private Pedido pedido= new Pedido();

    public void registarPedido() {
        this.pedidoService.save(this.pedido);
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

}
