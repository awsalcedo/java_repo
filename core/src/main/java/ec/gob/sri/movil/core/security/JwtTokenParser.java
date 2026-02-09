package ec.gob.sri.movil.core.security;

import ec.gob.sri.movil.core.util.Constantes;
import io.jsonwebtoken.*;

import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.security.Key;

/**
 * Created by vovm010815 on 28/12/2015.
 */
public class JwtTokenParser {

    private Claims claims;

    public Claims parse(String token) throws UnsupportedEncodingException{

        SignatureAlgorithm hs512 = SignatureAlgorithm.HS512;

        Key secretKey = new SecretKeySpec(Constantes.JWT_SEED.getBytes("UTF-8"), hs512.getJcaName());

        claims = Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token).getBody();
      return claims;
    }

    public Claims getClaims() {
        return claims;
    }
}
