/**
 * Clase MensajeServidor.java 10 de may. de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.web.api.facturacion;

import java.util.concurrent.ConcurrentHashMap;

public final class MensajeServidor extends ConcurrentHashMap {

    public static final String TEXTO = "texto";

    public MensajeServidor(String mensaje) {
        put(TEXTO, mensaje);
    }
}