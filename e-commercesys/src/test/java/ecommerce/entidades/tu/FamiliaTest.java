/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ecommerce.entidades.tu;

import ecommerce.entidades.FamiliaArtigo;
import ecommerce.repository.ArtigoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


/**
 *
 * @author informatica
 */

public class FamiliaTest {
   
    
  //  public EntityManagerProvider provider = EntityManagerProvider.withUnit("ecommercesysPU");
    
    @PersistenceContext(unitName = "ecommercesysPU")
    private EntityManager em;
    
    public FamiliaTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
        ArtigoRepository artigoRepository = new ArtigoRepository();
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    
    /*
      @Test
    public void listaTudo() {
       List <Artigo> artigos = artigoRepository.findAll();
       for(Artigo a: artigos){
       
        System.out.println("Cliente"+a.getNomeArtigo());
       
       }
        
    }*/
    
   
  ///  @Test
    public void testSavingNewCustomer() {
       
       // this.provider.em().persist(new FamiliaArtigo("Peixe"));       

        List<FamiliaArtigo> resultList = em.createQuery("SELECT f FROM FamiliaArtigo c", FamiliaArtigo.class).getResultList();

        assertEquals(3, resultList.size());

        for (FamiliaArtigo familiaArtigo : resultList) {
            assertNotNull(familiaArtigo.getIdFamiliaArtigo());
        }

       
    }
   
}
