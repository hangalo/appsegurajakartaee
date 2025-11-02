
package ecommerce.beans;

import ecommerce.entidades.Cliente;
import ecommerce.service.ClienteService;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Named(value = "clienteBean")
@ViewScoped
public class ClienteBean implements Serializable {
    
    @Inject
    ClienteService clienteService;
    private List<Cliente> clientesPesquisados = new  ArrayList<>();
    private String valorBuscaCliente;

    public List<Cliente> getClientesPesquisados() {
        return clientesPesquisados;
    }

    public void setClientesPesquisados(List<Cliente> clientesPesquisados) {
        this.clientesPesquisados = clientesPesquisados;
    }

    public String getValorBuscaCliente() {
        return valorBuscaCliente;
    }

    public void setValorBuscaCliente(String valorBuscaCliente) {
        this.valorBuscaCliente = valorBuscaCliente;
    }
    

    
    
    
    public void pesquisaClienteParaPedido() {
        clientesPesquisados = clienteService.findByNome(valorBuscaCliente);
    }
    
}
