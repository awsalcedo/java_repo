package ec.gob.sri.movil.core.service;

import java.util.logging.Level;
import java.util.logging.Logger;

import javax.ejb.EJB;
import javax.ejb.FinderException;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.naming.NamingException;

import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;
import ec.gov.sri.ruc.ejb.session.GestorRucContribuyenteLocal;


@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class RucBean {

	private static final Logger LOGGER = Logger.getLogger(RucBean.class.toString());
	
	@EJB(mappedName="java:global/ruc/GestorRucContribuyente!ec.gov.sri.ruc.ejb.session.GestorRucContribuyenteLocal")
	private GestorRucContribuyenteLocal servicioConsultaRuc;
	
	@TransactionAttribute(TransactionAttributeType.NEVER)
    public RucContribuyenteValue existeRuc(final String ruc) {
        
		RucContribuyenteValue contribuyente = null;
        try{
        	return servicioConsultaRuc.getInformacionRucContribuyente(ruc);
        	
       }catch(FinderException | NamingException e ){
        	LOGGER.log(Level.SEVERE, "El número de ruc ingresado no existe", e);
        	return contribuyente;
        }
            
    }
}
