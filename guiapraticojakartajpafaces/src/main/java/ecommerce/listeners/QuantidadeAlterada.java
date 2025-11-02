
package ecommerce.listeners;

import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AbortProcessingException;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.faces.event.ValueChangeListener;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QuantidadeAlterada implements ValueChangeListener{

    private static final Logger logger =
            Logger.getLogger("ecommerce.listeners.QuantidadeAlterada");
    @Override
    public void processValueChange(ValueChangeEvent event) throws AbortProcessingException {
      logger.log(Level.INFO, "Entering QuantityChanged.processValueChange");
        if (null != event.getNewValue()) {
            FacesContext.getCurrentInstance().getExternalContext().
                    getSessionMap().put("changed", "true");
        } else {
            FacesContext.getCurrentInstance().getExternalContext().
                    getSessionMap().put("changed", "false");
        }
    }
    
}
