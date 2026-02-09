package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.core.cache.UsuariosRolesCacheManager;
import ec.gob.sri.movil.core.exception.EstadoInvalidoException;
import ec.gob.sri.movil.core.exception.TokenInvalidoException;
import ec.gob.sri.movil.core.util.Constantes;
import ec.gob.sri.movil.persistencia.dao.UsuarioStore;

import ec.gov.sri.persona.modelo.PerPersona;
import ec.gov.sri.persona.servicio.ServicioPersona;
import ec.gov.sri.seguridad.internet.UsuarioInternet;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.persistence.NoResultException;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;

/**
 * Created by vovm010815 on 14/01/2016.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class AuxiliarAutenticacionAutorizacionBean {

    private static final Logger LOGGER = Logger.getLogger(AuxiliarAutenticacionAutorizacionBean.class.getName());

    @Inject
    private UsuarioStore usuarioStore;

    @Inject
    private UsuariosRolesCacheManager usuarioRolesCacheManager;

    @EJB(mappedName = "java:global/persona/ServicioPersonaBean!ec.gov.sri.persona.servicio.ServicioPersona")
    private ServicioPersona servicioPersona;

    @Inject
    private AcuerdosBean acuerdosBean;

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void validarEstadoUsuario(UsuarioInternet usuario) throws EstadoInvalidoException, NoResultException {

        String estado = usuarioStore.buscarEstadoUsuario(usuario.getCodigoUsuario());

        if("E".equals(estado)){
            throw new EstadoInvalidoException("Actualice su clave en Servicios en línea");
        }

        if("M".equals(estado)){
            throw new EstadoInvalidoException("Registre sus medios de contacto en Servicios en línea");
    }

    }
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public PerPersona obtenerPersonaPorId(Long codigoPersona){
        return servicioPersona.obtenerPorId(codigoPersona);
    }

    public void validarPersonaNaturalYAcuerdo(Long codigoUsuario, Long codigoPersona) throws TokenInvalidoException {
        LOGGER.log(FINE, "validarPersonaNaturalYAcuerdo codigo usuario ==============" + codigoUsuario);
        if(!acuerdosBean.verificarAcuerdoFirmado(codigoUsuario)){
            throw new  TokenInvalidoException(Constantes.ACEPTE_ULTIMO_ACUERDO);
        }
        if(!esTipoContribuyentePersonaNatural(codigoPersona)){
            throw new  TokenInvalidoException(Constantes.ACCESO_PERSONAS_NATURALES);
        }
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public boolean esTipoContribuyentePersonaNatural(Long codigoPersona) {
        PerPersona persona = obtenerPersonaPorId(codigoPersona);
        if(persona==null) {
            return false;
        } else{
            return persona.getTipoPersona().equals(
                    Constantes.TIPO_CONTRIBUYENTE_PERSONA_NATURAL);
        }
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public boolean isUserAllowed(final Long codigoUsuario, final Set<String> rolesSet){

       List<String> rolesUsuario = usuarioRolesCacheManager.obtenerRolesUsuario(codigoUsuario);

        if(rolesUsuario !=null && !rolesUsuario.isEmpty()){
            for (String role : rolesUsuario) {
                LOGGER.log(FINE, "Rol usuario==============" + role);
                if (rolesSet.contains(role)) {
                    LOGGER.log(FINE, "Rol usuario if==============" + role);
                    return true;
                }
            }
        }
        return false;
    }
}
