package ec.gob.sri.movil.core.service;

import java.util.logging.Level;
import java.util.logging.Logger;

import javax.ejb.EJB;
import javax.ejb.FinderException;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.naming.NamingException;

import ec.gov.sri.registro.civil.info.ejb.entity.interfaces.DatosRegistroCivilValue;
import ec.gov.sri.registro.civil.info.ejb.session.interfaces.GestorDatosRegistroCivilLocal;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class RegistroCivilBean {
	
	private static final Logger LOGGER = Logger.getLogger(RegistroCivilBean.class.toString());
	
	@EJB(mappedName = "java:global/registroCivil/GestorDatosRegistroCivil!ec.gov.sri.registro.civil.info.ejb.session.interfaces.GestorDatosRegistroCivilLocal")
    private GestorDatosRegistroCivilLocal servicioDatosRegistroCivil;
    
	@TransactionAttribute(TransactionAttributeType.NEVER)
    public DatosRegistroCivilValue existeRegistroCivil(final String cedula) {
		DatosRegistroCivilValue datosRegistroCivil = null;
        try {
            return datosRegistroCivil = this.servicioDatosRegistroCivil.getDatosRegistroCivil(cedula);
            
        } catch (FinderException | NamingException e) {
            LOGGER.log(Level.SEVERE, "El número de cédula ingresado no existe", e);
            return datosRegistroCivil;
        }
    }
}
