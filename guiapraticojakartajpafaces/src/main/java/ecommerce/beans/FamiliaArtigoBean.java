
package ecommerce.beans;

import ecommerce.entidades.FamiliaArtigo;
import ecommerce.service.FamiliaArtigoService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


@Named(value = "familiaArtigoBean")
@RequestScoped
public class FamiliaArtigoBean {
 
    private static final Logger LOGGER = Logger.getLogger(FamiliaArtigoBean.class.getName());

    @Inject
    private FamiliaArtigoService familiaArtigoService;
    @Inject
    FacesContext facesContext;
    private List<FamiliaArtigo> familiaArtigos;
    private FamiliaArtigo familiaArtigo = new FamiliaArtigo();

    

    @PostConstruct
    public void init() {
        familiaArtigos = familiaArtigoService.findAll();
    } 
    
  
    public String save() {
        LOGGER.log(Level.INFO, "guardar familia do arttigo@{0}", familiaArtigo);
        if (this.familiaArtigo.getIdFamiliaArtigo()== null) {
            this.familiaArtigo = familiaArtigoService.save(familiaArtigo);
          
        } else {
            this.familiaArtigo = familiaArtigoService.update(familiaArtigo);
           

        }
        FacesMessage info = new FacesMessage("Artigo guardado com sucesso!");
        facesContext.addMessage(null, info);
        return "/pages/artigo/artigos.xhtml?faces-redirect=true";
    }

    public String delete() {
        familiaArtigoService.delete(familiaArtigo.getIdFamiliaArtigo());    
        return "/pages/artigo/artigos.xhtml?faces-redirect=true";
    }

 
    
      public List<SelectItem> getItemFamiliaArtigos() {
        List<SelectItem> items = new ArrayList<>();
        for (FamiliaArtigo fa : familiaArtigos) {
            items.add(new SelectItem(fa, fa.getFamiliaArtigo()));
        }
        return items;
    }

    public List<FamiliaArtigo> getFamiliaArtigos() {
        return familiaArtigos;
    }

    public void setFamiliaArtigos(List<FamiliaArtigo> familiaArtigos) {
        this.familiaArtigos = familiaArtigos;
    }

 
   
    
}
