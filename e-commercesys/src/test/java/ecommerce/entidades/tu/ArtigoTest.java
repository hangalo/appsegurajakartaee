/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ecommerce.entidades.tu;

import ecommerce.repository.ArtigoRepository;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


/**
 *
 * @author informatica
 */

public class ArtigoTest {
   
    
    public EntityManagerProvider provider = EntityManagerProvider.withUnit("ecommercesysPU");
    public ArtigoTest() {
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
    
    
/*    @Test
    public void testSavingNewCustomer() {
        this.provider.begin();
        this.provider.em().persist(new Customer("John", "Duke", LocalDate.of(2000, 12, 12)));
        this.provider.em().persist(new Customer("Foo", "Bar", LocalDate.of(2000, 12, 12)));
        this.provider.em().persist(new Customer("Paul", "One", LocalDate.of(2000, 12, 12)));

        List<Customer> resultList = this.provider.em().createQuery("SELECT c FROM Customer c", Customer.class).getResultList();

        assertEquals(3, resultList.size());

        for (Customer resultCustomer : resultList) {
            assertNotNull(resultCustomer.getId());
        }

        this.provider.commit();
    }*/
    
}
