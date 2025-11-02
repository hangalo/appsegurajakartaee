package ecommerce.repository;

import ecommerce.dto.ArtigoDTO;
import ecommerce.dto.ArtigoVendasDTO;
import ecommerce.entidades.Artigo;
import ecommerce.entidades.FamiliaArtigo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped

public class ArtigoRepository {

    @PersistenceContext(unitName = "ecommercesysPU")
    private EntityManager em;

    @Transactional
    public Artigo save(Artigo artigo) {
        em.persist(artigo);
        em.flush();
        return artigo;

    }

    @Transactional
    public Artigo update(Artigo artigo) {
        em.merge(artigo);
        em.flush();
        return artigo;

    }
 

    @Transactional
    public void delete(Artigo artigo) {
        Query query = em.createQuery("DELETE FROM Artigo a WHERE a.idArtigo = :idArtigo");
        query.setParameter("idArtigo", artigo.getIdArtigo());
        query.executeUpdate();
    }

    
     public Artigo findOneById(Long idArtigo) {
        return em.createQuery("SELECT a.idArtigo FROM Artigo a WHERE a.idArtigo = :idArtigo", Artigo.class)
                .setParameter("idArtigo", idArtigo).getSingleResult();

    }
         
     
     
    public List<Artigo> findAll() {
        return em.createQuery("SELECT a FROM Artigo a", Artigo.class).getResultList();

    }
    
    
    public List<ArtigoDTO> listaArtigos() {

        return em.createNativeQuery("SELECT new ecommerce.dto.ArtigoDTO("
                + "a.idArtigo, a.nomeArtigo, a.stockArtigo, f.familiaArtigo f "
                + "FROM FamiliaArtigo f JOIN FETCH f.artigos a )", ArtigoDTO.class).getResultList();
    }
    
 
    public Artigo getArtigo(Long Id) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Artigo> cq = cb.createQuery(Artigo.class);
        Root<Artigo> artigo = cq.from(Artigo.class);
        cq.select(artigo);
        cq.where(cb.equal(artigo.get("idArtigo"), Id));
        return em.createQuery(cq).getSingleResult();
    }

  


    public List<ArtigoVendasDTO> totalVendasPorArtigo() {
        return em.createNativeQuery("SELECT a.nome_artigo, SUM(ip.preco_item) As totalvendas "
                + "FROM item_pedido ip INNER JOIN artigo a ON ip.id_artigo = a.id_artigo"
                + " INNER JOIN pedido p  ON ip.numero_pedido = p.numero_pedido "
                + "GROUP BY a.nome_artigo", "ArtigoEstatisticaMapping").getResultList();
    }

    public List<Artigo> buscaArtigosPorFamilia(FamiliaArtigo familiaArtigo) {
        Query query = em.createQuery("SELECT a FROM Artigo a WHERE a.familiaArtigo =:familiaArtigo");
        query.setParameter("familiaArtigo", familiaArtigo);
        return query.getResultList();
    }

}
