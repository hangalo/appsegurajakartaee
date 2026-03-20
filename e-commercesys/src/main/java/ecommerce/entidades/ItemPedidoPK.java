package ecommerce.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ItemPedidoPK implements Serializable {
    @Column(name = "numero_pedido")
    private Long numeroPedido;
    @Column(name = "id_artigo")
    private Long idArtigo;
    
    
    public ItemPedidoPK() {
    }

    public Long getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(Long numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Long getIdArtigo() {
        return idArtigo;
    }

    public void setIdArtigo(Long idArtigo) {
        this.idArtigo = idArtigo;
    }

   
    
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 47 * hash + Objects.hashCode(this.numeroPedido);
        hash = 47 * hash + Objects.hashCode(this.idArtigo);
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
        final ItemPedidoPK other = (ItemPedidoPK) obj;
        if (!Objects.equals(this.numeroPedido, other.numeroPedido)) {
            return false;
        }
        return Objects.equals(this.idArtigo, other.idArtigo);
    }

    
    
    

}
