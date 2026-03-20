package ecommerce.entidades;

import jakarta.json.bind.annotation.*;
import jakarta.json.bind.config.PropertyOrderStrategy;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@JsonbPropertyOrder(PropertyOrderStrategy.LEXICOGRAPHICAL)
@Entity
@Table(name = "cliente")
@NamedQuery(name = "buscarClientesPeloNome",
        query = "SELECT c FROM Cliente c WHERE c.nomeCliente LIKE :nome")
public class Cliente implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   // @JsonbProperty("Id Cliente")
    @Column(name = "id_cliente")
    private Long idCliente;
    @Column(name = "nome_cliente", length = 50, nullable = false, unique = false)
    @NotNull(message = "{obrigatorio}")
//    @JsonbProperty("Nome")
    private String nomeCliente;
    @Column(name = "sobrenome_cliente", length = 50, nullable = false, unique = false)
    @NotNull(message = "{obrigatorio}")
  //  @JsonbProperty("Sobrenome")
    private String sobrenomeCliente;
  //  @JsonbDateFormat("dd/MM/yyyy")
  //  @JsonbProperty("Data de nascimento")
    @Column(name = "data_nascimento", length = 50, nullable = false, unique = false)
    @Past
    @NotNull(message = "{obrigatorio}")
    private Date dataNascimento;
    @Embedded
    private Endereco endereco;
    
    @Version
    @JsonbTransient
    @Column(name = "version")
    private int version;

    @JsonbTransient
    @OneToOne(optional = false, cascade = CascadeType.ALL, mappedBy = "cliente", targetEntity = CartaoCliente.class)
    private CartaoCliente cartaoCliente;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = Pedido.class, fetch = FetchType.LAZY)
    @XmlTransient
    @JsonbTransient
    private List<Pedido> pedidos;

    public Cliente(Long idCliente, String nomeCliente, List<Pedido> pedidos) {
        this.idCliente = idCliente;
        this.nomeCliente = nomeCliente;
        this.pedidos = pedidos;
    }

    public Cliente() {
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public String getSobrenomeCliente() {
        return sobrenomeCliente;
    }

    public void setSobrenomeCliente(String sobrenomeCliente) {
        this.sobrenomeCliente = sobrenomeCliente;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public CartaoCliente getCartaoCliente() {
        return cartaoCliente;
    }

    public void setCartaoCliente(CartaoCliente cartaoCliente) {
        this.cartaoCliente = cartaoCliente;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    
    
    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 53 * hash + Objects.hashCode(this.idCliente);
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
        final Cliente other = (Cliente) obj;
        return Objects.equals(this.idCliente, other.idCliente);
    }

    @Override
    public String toString() {
        return this.nomeCliente + " " + this.sobrenomeCliente;
    }

}
