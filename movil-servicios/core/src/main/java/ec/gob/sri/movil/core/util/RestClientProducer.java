package ec.gob.sri.movil.core.util;

import ec.gob.sri.movil.core.RestClientConf;
import ec.gob.sri.movil.core.RestClientProd;

import ec.gob.sri.movil.core.cache.ParametrosCacheManager;
import ec.gob.sri.movil.core.security.SymmetricKeyManager;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import ec.gov.sri.parametroambiente.model.ParametroAmbiente;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.protocol.BasicHttpContext;
import org.jboss.resteasy.client.ClientExecutor;
import org.jboss.resteasy.client.core.executors.ApacheHttpClient4Executor;

import javax.enterprise.inject.Produces;
import javax.enterprise.inject.spi.Annotated;
import javax.enterprise.inject.spi.InjectionPoint;
import javax.inject.Inject;

/**
 * Created by Victor Valencia on 30/09/2015.
 */
public class RestClientProducer {

    @Inject
    private ParametrosCacheManager parametrosCacheManager;
    
    private static final String CARACTERES_NOBODY = "[nobody]";
    private static final String CARACTERES_BLANK = "[blank]";

    @Produces
    @RestClientProd
    public RestClient crearRestClient(InjectionPoint injectionPoint){

        Annotated annotated = injectionPoint.getAnnotated();
        SymmetricKeyManager symKeyManager = new SymmetricKeyManager();
        RestClientConf anotacionConfiguracion = annotated.getAnnotation(RestClientConf.class);
        ParametroAmbiente urlRestTurnos = parametrosCacheManager.obtenerParametroAmbiente(anotacionConfiguracion.serverUrl());
        String usuario = anotacionConfiguracion.usuario();
        String clave = anotacionConfiguracion.clave();

        if(CARACTERES_NOBODY.equals(usuario) || CARACTERES_BLANK.equals(clave)){
            return new RestClient( urlRestTurnos.getValor());
        }else{
            ParametroMovil parametroUsuario = parametrosCacheManager.obtenerParametroMovil(anotacionConfiguracion.usuario());
            ParametroMovil parametroClave = parametrosCacheManager.obtenerParametroMovil(anotacionConfiguracion.clave());
            String clavePlana = symKeyManager.decrypt("Od4ZVvzBX4fxAYYA",parametroClave.getValorParametro());
            if(clavePlana==null){
                return new RestClient( urlRestTurnos.getValor());
            }else{
                return new RestClient( urlRestTurnos.getValor(), crearClienteEjecutorConAutenticacion(parametroUsuario.getValorParametro(),clavePlana));
            }

        }
    }

    private ClientExecutor crearClienteEjecutorConAutenticacion(String usuario, String clave){
        ClientConnectionManager cm = new ThreadSafeClientConnManager();
        DefaultHttpClient client = new DefaultHttpClient(cm);
        BasicHttpContext localContext=null;

        if (usuario != null && !"".equals(usuario)) {
            client.getCredentialsProvider().setCredentials(
                    new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT),
                    new UsernamePasswordCredentials(usuario, clave)
            );
            localContext = new BasicHttpContext();
            // Generate BASIC scheme object and stick it to the local execution context
            BasicScheme basicAuth = new BasicScheme();
            localContext.setAttribute("preemptive-auth", basicAuth);
            // Add as the first request interceptor
            client.addRequestInterceptor(new PreemptiveAuth(), 0);
        }

        return new ApacheHttpClient4Executor(client,localContext);
    }

}
