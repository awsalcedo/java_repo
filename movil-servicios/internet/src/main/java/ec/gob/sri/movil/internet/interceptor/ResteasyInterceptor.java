package ec.gob.sri.movil.internet.interceptor;

import org.jboss.resteasy.annotations.interception.Precedence;
import org.jboss.resteasy.annotations.interception.ServerInterceptor;
import org.jboss.resteasy.spi.interception.MessageBodyWriterContext;
import org.jboss.resteasy.spi.interception.MessageBodyWriterInterceptor;

import javax.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
@ServerInterceptor
@Precedence("HEADER_DECORATOR")
public class ResteasyInterceptor implements MessageBodyWriterInterceptor {

    private static final String ACCESS_CONTROL_ALLOW_ORIGIN = "Access-Control-Allow-Origin";

    private static final String ACCESS_CONTROL_ALLOW_CREDENTIALS = "Access-Control-Allow-Credentials";

    private static final String ACCESS_CONTROL_ALLOW_METHODS = "Access-Control-Allow-Methods";

    private static final String ACCESS_CONTROL_ALLOW_HEADERS = "Access-Control-Allow-Headers";

    public void write(MessageBodyWriterContext context) throws IOException {
        //context.getHeaders().clear();
        context.getHeaders().add(ACCESS_CONTROL_ALLOW_ORIGIN, "*");
        context.getHeaders().add(ACCESS_CONTROL_ALLOW_CREDENTIALS, "true");
        context.getHeaders().add(ACCESS_CONTROL_ALLOW_METHODS,
                "PROPFIND, PROPPATCH, COPY, MOVE, DELETE, MKCOL, LOCK, UNLOCK, PUT, GETLIB, VERSION-CONTROL, CHECKIN, CHECKOUT, UNCHECKOUT, REPORT, UPDATE, CANCELUPLOAD, HEAD, OPTIONS, GET, POST");
        context.getHeaders().add(ACCESS_CONTROL_ALLOW_HEADERS,
                "Overwrite, Destination, Content-Type, Depth, User-Agent, X-File-Size, X-Requested-With, Origin, If-Modified-Since, X-File-Name, Authorization");
        context.getHeaders().add("X-SRI-Licencia",
                "http://www.sri.gob.ec/documents/156146/0/Licencia+Aplicacion+Movil+y+Servicios+Relacionados.pdf");
        context.proceed();
    }
}
