package ecommerce.lingua;

import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Named(value = "linguaBean")
@SessionScoped
public class LinguaBean implements Serializable {

    private String lingua;
    private Map<String, Object> listaLinguas;
    private Locale locale;

    @PostConstruct
    public void init() {
        carregaLinguas();

    }

    public Locale getLocale() {
        return locale;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    public String getLingua() {
        return lingua;

    }

    public void setLingua(String lingua) {
        this.lingua = lingua;

    }

    public Map<String, Object> getListaLinguas() {
        return listaLinguas;
    }

    public void setListaLinguas(Map<String, Object> listaLinguas) {
        this.listaLinguas = listaLinguas;
    }

    private void carregaLinguas() {
        lingua = FacesContext.getCurrentInstance().getViewRoot().getLocale().getLanguage();
        listaLinguas = new LinkedHashMap<>();
        listaLinguas.put("Português", new Locale("pt", "PT"));
        listaLinguas.put("Inglês", new Locale("en", "GB"));
        listaLinguas.put("Francês", new Locale("fr", "FR"));

    }

    public void mudarLingua(ValueChangeEvent event) {
        String linguaSeleccionada = event.getNewValue().toString();
        //percorre o manda para compare o código actual com os existentes no map

        for (Map.Entry<String, Object> valorMapa : listaLinguas.entrySet()) {
            if (valorMapa.getValue().toString().equals(linguaSeleccionada)) {
                FacesContext.getCurrentInstance().getViewRoot().setLocale((Locale) valorMapa.getValue());
            }
        }

    }

    public void mudarLinguaPelaImagem(String linguaSeleccionada) {

        for (Map.Entry<String, Object> valorMapa : listaLinguas.entrySet()) {
            if (valorMapa.getValue().toString().equals(linguaSeleccionada)) {
                this.lingua = linguaSeleccionada;
                FacesContext.getCurrentInstance().getViewRoot().setLocale((Locale) valorMapa.getValue());
            }
        }

    }

}
