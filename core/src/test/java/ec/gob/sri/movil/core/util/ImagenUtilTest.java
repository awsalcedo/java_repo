package ec.gob.sri.movil.core.util;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import static org.hamcrest.core.Is.is;
import static org.junit.Assert.assertThat;

public class ImagenUtilTest {

    private static final String TIPO_CONTENIDO = "image/jpeg";
    @InjectMocks
    private ImagenUtil imagenUtil;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void debeRetornarLaImagenEnFormatoDataURIEmbebido() throws IOException {
        final InputStream imagenSri = ImagenUtilTest.class.getResourceAsStream("sri_logo_ec.jpg");
        final byte[] bytesImagenSri = IOUtils.toByteArray(imagenSri);
        final String dataUri = imagenUtil.dataUri(TIPO_CONTENIDO, bytesImagenSri);
        final BufferedReader dataUriPrecalculadoReader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("sri_logo_ec.txt")));
        assertThat(dataUri, is(dataUriPrecalculadoReader.readLine()));
        assertThat(dataUri, is("data:" + TIPO_CONTENIDO + ";base64," + new Base64().encodeAsString(bytesImagenSri)));
    }
}