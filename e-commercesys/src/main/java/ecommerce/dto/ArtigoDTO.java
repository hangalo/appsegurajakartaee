
package ecommerce.dto;

import java.util.Objects;


public class ArtigoDTO {
    private Long idArtigo;
    private String nomeArtigo;
    private Double precoArtigo;
    private Integer stockArtigo;
    private String familiaArtigo;

    public ArtigoDTO() {
    }

    public ArtigoDTO(Long idArtigo, String nomeArtigo, Double precoArtigo, Integer stockArtigo, String familiaArtigo) {
        this.idArtigo = idArtigo;
        this.nomeArtigo = nomeArtigo;
        this.precoArtigo = precoArtigo;
        this.stockArtigo = stockArtigo;
        this.familiaArtigo = familiaArtigo;
    }
    
  
    public String getFamiliaArtigo() {
        return familiaArtigo;
    }

    public void setFamiliaArtigo(String familiaArtigo) {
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

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.idArtigo);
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
        final ArtigoDTO other = (ArtigoDTO) obj;
        return Objects.equals(this.idArtigo, other.idArtigo);
    }
    
    
}
