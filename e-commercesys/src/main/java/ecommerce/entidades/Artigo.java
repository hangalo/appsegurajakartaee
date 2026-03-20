package ecommerce.entidades;

import ecommerce.dto.ArtigoRecord;
import ecommerce.dto.ArtigoVendasDTO;
import jakarta.json.bind.annotation.JsonbNumberFormat;
import jakarta.json.bind.annotation.JsonbPropertyOrder;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.json.bind.config.PropertyOrderStrategy;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.SqlResultSetMappings;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@SqlResultSetMappings({
    @SqlResultSetMapping(
            name = "ArtigoFamiliaMapping", classes = {
                @ConstructorResult(
                        targetClass = ArtigoRecord.class,
                        columns = {
                            @ColumnResult(name = "id_artigo", type = Integer.class),
                            @ColumnResult(name = "nome_artigo", type = String.class),
                            @ColumnResult(name = "preco_artigo", type = Double.class),
                            @ColumnResult(name = "familia_artigo", type = String.class)

                        }
                )

            }
    ),

    @SqlResultSetMapping(
            name = "ArtigoEstatisticaMapping", classes = {
                @ConstructorResult(
                        targetClass = ArtigoVendasDTO.class,
                        columns = {
                            @ColumnResult(name = "nome_artigo", type = String.class),
                            @ColumnResult(name = "totalvendas", type = Double.class),}
                )

            }
    )

})
@JsonbPropertyOrder(PropertyOrderStrategy.LEXICOGRAPHICAL)
@Entity

@NamedQueries({
    @NamedQuery(name = "Artigo.precosNumIntervalo", query = "SELECT a FROM Artigo a WHERE a.precoArtigo BETWEEN :min AND :max ORDER BY a.nomeArtigo"),
    @NamedQuery(name = "Artigo.buscaPeloNome", query = "SELECT a FROM Artigo a WHERE a.nomeArtigo LIKE :nome"),})

@Table(name = "artigo")
public class Artigo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_artigo")
    private Long idArtigo;
    @Column(name = "nome_artigo")
    @NotNull(message = "{obrigatorio}")
    private String nomeArtigo;
    @Column(name = "descricao_artigo")
    private String descricaoArtigo;
    @NotNull(message = "{obrigatorio}")
    @JsonbNumberFormat("#0.00")
    @Column(name = "preco_artigo")
    private Double precoArtigo;
    @NotNull(message = "{obrigatorio}")
    @Column(name = "stock_artigo")
    private Integer stockArtigo;
    @Version
    @JsonbTransient
    @Column(name = "version")
    private int version;

   
   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_familia_artigo", referencedColumnName = "id_familia_artigo")
    
    private FamiliaArtigo familiaArtigo;
  
    @OneToMany(mappedBy = "artigo", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    List<ItemPedido> items;

    @ManyToMany(mappedBy = "artigos", fetch = FetchType.LAZY)
    private List<Pedido> pedidos = new ArrayList<>();

    public Artigo() {
    }

    public Artigo(Long idArtigo, String nomeArtigo, String descricaoArtigo, Double precoArtigo, Integer stockArtigo, FamiliaArtigo familiaArtigo) {
        this.idArtigo = idArtigo;
        this.nomeArtigo = nomeArtigo;
        this.descricaoArtigo = descricaoArtigo;
        this.precoArtigo = precoArtigo;
        this.stockArtigo = stockArtigo;
        this.familiaArtigo = familiaArtigo;
    }

    public Long getIdArtigo() {
        return idArtigo;
    }

    public void setIdArtigo(Long idArtigo) {
        this.idArtigo = idArtigo;
    }

    public String getNomeArtigo() {
        return nomeArtigo;
    }

    public void setNomeArtigo(String nomeArtigo) {
        this.nomeArtigo = nomeArtigo;
    }

    public String getDescricaoArtigo() {
        return descricaoArtigo;
    }

    public void setDescricaoArtigo(String descricaoArtigo) {
        this.descricaoArtigo = descricaoArtigo;
    }

    public Double getPrecoArtigo() {
        return precoArtigo;
    }

    public void setPrecoArtigo(Double precoArtigo) {
        this.precoArtigo = precoArtigo;
    }

    public Integer getStockArtigo() {
        return stockArtigo;
    }

    public void setStockArtigo(Integer stockArtigo) {
        this.stockArtigo = stockArtigo;
    }

    public FamiliaArtigo getFamiliaArtigo() {
        return familiaArtigo;
    }

    public void setFamiliaArtigo(FamiliaArtigo familiaArtigo) {
        this.familiaArtigo = familiaArtigo;
    }

    public List<ItemPedido> getItems() {
        return items;
    }

    public void setItems(List<ItemPedido> items) {
        this.items = items;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 41 * hash + Objects.hashCode(this.idArtigo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Artigo other = (Artigo) obj;
        return Objects.equals(this.idArtigo, other.idArtigo);
    }

    @Override
    public String toString() {
        return this.nomeArtigo;
    }

}
