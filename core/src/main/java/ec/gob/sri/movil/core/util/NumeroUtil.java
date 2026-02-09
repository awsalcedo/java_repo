package ec.gob.sri.movil.core.util;

import java.math.BigDecimal;

import static java.math.BigDecimal.ROUND_HALF_UP;

public final class NumeroUtil {

    private NumeroUtil() {
        // clase util
    }

    public static BigDecimal porcentaje(final double valor) {
        return BigDecimal.valueOf(valor).setScale(2, ROUND_HALF_UP);
    }
}
