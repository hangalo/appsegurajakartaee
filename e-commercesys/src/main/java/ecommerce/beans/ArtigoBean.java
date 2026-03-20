package ecommerce.beans;

import ecommerce.dto.ArtigoDTO;
import ecommerce.dto.ArtigoRecord;
import ecommerce.entidades.Artigo;
import ecommerce.entidades.FamiliaArtigo;
import ecommerce.service.ArtigoService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named(value = "artigoBean")
@SessionScoped
public class ArtigoBean implements Serializable {

    private static final Logger LOGGER = Logger.getLogger(ArtigoBean.class.getName());

    @Inject
    private ArtigoService artigoService;
    @Inject
    FacesContext facesContext;
    private List<Artigo> artigos;
     private List<Artigo> artigosPesquisados;
     private List<ArtigoDTO> artigosDTOs;
     private List<ArtigoRecord> artigosRecords;
    private Artigo artigo = new Artigo();
    private FamiliaArtigo familiaArtigo = new FamiliaArtigo();

    @PostConstruct
    public void init() {
        artigos = artigoService.findAll();
        artigosDTOs = artigoService.listaArtigos();
        artigosRecords = artigoService.listaVarianteArtigos();
    }

    public String save() {
        LOGGER.log(Level.INFO, "guardar arttigo@{0}", artigo);
        if (this.artigo.getIdArtigo() == null) {
            this.artigo = artigoService.save(artigo);
            this.artigo = new Artigo();
            FacesMessage info = new FacesMessage("Artigo guardado com sucesso!");
            facesContext.addMessage("msg", info);
            facesContext.getExternalContext().getFlash().setKeepMessages(true);
            return "/paginas/artigo/novo_artigo?faces-redirect=true";

        } else {
            this.artigo = artigoService.update(artigo);

            FacesMessage info = new FacesMessage("Artigo actualizado com sucesso!");
            facesContext.addMessage("msg", info);
            facesContext.getExternalContext().getFlash().setKeepMessages(true);
            return "/paginas/artigo/artigos?faces-redirect=true";
        }

    }

    public String delete() {
        artigoService.delete(artigo);
        artigos.remove(artigo);
        FacesMessage info = new FacesMessage("Artigo eliminado com sucesso!");
        facesContext.addMessage("msg", info);
        return "/paginas/artigo/artigos?faces-redirect=true";
    }

    public void listaArtigosPorFamilia(AjaxBehaviorEvent event) {
        artigos = artigoService.buscaArtigosPorFamilia(familiaArtigo);
    }

     public void buscaArtigosPorFamilia(FamiliaArtigo familiaArtigo) {
        artigosPesquisados = artigoService.buscaArtigosPorFamilia(familiaArtigo);
    }

    public List<Artigo> getArtigosPesquisados() {
        return artigosPesquisados;
    }

    public void setArtigosPesquisados(List<Artigo> artigosPesquisados) {
        this.artigosPesquisados = artigosPesquisados;
    }

    public List<ArtigoDTO> getArtigosDTOs() {
        return artigosDTOs;
    }

    public void setArtigosDTOs(List<ArtigoDTO> artigosDTOs) {
        this.artigosDTOs = artigosDTOs;
    }

    public List<ArtigoRecord> getArtigosRecords() {
        return artigosRecords;
    }

    public void setArtigosRecords(List<ArtigoRecord> artigosRecords) {
        this.artigosRecords = artigosRecords;
    }

   
     
     
    public List<Artigo> getArtigos() {
        return artigos;
    }

    public void setArtigos(List<Artigo> artigos) {
        this.artigos = artigos;
    }

    public Artigo getArtigo() {
        return artigo;
    }

    public void setArtigo(Artigo artigo) {
        this.artigo = artigo;
    }

    public FamiliaArtigo getFamiliaArtigo() {
        return familiaArtigo;
    }

    public void setFamiliaArtigo(FamiliaArtigo familiaArtigo) {
        this.familiaArtigo = familiaArtigo;
    }
    
     public String buscarArtico(Long cursoId){
      return artigoService.getArtigo(cursoId).toString();
    }
    

    public void imprimirListaProdutos(ActionEvent event) {
        String relatorio = "products_family.jasper";
        HashMap parametros = new HashMap();
        parametros.put("Titulo", "Desenvolvimento de Aplicações Web com Jakarta EE");
        parametros.put("Autor", "Frei Joaquim José Hangalo");

    }

    public void imprimirLista(ActionEvent event) {

        HashMap parametros = new HashMap();
        //parametros.put("Titulo", "Desenvolvimento de Aplicações Web com Jakarta EE");
        // parametros.put("Autor", "Frei Joaquim José Hangalo");

    }

}
