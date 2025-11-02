
package ecommerce.converter;


import ecommerce.entidades.Cliente;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import java.util.HashMap;
import java.util.Map;

@FacesConverter("clienteConverter")
public class ClienteConverter implements Converter {

    private static Map<String, Cliente> mapa = new HashMap<>();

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
        if(value instanceof Cliente) {
            Cliente c = (Cliente) value;
            mapa.put(String.valueOf(c.getIdCliente()), c);
            return String.valueOf(c.getIdCliente());
        } else {
            return "";
        }
    }
}