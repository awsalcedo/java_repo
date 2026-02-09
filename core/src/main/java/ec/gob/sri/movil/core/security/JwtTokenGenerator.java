package ec.gob.sri.movil.core.security;

import ec.gob.sri.movil.core.util.Constantes;
import io.jsonwebtoken.SignatureAlgorithm;
import org.joda.time.DateTime;
import io.jsonwebtoken.Jwts;

import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.security.Key;

/**
 * Created by Victor Valencia on 22/12/2015.
 */
public class JwtTokenGenerator {


    private final DateTime currentTime;

    public JwtTokenGenerator(DateTime currentTime) {

        this.currentTime = currentTime;
    }

    public String generate(String identificacion, Long codigoUsuario, Long codigoPersona, String razonSocial, Long timeout) throws UnsupportedEncodingException {

        SignatureAlgorithm hs512 = SignatureAlgorithm.HS512;

        Key secretKey = new SecretKeySpec(Constantes.JWT_SEED.getBytes("UTF-8"), hs512.getJcaName());

        String token = Jwts.builder()
                .claim("identificacion", identificacion)
                .claim("codigoUsuario",codigoUsuario)
                .claim("codigoPersona", codigoPersona)
                .claim("razonSocial", razonSocial)
                .claim("validoHasta", currentTime.getMillis() + timeout)
                .signWith(hs512, secretKey )
                .compact();

        return token;
    }
}
