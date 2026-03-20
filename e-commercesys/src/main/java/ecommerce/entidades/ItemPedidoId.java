package ecommerce.entidades;

import java.io.Serializable;
import java.util.Objects;

public class ItemPedidoId implements Serializable{

    public Long idArtigo;
    public Long numeroPedido;
    
   

    public ItemPedidoId() {
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final ItemPedidoId other = (ItemPedidoId) obj;
        if (!Objects.equals(this.idArtigo, other.idArtigo)) {
            return false;
        }
        return Objects.equals(this.numeroPedido, other.numeroPedido);
    }
}
