
package ecommerce.converter;

import ecommerce.entidades.FamiliaArtigo;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;

import java.util.HashMap;
import java.util.Map;

@FacesConverter("familiaArtigoConverter")
public class FamiliaArtigoConverter implements Converter {

    private static Map<String, FamiliaArtigo> mapa = new HashMap<>();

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
        if(value instanceof FamiliaArtigo fa) {
            mapa.put(String.valueOf(fa.getIdFamiliaArtigo()), fa);
            return String.valueOf(fa.getIdFamiliaArtigo());
        } else {
            return "";
        }
    }
}
