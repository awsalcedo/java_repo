package ec.gob.sri.movil.core.mapper;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.IntNode;
import ec.gob.sri.movil.api.turnos.Turno;

import java.io.IOException;

/**
 * Created by Victor Valencia on 13/10/2015.
 */
public class TurnosDeserializer extends JsonDeserializer<Turno> {
    @Override
    public Turno deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JsonProcessingException {
        final JsonNode node = jsonParser.getCodec().readTree(jsonParser);
        final int serviceId = (Integer) ((IntNode) node.get("serviceId")).numberValue();
        final int branchId = (Integer) ((IntNode) node.get("branchId")).numberValue();
        final String ticketNumber = node.get("ticketNumber").asText();
        final int visitId = (Integer) ((IntNode) node.get("visitId")).numberValue();

        return new Turno(serviceId, branchId,ticketNumber,visitId);
    }
}
