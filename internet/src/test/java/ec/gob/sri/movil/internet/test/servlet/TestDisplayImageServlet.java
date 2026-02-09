package ec.gob.sri.movil.internet.test.servlet;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.core.service.NoticiaBean;
import ec.gob.sri.movil.internet.servlet.DisplayImageServlet;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class TestDisplayImageServlet {

    private static final byte[] photo = new byte[]{(byte) 0xe0, 0x4f, (byte) 0xd0,
            0x20, (byte) 0xea, 0x3a, 0x69, 0x10, (byte) 0xa2, (byte) 0xd8, 0x08, 0x00, 0x2b,
            0x30, 0x30, (byte) 0x9d};

    @InjectMocks
    private final static DisplayImageServlet displayImageServlet = new DisplayImageServlet();

    @Mock
    private NoticiaBean noticiaBean;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private ServletOutputStream outputStream;

    @Test
    public void deberiaLlamarServlet() throws ServletException, IOException {
        Imagen imagen = new Imagen("image/jpg", TestDisplayImageServlet.photo, null);
        when(request.getParameter("id")).thenReturn("1");
        when(noticiaBean.obtenerImagenNoticia(1L)).thenReturn(Optional.of(imagen));
        when(response.getOutputStream()).thenReturn(outputStream);
        displayImageServlet.doGet(request, response);
        //Valido que se entregue la imagen
        verify(outputStream).flush();
        //Valido que el metodo se haya ejecutado 2 veces
        when(noticiaBean.obtenerImagenNoticia(1L)).thenReturn(Optional.<Imagen>absent());
        displayImageServlet.doGet(request, response);
        verify(noticiaBean, times(2)).obtenerImagenNoticia(1L);
    }

}
