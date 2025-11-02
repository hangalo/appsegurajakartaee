
package ecommerce.service;

import ecommerce.dto.ArtigoDTO;
import ecommerce.entidades.Artigo;
import ecommerce.entidades.FamiliaArtigo;
import ecommerce.repository.ArtigoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class ArtigoService {
     @Inject
    private ArtigoRepository artigoRepository;
     
       @Transactional
    public Artigo save(Artigo artigo) {
        artigoRepository.save(artigo);
        return artigo;
    }

   @Transactional
    public void delete(Artigo artigo) {
       artigoRepository.delete(artigo);
    }

    @Transactional
    public Artigo update(Artigo artigo) {
        artigoRepository.update(artigo);
        return artigo;
    }
     
     

    public Artigo getArtigoById(long id) {
        return artigoRepository.findOneById(id);
    }

    public Artigo getArtigo(Long Id) {
          return artigoRepository.getArtigo(Id);
    }
  

  
    
     public List<ArtigoDTO> listaArtigos() {
     
        return artigoRepository.listaArtigos();
     }

    public List<Artigo> buscaArtigosPorFamilia(FamiliaArtigo familiaArtigo) {
     
        return artigoRepository.buscaArtigosPorFamilia(familiaArtigo);
    }

 

    
    
      public List<Artigo> findAll() {
        return artigoRepository.findAll();
    }
    
}
