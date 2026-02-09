package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.cache.ParametrosCacheManager;
import ec.gob.sri.movil.core.exception.TokenInvalidoException;
import ec.gob.sri.movil.core.security.JwtTokenGenerator;
import ec.gob.sri.movil.core.security.JwtTokenParser;
import ec.gob.sri.movil.core.util.Constantes;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import ec.gov.sri.persona.modelo.PerPersona;
import ec.gov.sri.seguridad.internet.UsuarioInternet;
import io.jsonwebtoken.Claims;
import org.jboss.resteasy.core.ServerResponse;
import org.jboss.resteasy.spi.HttpRequest;
import org.joda.time.DateTime;

import javax.annotation.security.RolesAllowed;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;
import static java.util.logging.Level.SEVERE;

/**
 * Created by vovm010815 on 14/01/2016.
 */
@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class AuxiliarTokenBean {

    private static final Logger LOGGER = Logger.getLogger(AutenticacionBean.class.getName());

    @Inject
    private AuxiliarAutenticacionAutorizacionBean auxiliarAutenticacionAutorizacionBean;
    @Inject
    private AcuerdosBean acuerdosBean;
    @Inject
    private RespuestaAutenticacionFactoryBean respuestaAutenticacionFactoryBean;
    @Inject
    private ParametrosCacheManager parametrosCacheManager;

    public String obtainToken(UsuarioInternet usuarioAutenticado, String identificacion) throws TokenInvalidoException {
        String token = null;
        PerPersona persona;
        ParametroMovil objTimeout = parametrosCacheManager.obtenerParametroMovil("timeoutToken");
        Long timeout = new Long(objTimeout.getValorParametro());

        try {
            LOGGER.log(FINE, "Usuario para token ==============" + usuarioAutenticado);
            persona = auxiliarAutenticacionAutorizacionBean.obtenerPersonaPorId(
                    usuarioAutenticado.getCodigoPersona());

            if (usuarioAutenticado == null || persona==null) {
                LOGGER.log(FINE, "token nulo persona o usuarios nulos" );
                LOGGER.log(FINE, "Usuario para token ==============" + usuarioAutenticado);
                LOGGER.log(FINE, "Persona para token ==============" + persona);
            }else{
                auxiliarAutenticacionAutorizacionBean.validarPersonaNaturalYAcuerdo
                        (usuarioAutenticado.getCodigoUsuario(),usuarioAutenticado.getCodigoPersona());
                JwtTokenGenerator generador = new JwtTokenGenerator(new DateTime());
                token= generador.generate(identificacion, usuarioAutenticado.getCodigoUsuario(),usuarioAutenticado.getCodigoPersona(),
                        persona.getNombreCompleto(),timeout );
            }
        } catch (UnsupportedEncodingException e) {
            LOGGER.log(SEVERE, "Se ha producido un error con la codificacion del token", e);
        }

        return token;
    }

    public Claims parsearToken(String token) throws TokenInvalidoException, UnsupportedEncodingException {
        DateTime ahora = new DateTime();
        JwtTokenParser parser = new JwtTokenParser();
        Claims claims = parser.parse(token);
        Long tiempoValidez = (Long)claims.get("validoHasta");

        if(ahora.getMillis()>tiempoValidez){
            throw new TokenInvalidoException("Tiempo de validez superado");
        }
        long codigoUsuario = new Long (claims.get("codigoUsuario").toString());

        if(!acuerdosBean.verificarAcuerdoFirmado(codigoUsuario)){
            throw new  TokenInvalidoException(Constantes.ACEPTE_ULTIMO_ACUERDO);
        }
        long codigoPersona = new Long (claims.get("codigoPersona").toString());
        if(!auxiliarAutenticacionAutorizacionBean.esTipoContribuyentePersonaNatural(codigoPersona)){
            throw new  TokenInvalidoException(Constantes.ACCESO_PERSONAS_NATURALES);
        }
        return claims;
    }

    public ServerResponse validateToken(Method method, final String encodedToken, HttpRequest request) {
        ServerResponse serverResponse = null;
        List<String> cabeceraCedula = request.getHttpHeaders().getRequestHeader("rucCedula");
        vaciarCabeceraCedula(cabeceraCedula);
        if (method.isAnnotationPresent(RolesAllowed.class)) {
            RolesAllowed rolesAnnotation = method.getAnnotation(RolesAllowed.class);
            Set<String> rolesSet = new HashSet<>(Arrays.asList(rolesAnnotation.value()));
            Claims tokenData;
            try {
                tokenData = parsearToken(encodedToken);
                long codigoUsuario = new Long (tokenData.get("codigoUsuario").toString());
                if (auxiliarAutenticacionAutorizacionBean.isUserAllowed(codigoUsuario, rolesSet)) {
                    request.getHttpHeaders().getRequestHeaders().add("rucCedula",(String)tokenData.get("identificacion"));
                }else{
                    serverResponse = respuestaAutenticacionFactoryBean.accessDenied();
                }
            } catch (TokenInvalidoException | UnsupportedEncodingException e) {
                LOGGER.log(SEVERE, "Se ha producido un error al validar el token", e);
                serverResponse = respuestaAutenticacionFactoryBean.accessDenied();
                serverResponse.setEntity(new DetalleError("Token 001",e.getMessage()));
            }
        }
        return serverResponse;
    }

    private void vaciarCabeceraCedula(List<String> cabeceraCedula) {
        if (cabeceraCedula != null) {
            for (ListIterator<String> i = cabeceraCedula.listIterator(); i.hasNext(); ) {
                i.set(null);
            }

        }
    }
}
