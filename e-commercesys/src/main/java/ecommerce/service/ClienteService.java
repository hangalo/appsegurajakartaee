package ecommerce.service;

import ecommerce.entidades.Cliente;
import ecommerce.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;

@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public List<Cliente> findByNome(String valor) {
        return clienteRepository.findByNome(valor);
    }

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente save(Cliente cliente) {

        return clienteRepository.save(cliente);
    }

    public void delete(Long id) {
        clienteRepository.delete(id);

    }

    public Cliente update(Cliente cliente) {
        return clienteRepository.update(cliente);

    }

}
