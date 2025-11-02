package ecommerce.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "cartao_cliente")
public class CartaoCliente implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cartao_cliente")
    private Integer idCarto;
    @Column(name = "data_emissao")
    private LocalDate dataEmicao;
    @OneToOne
    @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")
    private Cliente cliente;

    public CartaoCliente() {
    }

    public CartaoCliente(Integer idCarto, LocalDate dataEmicao, Cliente cliente) {
        this.idCarto = idCarto;
        this.dataEmicao = dataEmicao;
        this.cliente = cliente;
    }

    public Integer getIdCarto() {
        return idCarto;
    }

    public void setIdCarto(Integer idCarto) {
        this.idCarto = idCarto;
    }

    public LocalDate getDataEmicao() {
        return dataEmicao;
    }

    public void setDataEmicao(LocalDate dataEmicao) {
        this.dataEmicao = dataEmicao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    

}
