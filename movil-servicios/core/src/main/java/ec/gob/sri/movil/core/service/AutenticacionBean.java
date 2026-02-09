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

    @Inject
    private AuxiliarAutenticacionAutorizacionBean auxiliarAutenticacionAutorizacionBean;
    @Inject
    private AuxiliarTokenBean auxiliarTokenBean;
    @Inject
    private RespuestaAutenticacionFactoryBean respuestaAutenticacionFactoryBean;

    public ServerResponse validateUser(final String encodedUserPassword,HttpServletRequest httpServletRequest) {
        //Decode username and password
        String usernameAndPassword;
        Principal principal;
        UsuarioInternet usuario;
        String token = null;
        ServerResponse serverResponse ;
        StringTokenizer tokenizer;
        String username;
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

            if (principal==null) {
                serverResponse = respuestaAutenticacionFactoryBean.loginFailed();
            } else {
                LOGGER.log(FINE, "Entro obtener token :");
                usuario = (UsuarioInternet)principal;
                auxiliarAutenticacionAutorizacionBean.validarEstadoUsuario(usuario);
                LOGGER.log(FINE, "Obteniendo Token ==============");
                token = auxiliarTokenBean.obtainToken(usuario,username);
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
        } catch(RuntimeException e){
            LOGGER.log(WARNING, ERROR_AUTENTICAR_USUARIO, e);
            serverResponse=respuestaAutenticacionFactoryBean.loginFailed();
            serverResponse.setEntity(new DetalleError("AUTH 006",e.getMessage()));
        } catch(Exception e){
            LOGGER.log(WARNING, ERROR_AUTENTICAR_USUARIO, e);
            serverResponse=respuestaAutenticacionFactoryBean.loginFailed();
            serverResponse.setEntity(new DetalleError("AUTH GEN 007",e.getMessage()));
        }
        return serverResponse;
    }

}
