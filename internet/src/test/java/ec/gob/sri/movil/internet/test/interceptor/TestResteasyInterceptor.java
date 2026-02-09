package ec.gob.sri.movil.internet.test.interceptor;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MultivaluedMap;

import org.jboss.resteasy.specimpl.MultivaluedMapImpl;
import org.jboss.resteasy.spi.interception.MessageBodyWriterContext;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import ec.gob.sri.movil.internet.interceptor.ResteasyInterceptor;

@RunWith(MockitoJUnitRunner.class)
public class TestResteasyInterceptor {

    @InjectMocks
    public static final ResteasyInterceptor interceptor = new ResteasyInterceptor();
    @Mock
    private MultivaluedMap<String, Object> headers;
    @Mock
    private MessageBodyWriterContext context;

    @Test
    public void deberiaProbarJsonp() throws WebApplicationException, IOException {
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        String[] values = {"test"};
        parameterMap.put("callback", values);
        MultivaluedMap<String, String> queryParameters = new MultivaluedMapImpl<String, String>();
        queryParameters.add("callback", "test");
        when(context.getHeaders()).thenReturn(headers);
        interceptor.write(context);
        verify(context).proceed();
    }
}
