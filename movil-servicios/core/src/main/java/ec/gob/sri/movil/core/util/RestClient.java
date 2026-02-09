package ec.gob.sri.movil.core.util;

import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.protocol.BasicHttpContext;
import org.jboss.resteasy.client.*;
import org.jboss.resteasy.client.core.executors.ApacheHttpClient4Executor;

import javax.ws.rs.core.UriBuilder;

import java.util.logging.Logger;

import static java.util.logging.Level.FINE;
import static java.util.logging.Level.WARNING;

/**
 * Created by Victor Valencia on 25/09/2015.
 */
public class RestClient {
    private String baseUri;
    private ClientRequestFactory clientRequestFactory;
    private ClientConnectionManager connectionManager;
    private String usuario, clave;

    private static final Logger LOGGER = Logger.getLogger(RestClient.class.getName());

    public RestClient(String baseUri){
        this.baseUri=baseUri;
        connectionManager = new ThreadSafeClientConnManager();
    }

    public RestClient(String baseUri, String usuario, String clave){

        this.baseUri=baseUri;
        connectionManager = new ThreadSafeClientConnManager();
        this.usuario = usuario;
        this.clave = clave;
    }

    public RestClient(String baseUri,ClientExecutor executor){

        this.baseUri=baseUri;
        clientRequestFactory = new ClientRequestFactory(executor,UriBuilder.fromUri(baseUri).build());
    }

    public String getBaseUri() {
        return baseUri;
    }

    public void setBaseUri(String baseUri) {
        this.baseUri = baseUri;
    }

    public ClientRequestFactory getClientRequestFactory() {
        return clientRequestFactory;
    }

    public ClientResponse makeRequest(String relativeUrl, String httpMethod) {
        ClientRequest request = clientRequestFactory.createRelativeRequest(relativeUrl);
        ClientResponse result = null;
        
        try {
            result = request.httpMethod(httpMethod);
        } catch (Exception e) {
            LOGGER.log(WARNING, String.format("Se ha producido un error al consultar el url %s con el metodo %s ", relativeUrl, httpMethod), e);
            return null;
        }
        return result;

    }

    public ClientResponse makeRequestClean(String relativeUrl, String httpMethod) {
        DefaultHttpClient client = new DefaultHttpClient(connectionManager);
        ClientResponse result = null;
        BasicHttpContext context = new BasicHttpContext();


        if (usuario != null && !"".equals(usuario)) {
            client.getCredentialsProvider().setCredentials(
                    new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT),
                    new UsernamePasswordCredentials(usuario, clave)
            );
        }

        ClientRequest request = new ClientRequest(baseUri+relativeUrl, new ApacheHttpClient4Executor(client,context));
        LOGGER.log(FINE,"request url: " +baseUri+relativeUrl);
        try {
            result = request.httpMethod(httpMethod);
        } catch (Exception e) {
            LOGGER.log(WARNING, String.format("Se ha producido un error al consultar el url %s con el metodo %s ", relativeUrl, httpMethod), e);
            return null;
        }
        return result;

    }

}
