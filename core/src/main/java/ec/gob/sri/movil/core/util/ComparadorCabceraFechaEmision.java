package ec.gob.sri.movil.core.util;

import ec.gob.sri.movil.api.comprobantes.ComprobanteRecibidoCabecera;
import java.util.Comparator;

public class ComparadorCabceraFechaEmision implements Comparator<ComprobanteRecibidoCabecera> {

	boolean inverse;

	public ComparadorCabceraFechaEmision(){
		inverse=false;
	}
	public ComparadorCabceraFechaEmision(boolean inverse){
		this.inverse=inverse;
	}

	@Override
	public int compare(ComprobanteRecibidoCabecera recibido, ComprobanteRecibidoCabecera recibidoComparar) {

		if(inverse){
			return compareInverseTo(recibido, recibidoComparar);
		}else {
			return recibido.getFechaEmision().compareTo(
					recibidoComparar.getFechaEmision());
		}
	}
	public int compareInverseTo(ComprobanteRecibidoCabecera recibido, ComprobanteRecibidoCabecera recibidoComparar) {
		long thisTime = recibido.getFechaEmision().getTime();
		long anotherTime = recibidoComparar.getFechaEmision().getTime();
		return (thisTime>anotherTime ? -1 : (thisTime==anotherTime ? 0 : 1));
	}
}
