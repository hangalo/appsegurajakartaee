/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ecommerce.entidades.tu;

import ecommerce.entidades.Pedido;
import ecommerce.repository.PedidoRepository;
import jakarta.inject.Inject;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 *
 * @author informatica
 */
public class PedidoTest {

    @Inject
    private PedidoRepository pedidoRepository;

    @BeforeAll
    public static void setUpClass() {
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
       List <Pedido> pedidos = pedidoRepository.listaPedidoItemsI();
       for(Pedido p: pedidos){
       
        System.out.println("Cliente"+p.getCliente().getNomeCliente());
       
       }
        
    }*/

}
