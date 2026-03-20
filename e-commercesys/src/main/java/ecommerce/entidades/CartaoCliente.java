package ecommerce.entidades;

import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "cartao_cliente")
public class CartaoCliente implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonbProperty("N.º do cartão")
    @Column(name = "id_cartao_cliente")
    private Integer idCartao;
    @JsonbProperty("Data de emissão")
    @Column(name = "data_emissao")
    private LocalDate dataEmissao;
    @Version
    @JsonbTransient
    @Column(name = "version")
    private int version;
    @OneToOne

    @JsonbTransient
    @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")
    private Cliente cliente;

    public CartaoCliente() {
    }

    public CartaoCliente(Integer idCartao, LocalDate dataEmissao, Cliente cliente) {
        this.idCartao = idCartao;
        this.dataEmissao = dataEmissao;
        this.cliente = cliente;
    }

    public Integer getIdCartao() {
        return idCartao;
    }

    public void setIdCartao(Integer idCartao) {
        this.idCartao = idCartao;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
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
        hash = 31 * hash + Objects.hashCode(this.idCartao);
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
        final CartaoCliente other = (CartaoCliente) obj;
        return Objects.equals(this.idCartao, other.idCartao);
    }

    @Override
    public String toString() {
        return "CartaoCliente{" + "idCarto=" + idCartao + ", dataEmissao=" + dataEmissao + ", cliente=" + cliente + '}';
    }

}
