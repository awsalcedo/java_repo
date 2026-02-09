package ec.gob.sri.movil.core.mapper;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import ec.gob.sri.movil.api.turnos.InfoContactoContenido;
import ec.gob.sri.movil.api.turnos.InfoContacto;
import ec.gob.sri.movil.api.turnos.InfoContactoDetalle;

public class InfoContactoDeserializer extends JsonDeserializer<InfoContacto>{

	@Override
	public InfoContacto deserialize(JsonParser jsonParser,
			DeserializationContext deserializationContext) throws IOException,JsonProcessingException {
        final JsonNode node = jsonParser.getCodec().readTree(jsonParser);
        final InfoContactoContenido contenidoC = new InfoContactoContenido();
        final InfoContactoDetalle contactoDetalle = new InfoContactoDetalle();
        contenidoC.setTitulo(node.get("titulo").asText());
        contenidoC.setNombre(node.get("nombre").asText());
        contenidoC.setIdentificacion(node.get("identificacion").asText());
        contenidoC.setCorreo(node.get("correo").asText());
        contenidoC.setTelefono(node.get("telefono").asText());
        contenidoC.setFecha(node.get("fecha").asText());

        contactoDetalle.setProvincia(node.get("provincia").asText());
        contactoDetalle.setCanton(node.get("canton").asText());
        contactoDetalle.setAgencia(node.get("agencia").asText());
        contactoDetalle.setHora(node.get("hora").asText());
        contactoDetalle.setDetalle(node.get("detalle").asText());
        contactoDetalle.setObtenerCorreoZonal(node.get("obtenerCorreoZonal").asText());
             
		return new InfoContacto(contenidoC, contactoDetalle);

	}

}
