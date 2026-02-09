package ec.gob.sri.movil.internet.servlet;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.core.service.NoticiaBean;

import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.core.Response;
import java.io.IOException;

public class DisplayImageServlet extends HttpServlet {

    /**
     * Codigo de Serializacion
     */
    private static final long serialVersionUID = 808477673907671624L;

    @EJB
    private NoticiaBean noticiaBean;

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.valueOf(request.getParameter("id"));
        final Optional<Imagen> imagenOptional = this.noticiaBean.obtenerImagenNoticia(id);
        if (imagenOptional.isPresent()) {
            final Imagen imagen = imagenOptional.get();
            response.setContentType(imagen.getContentType());
            response.getOutputStream().write(imagen.getPhoto());
            response.getOutputStream().flush();
        } else {
            response.setStatus(Response.Status.NOT_FOUND.getStatusCode());
        }
    }

}
