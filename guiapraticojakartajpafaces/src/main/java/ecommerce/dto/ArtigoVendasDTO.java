/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecommerce.dto;


public class ArtigoVendasDTO {
      
    private String nomeArtigo;
    private Double totalVenda;

   
    public ArtigoVendasDTO(String nomeArtigo, Double totalVenda) {
        this.nomeArtigo = nomeArtigo;
        this.totalVenda = totalVenda;
    }

    public String getNomeArtigo() {
        return nomeArtigo;
    }

    public void setNomeArtigo(String nomeArtigo) {
        this.nomeArtigo = nomeArtigo;
    }

    public Double getTotalVenda() {
        return totalVenda;
    }

    public void setTotalVenda(Double totalVenda) {
        this.totalVenda = totalVenda;
    }
    
    
    
}
