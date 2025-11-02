package ecommerce.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "familia_artigo")
public class FamiliaArtigo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_familia_artigo")
    private Long idFamiliaArtigo;
    @Column(name = "familia_artigo")
    private String familiaArtigo;

    @OneToMany(mappedBy = "familiaArtigo", fetch = FetchType.LAZY)
    private List<Artigo> artigos;

    public FamiliaArtigo() {
    }

    public FamiliaArtigo(Long idFamiliaArtigo, String familiaArtigo) {
        this.idFamiliaArtigo = idFamiliaArtigo;
        this.familiaArtigo = familiaArtigo;
    }

    public Long getIdFamiliaArtigo() {
        return idFamiliaArtigo;
    }

    public void setIdFamiliaArtigo(Long idFamiliaArtigo) {
        this.idFamiliaArtigo = idFamiliaArtigo;
    }

    public String getFamiliaArtigo() {
        return familiaArtigo;
    }

    public void setFamiliaArtigo(String familiaArtigo) {
        this.familiaArtigo = familiaArtigo;
    }

    public List<Artigo> getArtigos() {
        return artigos;
    }

    public void setArtigos(List<Artigo> artigos) {
        this.artigos = artigos;
    }

    
    
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 29 * hash + Objects.hashCode(this.idFamiliaArtigo);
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
        final FamiliaArtigo other = (FamiliaArtigo) obj;
        return Objects.equals(this.idFamiliaArtigo, other.idFamiliaArtigo);
    }

    @Override
    public String toString() {
        return this.familiaArtigo;
    }

}
