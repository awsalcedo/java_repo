package ec.gob.sri.movil.core.security;

import static ec.gob.sri.movil.core.util.FormatoLogger.logInfo;
import static org.junit.Assert.assertEquals;
import io.jsonwebtoken.Claims;

import java.io.UnsupportedEncodingException;

import org.apache.log4j.Logger;
import org.joda.time.DateTime;
import org.junit.Test;

/**
 * Created by vovm010815 on 28/12/2015.
 */
public class JwtTest {
	
	private static final Logger LOGGER = Logger.getLogger(JwtTest.class);

    @Test
    public void testJWTGeneratorParser(){

        JwtTokenGenerator generador = new JwtTokenGenerator(new DateTime());
        JwtTokenParser parser;
        String token;
        Claims claims;
        try {
            token = generador.generate("1002068870",12L,13L , "RAZON SOCIAL PRUEBA",2000L);
            parser = new JwtTokenParser();
            claims = parser.parse(token);

            assertEquals("1002068870", claims.get("identificacion"));
            long codigoUsuario = new Long (claims.get("codigoUsuario").toString());
            assertEquals(12L,codigoUsuario);
            long codigoPersona = new Long (claims.get("codigoPersona").toString());
            assertEquals(13L,codigoPersona);
            assertEquals("RAZON SOCIAL PRUEBA",claims.get("razonSocial"));


        } catch (UnsupportedEncodingException e) {
        	logInfo(LOGGER, e.getMessage());
        }


    }

}
