package ec.gob.sri.movil.core.remote;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.util.Properties;

/**
 * @author Victor Valencia
 */
public class ServicioEjbClientFactory<T> {

    public T instanciarEjb(String lookupUrl) throws NamingException {
        final Properties propiedadesJndi = new Properties();
        propiedadesJndi.put(Context.URL_PKG_PREFIXES, "org.jboss.ejb.client.naming");
        final Context contexto = new InitialContext(propiedadesJndi);
        return (T) contexto.lookup(lookupUrl);
    }


}