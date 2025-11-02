/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecommerce.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "item_pedido")
public class ItensPedido implements Serializable {

    /*
    @Id
    @Column(name = "id_artigo")
    private Long idArtigo;
    @Id
    @Column(name = "numero_pedido")
    private Long numeroPedido;*/
 /*
    @EmbeddedId
    private ItemPedidoPK itemPedidoPK = new ItemPedidoPK();

     */
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    // @MapsId("idArtigo")
    @PrimaryKeyJoinColumn(name = "id_artigo", referencedColumnName = "id_artigo")
    Artigo artigo;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    // @MapsId("numeroPedido")
    @PrimaryKeyJoinColumn(name = "numero_pedido", referencedColumnName = "numero_pedido")
    Pedido pedido;

    @Column(name = "preco_artigo")
    private Double precoArtigo;
    @Column(name = "quantidade_artigo")
    private Integer quantidadeArtigo;

    public ItensPedido() {
    }

    /*
    public ItemPedido(Long idArtigo, Double precoArtigo, Integer quantidadeArtigo) {
        this.idArtigo = idArtigo;
        this.precoArtigo = precoArtigo;
        this.quantidadeArtigo = quantidadeArtigo;
    }*/

    public ItensPedido(Artigo artigo, Double precoArtigo, Integer quantidadeArtigo) {
        this.artigo=artigo;
        this.precoArtigo = precoArtigo;
        this.quantidadeArtigo = quantidadeArtigo;
    }

    /*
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
    }*/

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

    public Artigo getArtigo() {
        return artigo;
    }

    public void setArtigo(Artigo artigo) {
        this.artigo = artigo;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

}
