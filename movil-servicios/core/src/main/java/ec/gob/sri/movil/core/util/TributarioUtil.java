package ec.gob.sri.movil.core.util;

import java.util.ArrayList;
import java.util.List;

import ec.gob.sri.movil.api.comun.Tributario;
import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;

public final class TributarioUtil {

    private static final String RUC = "R";
    private static final String CEDULA = "C";
    private static final String PASAPORTE = "P";
    private static final int LONGITUD_CARACTERES_RUC = 13;

    private TributarioUtil() {
        //Constructor privado
    }

    public static List<Tributario> asignarContribuyentes(List<RucContribuyenteValue> rucContribuyentes) {
        List<Tributario> contribuyentes = null;
        if (rucContribuyentes != null && !rucContribuyentes.isEmpty()) {
            contribuyentes = new ArrayList<Tributario>();
            Tributario contribuyente;
            for (RucContribuyenteValue rucContribuyente : rucContribuyentes) {
                contribuyente = crearTributario();
                contribuyente.setIdentificacion(rucContribuyente.getNumeroRuc());
                contribuyente.setNombreComercial(rucContribuyente.getRazonSocial());
                //Asigno la clase del contribuyente Especial, Otros, Persona Natural, etc
                contribuyente.setClase(rucContribuyente.getEstadoPersonaNatural());
                contribuyente.setEstado(rucContribuyente.getEstadoSociedad());
                if (rucContribuyente.getNumeroRuc() != null) {
                    validarTipoIdentificacion(contribuyente, rucContribuyente);
                }
                contribuyentes.add(contribuyente);
            }
        }
        return contribuyentes;
    }

	private static Tributario crearTributario() {
		return new Tributario();
	}

    private static void validarTipoIdentificacion(Tributario contribuyente,
                                                  RucContribuyenteValue rucContribuyente) {
        if (rucContribuyente.getNumeroRuc().length() == LONGITUD_CARACTERES_RUC) {
            contribuyente.setTipoIdentificacion(RUC);
        } else if (rucContribuyente.getNumeroRuc().matches("\\d+") && rucContribuyente.getNumeroRuc().length() == 10) {
            contribuyente.setTipoIdentificacion(CEDULA);
        } else {
            contribuyente.setTipoIdentificacion(PASAPORTE);
        }
    }
}
