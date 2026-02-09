package ec.gob.sri.movil.core.common;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.channels.IllegalBlockingModeException;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;

public class NodoDisponibilidad {

    private static final Logger LOG = Logger.getLogger(NodoDisponibilidad.class.getName());

    public boolean disponibilidad(final String direccionIp, final int puerto, final int timeout) {
        try (final Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(direccionIp, puerto), timeout);
            return true;
        } catch (IOException | IllegalBlockingModeException | IllegalArgumentException e) {
            LOG.log(FINE, String.format("No se puede establecer conexión hacia '%s:%d' (timeout '%d')", direccionIp, puerto, timeout), e);
            return false;
        }
    }
}
