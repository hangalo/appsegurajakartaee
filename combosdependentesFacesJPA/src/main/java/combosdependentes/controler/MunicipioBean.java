/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package combosdependentes.controler;


import combosdependentes.entidades.Municipio;
import combosdependentes.entidades.Provincia;
import combosdependentes.services.MunicipioFacade;
import combosdependentes.services.ProvinciaFacade;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;



@Named(value = "municipioBean")
@RequestScoped
public class MunicipioBean {
  //  @EJB
    @Inject
    private ProvinciaFacade provinciaFacade;
  //  @EJB
    
    @Inject
    private MunicipioFacade municipioFacade;

    private Municipio municipio;
    private Provincia provincia;
    private List<Municipio> municipios;
    private List<Provincia> provincias;
    
 
   @PostConstruct
   public void init(){
     provincias= provinciaFacade.findAll();
   
   }
    

    
    
    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public List<Municipio> getMunicipios() {
        return municipios;
    }

    public void setMunicipios(List<Municipio> municipios) {
        this.municipios = municipios;
    }

  
    public List<Provincia> getProvincias() {
              return provincias;
    }

     public void setProvincias(List<Provincia> provincias) {
        this.provincias = provincias;
    }
    
    
    
    public void listaMunicipiosDaProvincia(AjaxBehaviorEvent event){
    municipios = municipioFacade.buscaMunicipiosPorProvincia(provincia);
    }
    
   
    
    
}
