package ec.gob.sri.movil.internet.interceptor;



import ec.gob.sri.movil.core.service.AutenticacionBean;

import ec.gob.sri.movil.core.service.AuxiliarTokenBean;
import ec.gob.sri.movil.core.service.RespuestaAutenticacionFactoryBean;
import org.jboss.resteasy.annotations.interception.Precedence;
import org.jboss.resteasy.annotations.interception.ServerInterceptor;
import org.jboss.resteasy.core.ResourceMethod;
import org.jboss.resteasy.core.ServerResponse;
import org.jboss.resteasy.spi.Failure;
import org.jboss.resteasy.spi.HttpRequest;
import org.jboss.resteasy.spi.interception.PreProcessInterceptor;

import javax.annotation.security.DenyAll;
import javax.annotation.security.PermitAll;
import javax.ejb.EJB;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.ext.Provider;

import java.lang.reflect.Method;
import java.util.*;


/**
 * This interceptor verify the access permissions for a user
 * based on username and password provided in request
 */
@Provider
@ServerInterceptor
@Precedence("SECURITY")
public class SecurityInterceptor implements PreProcessInterceptor {
    private static final String AUTHENTICATION_SCHEME_BASIC = "Basic";
    private static final String AUTHENTICATION_SCHEME_TOKEN = "Token";


    @EJB
    private AutenticacionBean autenticacionBean;

    @EJB
    private AuxiliarTokenBean auxiliarTokenBean;

    @EJB
    private RespuestaAutenticacionFactoryBean respuestaAutenticacionFactoryBean;

    @Context
    private HttpServletRequest httpServletRequest;


    @Override
    public ServerResponse preProcess(HttpRequest request, ResourceMethod methodInvoked) throws Failure, WebApplicationException {
        Method method = methodInvoked.getMethod();

        //Access allowed for all
        if (method.isAnnotationPresent(PermitAll.class)) {
            return null;
        }
        //Access denied for all
        if (method.isAnnotationPresent(DenyAll.class)) {
            return respuestaAutenticacionFactoryBean.accessForbidden();
        }
        //Fetch authorization header
        List<String> authorization = request.getHttpHeaders().getRequestHeader(HttpHeaders.AUTHORIZATION);
        //If no authorization information present; block access
        if (authorization == null || authorization.isEmpty()) {
            return respuestaAutenticacionFactoryBean.accessDenied();
        }
        if (authorization.get(0).startsWith(AUTHENTICATION_SCHEME_TOKEN)) {
            final String encodedToken = authorization.get(0).replaceFirst(AUTHENTICATION_SCHEME_TOKEN + " ", "");
            return auxiliarTokenBean.validateToken(method, encodedToken, request);
        } else if (authorization.get(0).startsWith(AUTHENTICATION_SCHEME_BASIC)) {
            //Get encoded username and password
            final String encodedUserPassword = authorization.get(0).replaceFirst(AUTHENTICATION_SCHEME_BASIC + " ", "");
            return autenticacionBean.validateUser(encodedUserPassword, httpServletRequest);
        }
        //Return null to continue request processing
        return null;
    }

}