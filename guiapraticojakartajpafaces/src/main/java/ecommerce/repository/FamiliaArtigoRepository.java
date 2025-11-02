
package ecommerce.repository;

import ecommerce.entidades.FamiliaArtigo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class FamiliaArtigoRepository {
     @PersistenceContext(unitName = "ecommercesysPU")
    private EntityManager em;

    @Transactional
    public FamiliaArtigo save(FamiliaArtigo familia) {
        em.persist(familia);
        em.flush();
        return familia;

    }

    @Transactional
    public FamiliaArtigo update(FamiliaArtigo familia) {
        em.merge(familia);
        em.flush();
        return familia;

    }

    @Transactional
    public void delete(Long id) {
       FamiliaArtigo familia = findById(id);
        if (familia != null) {
            em.remove(familia);
        }

    }

     @Transactional
    public void delete(FamiliaArtigo familia) {
        Query query = em.createQuery("DELETE FROM FamiliaArtigo fa WHERE fa.idFamiliaArtigo = :idFamiliaArtigo");
        query.setParameter("idFamiliaArtigo", familia.getIdFamiliaArtigo());
        query.executeUpdate();
    }
    
    public FamiliaArtigo findById(Long id) {
        return em.find(FamiliaArtigo.class, id);
    }

    public List<FamiliaArtigo> findAll() {
        return em.createQuery("SELECT f FROM FamiliaArtigo f", FamiliaArtigo.class).getResultList();

    }

  



}
