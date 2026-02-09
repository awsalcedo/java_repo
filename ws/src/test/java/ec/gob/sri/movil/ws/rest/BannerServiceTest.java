package ec.gob.sri.movil.ws.rest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ec.gob.sri.movil.api.banner.Banner;
import ec.gob.sri.movil.core.service.BannerMovilBean;
import org.jboss.resteasy.core.Dispatcher;
import org.jboss.resteasy.mock.MockDispatcherFactory;
import org.jboss.resteasy.mock.MockHttpRequest;
import org.jboss.resteasy.mock.MockHttpResponse;
import org.json.JSONException;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.net.URISyntaxException;

import static javax.ws.rs.core.Response.Status.OK;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.when;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;
import static org.skyscreamer.jsonassert.JSONCompareMode.NON_EXTENSIBLE;

public class BannerServiceTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @InjectMocks
    private BannerService bannerService;
    @Mock
    private BannerMovilBean bannerMovilBean;
    private Banner banner;
    private Dispatcher dispatcher;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(bannerService);
        banner = new Banner();
        banner.setImagen64("imagen");
        banner.setPredeterminado(true);
        banner.setUrl("url");
    }

    @Test
    public void debeObtenerLaInformacionDelBanner() throws URISyntaxException, JsonProcessingException, JSONException {
        when(bannerMovilBean.obtenerBanner()).thenReturn(banner);
        final MockHttpRequest request = MockHttpRequest.get("v1.0/banner");
        final MockHttpResponse response = new MockHttpResponse();

        dispatcher.invoke(request, response);
        assertThat(response.getStatus(), is(OK.getStatusCode()));
        assertEquals(response.getContentAsString(), MAPPER.writeValueAsString(banner), NON_EXTENSIBLE);
    }
}