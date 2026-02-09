package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.general.DetalleError;
import org.jboss.resteasy.core.Headers;
import org.jboss.resteasy.core.ServerResponse;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

/**
 * Created by vovm010815 on 14/01/2016.
 */
@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class RespuestaAutenticacionFactoryBean {



    public ServerResponse accessGranted()  {
        return new ServerResponse("Token", 200, new Headers<Object>());
    }
    public ServerResponse loginFailed()  {
        return new ServerResponse(new DetalleError("AU001","Credenciales Inválidas"), 401, new Headers<Object>());
    }
    public ServerResponse noTokenError() {
        return new ServerResponse(new DetalleError("AU002","No se ha podido crear el token"), 401, new Headers<Object>());
    }
    public ServerResponse serverError()  {
        return new ServerResponse(new DetalleError("AU003","Usted esta violando el acuerdo de uso su ip sera registrada"), 401, new Headers<Object>());
    }
    public ServerResponse accessDenied()  {
        return new ServerResponse(new DetalleError("AU004","Acceso denegado al recurso"), 401, new Headers<Object>());
    }
    public ServerResponse accessForbidden() {
        return new ServerResponse(new DetalleError("AU005","Nadie puede acceder a este recurso"), 403, new Headers<Object>());
    }
}
