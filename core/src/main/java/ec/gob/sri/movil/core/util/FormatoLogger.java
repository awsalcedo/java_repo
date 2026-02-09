package ec.gob.sri.movil.core.util;

import java.io.Serializable;

import org.apache.log4j.Logger;

public final class FormatoLogger implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1215258965659311288L;

	private FormatoLogger()
	{}

	public static void logDebug(final Logger log, String mensaje) {
		if (log.isDebugEnabled()) {
			log.debug(mensaje);
		}
	}
	
	public static void logInfo(final Logger log, String mensaje) {
		if (log.isInfoEnabled()) {
			log.info(mensaje);
		}
	}
	
	public static void logDebug(final Logger log, String mensaje, Object... valores) {
		if (log.isDebugEnabled()) {
			log.debug(String.format(mensaje,valores));
		}
	}
	
}
