/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package combosdependentes.services;

import combosdependentes.entidades.Municipio;
import combosdependentes.entidades.Provincia;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;



//@Stateless
@ApplicationScoped
public class MunicipioFacade extends AbstractFacade<Municipio> {

    @PersistenceContext(unitName = "appgeografiaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public MunicipioFacade() {
        super(Municipio.class);
    }

    public List<Municipio> buscaMunicipiosPorProvincia(Provincia provincia) {
        Query query = em.createQuery("SELECT m FROM Municipio m WHERE m.idProvincia =:provincia ");
        query.setParameter("provincia", provincia);
        return query.getResultList();
    }
}
