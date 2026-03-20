package ecommerce.repository;

import ecommerce.dto.ArtigoDTO;
import ecommerce.dto.ArtigoRecord;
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
import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

@ApplicationScoped

public class ArtigoRepository {

    private static final Logger logger = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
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
    public void delete(Long id) {
        logger.log(Level.INFO, "Eliminar artigo com o id{0}", id);
        var artigo = findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Id inválido:" + id));
        em.remove(artigo);
    }

    public Optional<Artigo> findById(Long id) {
        logger.log(Level.INFO, "buscar artigo pelo id {0}", id);
        return Optional.ofNullable(em.find(Artigo.class, id));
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
        return em.createQuery("SELECT a FROM Artigo a ORDER BY a.nomeArtigo", Artigo.class).getResultList();

    }

    public List<Artigo> findAllComCampos() {
        return em.createQuery("SELECT a.nomeArtigo, a.precoArtigo, a.stockArtigo FROM Artigo a", Artigo.class).getResultList();

    }

    public Artigo findArtigoPorNome() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.nomeArtigo='Mirangolo'", Artigo.class).getSingleResult();

    }

    public List<Artigo> findArtigoPrecoMenorQue1000() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.precoArtigo <  1000", Artigo.class).getResultList();

    }

    public List<Artigo> findArtigoPrecoEntre500e2000() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.precoArtigo >= 500 AND 2000", Artigo.class).getResultList();

    }

    public List<Artigo> findArtigoNomeComecaComMira() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.nomeArtigo LIKE 'Mira%'", Artigo.class).getResultList();

    }

    public List<Artigo> findArtigoNomeContemAngo() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.nomeArtigo LIKE '%ango%'", Artigo.class).getResultList();

    }

    public List<Artigo> findArtigoSemPreco() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.precoArtigo ", Artigo.class).getResultList();

    }

    public Long findArtigoQuantos() {
        return (Long) em.createQuery("SELECT COUNT(a) FROM Artigo a").getSingleResult();

    }

    public Long findArtigoMediaPreco() {
        return (Long) em.createQuery("SELECT AVG(a.precoArtigo) FROM Artigo a").getSingleResult();

    }

    public List<Artigo> findArtigoPorFamilia() {
        return em.createQuery("SELECT a.familiaArtigo, COUNT(a) FROM Artigo a GROUP By a.familiaArtigo").getResultList();

    }

    public List<Artigo> findArtigoPorFamiliaI() {
        return em.createQuery("SELECT f, COUNT(a) FROM Artigo a JOIN a.familiaArtigo f GROUP By a.familiaArtigo").getResultList();

    }

    public List<Artigo> findArtigoMediaPrecoMaiorDe300000() {
        return em.createQuery("SELECT a.familiaArtigo, AVG(a.precoArtigo) FROM Artigo a GROUP By a.familiaArtigo HAVING AVG(a.precoArtigo) > 300000 ").getResultList();

    }

    public List<ArtigoDTO> listaArtigos() {
        return em.createQuery("SELECT NEW ecommerce.dto.ArtigoDTO(a.idArtigo, a.nomeArtigo, a.precoArtigo, a.stockArtigo, f.familiaArtigo) FROM Artigo a JOIN a.familiaArtigo f ", ArtigoDTO.class).getResultList();
    }
    
    public List<ArtigoRecord> listaVarianteArtigos() {
        return em.createQuery("SELECT NEW ecommerce.dto.ArtigoRecord(a.idArtigo, a.nomeArtigo, a.precoArtigo, a.stockArtigo, f.familiaArtigo) FROM Artigo a JOIN a.familiaArtigo f ", ArtigoRecord.class).getResultList();
    }


  

    public List<Artigo> findArtigoPrecoMaiorQueMedia() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.precoArtigo > (SELECT AVG(ax.precoArtigo) FROM Artigo ax) ").getResultList();

    }

    public List<Artigo> findArtigoCompradosNosUltimos365() {
        return em.createQuery("SELECT a FROM Artigo a WHERE NOT EXISTS (SELECT 1 FROM ItemPedido it WHERE a.idArtigo = it.idArtigo AND it.pedido.dataPedido >= CURRENT_DATE - 365)").getResultList();

    }

    public List<Artigo> findArtigoCompradosEmMaiDeQuatroUnidades() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.idArtigo = ANY (SELECT it.idArtigo FROM ItemPedido it WHERE it.quantidadeArtigo >=4) ").getResultList();

    }

    public List<Artigo> findArtigoEPreco() {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.precoArtigo < ALL (SELECT ax.precoArtigo FROM Artigo ax WHERE ax.familiaArtigo.idFamiliaArtigo = 4 )").getResultList();

    }

    public List<Artigo> findArtigoEPreco(Long idFamilia) {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.precoArtigo < ALL (SELECT ax.precoArtigo FROM Artigo ax WHERE ax.familiaArtigo.idFamiliaArtigo = : familia )")
                .setParameter("familia", idFamilia)
                .getResultList();

    }

    public List<Artigo> listaArtigoFamiliaPreco(String familia, Double preco) {
        return em.createQuery("SELECT a FROM Artigo a WHERE a.precoArtigo = >:preco AND a.familiaArtigo.familiaArtigo =: familia ")
                .setParameter("preco", preco)
                .setParameter("familia", familia)
                .getResultList();

    }

    /*
      
      Find distinct category IDs of products that appear in the OrderDetails table.

Query:

SELECT DISTINCT CategoryID
FROM Products 
WHERE ProductID = ANY (SELECT ProductID 
                       FROM OrderDetails);
      
      
    Example 2 : Find product names with a quantity of 9 in the OrderDetails table.

Query:

SELECT ProductName
FROM Products
WHERE ProductID = ANY (SELECT ProductID
                       FROM OrderDetails
                       WHERE Quantity = 9);
      
      
   private static void executeQuery() {
      System.out.println("-- finding OrderItem which have qty > ALL inventories qty --");
      EntityManager em = entityManagerFactory.createEntityManager();
      Query query = em.createQuery("SELECT o FROM OrderItem o"
              + " WHERE o.quantity > ALL (SELECT p.quantity from ProductInventory p"
              + " WHERE p.productName= o.productName)");
      List<OrderItem> resultList = query.getResultList();
      resultList.forEach(System.out::println);
      em.close();
  }

  private static void executeQuery2() {
      System.out.println("-- finding OrderItem which have qty > ANY inventories qty --");
      EntityManager em = entityManagerFactory.createEntityManager();
      Query query = em.createQuery("SELECT o FROM OrderItem o"
              + " WHERE o.quantity > ANY (SELECT p.quantity from ProductInventory p"
              + " WHERE p.productName= o.productName)");
      List<OrderItem> resultList = query.getResultList();
      resultList.forEach(System.out::println);
      em.close();
  }
      
      
    
    SELECT e FROM Employee e
WHERE e.salary > (SELECT avg(f.salary) FROM Employee f)
    
    
    "select e from Employee e 
    where e.basicSalary = (select max(emp.basicSalary) from Employee emp
    
    Employees working in departments with more than 10 employees.

"select e from Employee e where e.department.id in 
   (select d.id from Department d where size(d.employees) > 10)"
    
    
    
    Employees who have received at least one bonus.

Remark: Employee-Bonus entities have -> One-To-Many Relationship

" select e from Employee e where exists 
   (select b from Bonus b where b.employee = e) "
    
    
    Fetch products supplied by suppliers with a 5-star rating:

Remark: Supplier-Product entities have One-To-Many relationship

"select p from Product p where p.supplier.id in 
    (select s.id from Supplier s where s.rating = 5)"
    System.out.println("-- Dept having AVG salaries greater than net AVG salary --");
      Query query = em.createQuery(
              "SELECT e.dept, AVG(e.salary) FROM Employee e GROUP BY e.dept HAVING AVG(e.salary) > "
                      + "(SELECT AVG(e2.salary) FROM Employee e2)");
     */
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
