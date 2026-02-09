package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.general.TokenWrapper;
import ec.gov.sri.seguridad.internet.UsuarioInternet;

import org.jboss.resteasy.core.ServerResponse;
import org.jboss.resteasy.util.Base64;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.security.Principal;
import java.util.StringTokenizer;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;
import static java.util.logging.Level.SEVERE;
import static java.util.logging.Level.WARNING;


/**
 * Created by Victor Valencia on 24/12/2015.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class AutenticacionBean {

    private static final Logger LOGGER = Logger.getLogger(AutenticacionBean.class.getName());
    private static final String ERROR_AUTENTICAR_USUARIO = "Se ha producido un error al autenticar el usuario";
    private static final String ESTADO_CONTRIBUYENTE = "estado";
    private static final String ACTUALICE_CLAVE_CIFRADO = "actualiceClave";
    private static final String ESTADO_EMITIDO = "E";
    private static final String ESTADO_INACTIVO = "I";
    private static final String ESTADO_PASIVO = "P";
    private static final String ESTADO_SUSPENDIDO = "S";
    private static final String ESTADO_BLOQUEADO = "B";
    private static final String SI = "SI";


    @Inject
    private AuxiliarAutenticacionAutorizacionBean auxiliarAutenticacionAutorizacionBean;
    @Inject
    private AuxiliarTokenBean auxiliarTokenBean;
    @Inject
    private RespuestaAutenticacionFactoryBean respuestaAutenticacionFactoryBean;

    private String username;

    public ServerResponse validateUser(final String encodedUserPassword, HttpServletRequest httpServletRequest) {
        //Decode username and password
        String usernameAndPassword;
        Principal principal;
        UsuarioInternet usuario;
        String token = null;
        ServerResponse serverResponse;
        StringTokenizer tokenizer;
        String estadoContribuyente = null;
        String banderaValidaTamanio = null;
        HttpSession session;
        //String username;
        String password;
        try {
            usernameAndPassword = new String(Base64.decode(encodedUserPassword));
            //Split username and password tokens
            tokenizer = new StringTokenizer(usernameAndPassword, ":");
            username = tokenizer.nextToken();//es la identificacion
            password = tokenizer.nextToken();
            //LOGGER.log(FINE, "usernameAndPassword :" + usernameAndPassword);
            httpServletRequest.login(username, password);
            principal = httpServletRequest.getUserPrincipal();

            if (principal == null) {
                serverResponse = respuestaAutenticacionFactoryBean.loginFailed();
            } else {
                LOGGER.log(FINE, "Entro obtener token :");
                usuario = (UsuarioInternet) principal;
                auxiliarAutenticacionAutorizacionBean.validarEstadoUsuario(usuario);
                LOGGER.log(FINE, "Obteniendo Token ==============");
                token = auxiliarTokenBean.obtainToken(usuario, username);
                //LOGGER.log(FINE, "Token obtenido ==============" + token);
                if (token == null) {
                    serverResponse = respuestaAutenticacionFactoryBean.noTokenError();
                } else {
                    serverResponse = respuestaAutenticacionFactoryBean.accessGranted();
                    serverResponse.setEntity(new TokenWrapper("Token", token));
                }
            }

        } catch (IOException |ServletException e) {
            LOGGER.log(SEVERE, ERROR_AUTENTICAR_USUARIO, e);
            serverResponse=respuestaAutenticacionFactoryBean.serverError();
        } catch(Exception e){
            LOGGER.log(WARNING, ERROR_AUTENTICAR_USUARIO, e);
            session = httpServletRequest.getSession();
            estadoContribuyente = (String) session.getAttribute(ESTADO_CONTRIBUYENTE);
            banderaValidaTamanio = (String) session.getAttribute(ACTUALICE_CLAVE_CIFRADO);
            serverResponse = handleException(e, estadoContribuyente, banderaValidaTamanio);
        }

        return serverResponse;
    }

    private ServerResponse handleException(Exception e, String estadoContribuyente, String banderaValidaTamanio) {
        String detalleErrorCode = null;
        String detalleErrorMessage = null;

        if (SI.equals(banderaValidaTamanio) ) {
            detalleErrorCode = "AUTH 013";
            detalleErrorMessage = "ValidarTamanioClaveLoginException";
        } else if (ESTADO_BLOQUEADO.equals(estadoContribuyente) ) {
            detalleErrorCode = "AUTH 010";
            detalleErrorMessage = "UsuarioBloqueadoException";
        } else if (ESTADO_EMITIDO.equals(estadoContribuyente)) {
            detalleErrorCode = "AUTH 011";
            detalleErrorMessage = "EmitidoLoginException";
        } else if (ESTADO_INACTIVO.equals(estadoContribuyente) || ESTADO_PASIVO.equals(estadoContribuyente) || ESTADO_SUSPENDIDO.equals(estadoContribuyente)) {
            detalleErrorCode = "AUTH 012";
            detalleErrorMessage = "InactivoLoginException";
        } else if (e.getMessage().contains("JBWEB000053")) {
            detalleErrorCode = "AUTH 007";
            detalleErrorMessage = "JBWEB000053";
        } else {
            detalleErrorCode = "AUTH 007";
            detalleErrorMessage = e.getMessage();
        }

        ServerResponse serverResponse = respuestaAutenticacionFactoryBean.loginFailed();
        serverResponse.setEntity(new DetalleError(detalleErrorCode, detalleErrorMessage));
        return serverResponse;
    }

}
