package ec.gob.sri.movil.ws.util;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.MotivoErrorBean;

import javax.inject.Inject;
import javax.ws.rs.core.Response;

import static java.lang.String.format;

public class RespuestaErrorFactory {

    @Inject
    private MotivoErrorBean motivoErrorBean;

    public Response noEncontradoConMensaje(final String mensaje) {
        final DetalleError detalleError = new DetalleError("NA001", mensaje);
        return Response.status(Response.Status.NOT_FOUND)
                .entity(detalleError)
                .type(MediaTypeRest.APPLICATION_JSON)
                .build();
    }

    public Response noEncontradoConMensajeYCodigo(final String codigo, final String mensaje) {
        final DetalleError detalleError = new DetalleError(codigo, mensaje);
        return Response.status(Response.Status.NOT_FOUND)
                .entity(detalleError)
                .type(MediaTypeRest.APPLICATION_JSON)
                .build();
    }

    public Response prohibidoConMensajeYCodigo(final String codigo, final String mensaje) {
        final DetalleError detalleError = new DetalleError(codigo, mensaje);
        return Response.status(Response.Status.FORBIDDEN)
                .entity(detalleError)
                .type(MediaTypeRest.APPLICATION_JSON)
                .build();
    }

    public Response noEncontradoConCodigo(final String codigo) {
        return conCodigo(codigo, Response.Status.NOT_FOUND, null);
    }

    public Response noEncontradoConCodigo(final String codigo, final String argumento) {
        return conCodigo(codigo, Response.Status.NOT_FOUND, argumento);
    }

    public Response conCodigo(final String codigo, final Response.Status estado) {
        return conCodigo(codigo, estado, null);
    }

    public Response conCodigo(final String codigo, final Response.Status estado, final String argumento) {
        final String mensaje = motivoErrorBean.obtenerDetalleError(codigo);
        final StringBuilder mensajeUsuario = new StringBuilder();
        if (null == argumento) {
            mensajeUsuario.append(mensaje);
        } else {
            if ("MV003".equalsIgnoreCase(codigo)) {
                mensajeUsuario.append(format(mensaje, argumento));
            } else {
                mensajeUsuario.append(mensaje).append(' ').append(argumento);
            }
        }
        final DetalleError detalleError = new DetalleError(codigo, mensajeUsuario.toString());
        return Response.status(estado)
                .entity(detalleError)
                .type(MediaTypeRest.APPLICATION_JSON)
                .build();
    }
}
