
package ecommerce.service;

import ecommerce.entidades.Cliente;
import ecommerce.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class ClienteService {
    
      @Inject
    private ClienteRepository clienteRepository;
    
    public List<Cliente> findByNome(String valor) {
        return clienteRepository.findByNome(valor);
    }
}
