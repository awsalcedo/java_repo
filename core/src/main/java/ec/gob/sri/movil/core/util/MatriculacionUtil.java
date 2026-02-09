package ec.gob.sri.movil.core.util;

import ec.gov.sri.vehiculos.excepcion.VehiculoDuplicadoException;
import ec.gov.sri.vehiculos.excepcion.VehiculoNoEncontradoException;
import ec.gov.sri.vehiculos.modelo.Vehiculo;
import ec.gov.sri.vehiculos.web.servicio.ServicioVehiculos;
import org.jboss.logging.Logger;


public final class MatriculacionUtil {

    private static final Logger LOGGER = Logger.getLogger(MatriculacionUtil.class);

    private MatriculacionUtil() {
        //Constructor privado
    }

    public static String consultarVehiculo(ServicioVehiculos servicioVehiculos, String placaCamv) {
        String tienePropietario = null;
        try {
            final Vehiculo vehiculoDTO = servicioVehiculos.consultarVehiculoPorPlacaCamv(placaCamv);
            if (vehiculoDTO != null) {
                if (vehiculoDTO.getTienePropietario()) {
                    tienePropietario = "SI";
                } else {
                    tienePropietario = "NO";
                }
            }
        } catch (VehiculoNoEncontradoException e) {
            LOGGER.trace("No se encontro el vehiculo con la placa o campv " + placaCamv, e);
        } catch (VehiculoDuplicadoException e) {
            LOGGER.trace("Existe más de un vehiculo con la placa o campv " + placaCamv, e);
        }
        return tienePropietario;
    }
}
