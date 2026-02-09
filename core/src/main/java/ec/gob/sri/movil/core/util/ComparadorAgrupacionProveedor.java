package ec.gob.sri.movil.core.util;

import ec.gob.sri.movil.api.comprobantes.AgrupacionProveedor;
import java.util.Comparator;


/**
 * Created by vovm010815 on 09/03/2016.
 */
public class ComparadorAgrupacionProveedor implements Comparator<AgrupacionProveedor> {
    @Override
    public int compare(AgrupacionProveedor o1, AgrupacionProveedor o2) {
        return o1.getRazonSocial().compareTo(o2.getRazonSocial());
    }
}
