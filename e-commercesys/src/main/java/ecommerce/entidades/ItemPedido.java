package ecommerce.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.io.Serializable;
import java.util.Objects;

@Entity
@IdClass(value = ItemPedidoId.class)
@Table(name = "item_pedido")
public class ItemPedido implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id_artigo")
    private Long idArtigo;
    @Id
    @Column(name = "numero_pedido")
    private Long numeroPedido;

    @Column(name = "preco_artigo")
    private Double precoArtigo;
    @Column(name = "quantidade_artigo")
    private Integer quantidadeArtigo;
    @Version
    @Column(name = "version")
    private int version;
    @ManyToOne(fetch = FetchType.LAZY)
    @PrimaryKeyJoinColumn(name = "numero_pedido", referencedColumnName = "numero_pedido")
    Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @PrimaryKeyJoinColumn(name = "id_artigo", referencedColumnName = "id_artigo")
    Artigo artigo;

    public ItemPedido() {
    }

    public ItemPedido(Long idArtigo, Double precoArtigo, Integer quantidadeArtigo) {
        this.idArtigo = idArtigo;
        this.precoArtigo = precoArtigo;
        this.quantidadeArtigo = quantidadeArtigo;
    }

    public Long getIdArtigo() {
        return idArtigo;
    }

    public void setIdArtigo(Long idArtigo) {
        this.idArtigo = idArtigo;
    }

    public Long getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(Long numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Double getPrecoArtigo() {
        return precoArtigo;
    }

    public void setPrecoArtigo(Double precoArtigo) {
        this.precoArtigo = precoArtigo;
    }

    public Integer getQuantidadeArtigo() {
        return quantidadeArtigo;
    }

    public void setQuantidadeArtigo(Integer quantidadeArtigo) {
        this.quantidadeArtigo = quantidadeArtigo;
    }

    public void decrementaQuantidade() {
        this.quantidadeArtigo--;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Artigo getArtigo() {
        return artigo;
    }

    public void setArtigo(Artigo artigo) {
        this.artigo = artigo;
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
        hash = 17 * hash + Objects.hashCode(this.idArtigo);
        hash = 17 * hash + Objects.hashCode(this.numeroPedido);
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
        final ItemPedido other = (ItemPedido) obj;
        if (!Objects.equals(this.idArtigo, other.idArtigo)) {
            return false;
        }
        return Objects.equals(this.numeroPedido, other.numeroPedido);
    }

    @Override
    public String toString() {
        return "ItemPedido{" + "idArtigo=" + idArtigo + ", numeroPedido=" + numeroPedido + ", precoArtigo=" + precoArtigo + ", quantidadeArtigo=" + quantidadeArtigo + ", pedido=" + pedido + ", artigo=" + artigo + '}';
    }
    
    

}
