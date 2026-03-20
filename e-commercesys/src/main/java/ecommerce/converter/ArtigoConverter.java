/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecommerce.converter;

import ecommerce.entidades.Artigo;
import ecommerce.entidades.FamiliaArtigo;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import java.util.HashMap;
import java.util.Map;

@FacesConverter("artigoConverter")
public class ArtigoConverter implements Converter {

    private static Map<String, Artigo> mapa = new HashMap<>();

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        try {
            return mapa.get(value);
        } catch (NumberFormatException e) {
            throw new ConverterException(
                    new FacesMessage("ID invalido"), e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if(value instanceof Artigo) {
            Artigo a = (Artigo) value;
            mapa.put(String.valueOf(a.getIdArtigo()), a);
            return String.valueOf(a.getIdArtigo());
        } else {
            return "";
        }
    }
}