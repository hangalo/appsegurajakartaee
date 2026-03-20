package ecommerce.service;

import ecommerce.entidades.FamiliaArtigo;
import ecommerce.repository.FamiliaArtigoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class FamiliaArtigoService {

    @Inject
    private FamiliaArtigoRepository familiaArtigoRepository;

    public FamiliaArtigo getFamiliaArtigoId(long id) {
        return familiaArtigoRepository.getById(id);
    }

    public Optional<FamiliaArtigo> findById(Long id) {
        return familiaArtigoRepository.findById(id);
    }

    public List<FamiliaArtigo> findAll() {
        return familiaArtigoRepository.findAll();
    }

    @Transactional
    public FamiliaArtigo save(FamiliaArtigo familia) {
        familiaArtigoRepository.save(familia);
        return familia;
    }

    @Transactional
    public void delete(Long id) {
        familiaArtigoRepository.delete(id);
    }

    @Transactional
    public FamiliaArtigo update(FamiliaArtigo familia) {
        familiaArtigoRepository.update(familia);
        return familia;
    }

}
