/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package ecommerce.lingua;

import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/**
 *
 * @author informatica
 */
@Named(value = "userSettings")
@SessionScoped
public class UserSettings implements Serializable {

    private Locale locale;
    private List<String> languages;
    
    public String getLanguage() {
        return getLocale().getLanguage();
    }
    public void setLanguage(String language) {
        locale = Locale.forLanguageTag(language);
    }
    public List<String> getPossibleLanguages() {
        if (languages == null)    {
            languages = new ArrayList<>();
            Iterator<Locale> supportedLocales = FacesContext.getCurrentInstance().getApplication().getSupportedLocales();
            while (supportedLocales.hasNext())
                languages.add(supportedLocales.next().getLanguage());
        }
        return languages;
    }

    private Locale getLocale()    {
        if (locale == null)
            locale = FacesContext.getCurrentInstance().getApplication().getDefaultLocale();
            // in real life this should come from database
        return (locale != null) ? locale : Locale.getDefault();
    }
}
