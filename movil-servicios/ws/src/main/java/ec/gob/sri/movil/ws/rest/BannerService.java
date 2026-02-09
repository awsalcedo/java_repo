package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.banner.Banner;
import ec.gob.sri.movil.core.service.BannerMovilBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import java.net.HttpURLConnection;

@Path("v1.0/banner")
@Api(value = "/v1.0/banner", description = "Obtener el banner")
public class BannerService {

    @Inject
    private BannerMovilBean bannerMovilBean;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "obtener el banner actual", response = Banner.class)
    @ApiResponses(value = {@ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Banner obtenerBanner() {
        return bannerMovilBean.obtenerBanner();
    }

}
