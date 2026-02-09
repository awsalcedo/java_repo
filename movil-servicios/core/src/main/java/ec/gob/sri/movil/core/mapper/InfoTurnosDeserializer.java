package ec.gob.sri.movil.core.mapper;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.IntNode;
import com.fasterxml.jackson.databind.node.LongNode;
import ec.gob.sri.movil.api.turnos.InfoTurno;

import java.io.IOException;

/**
 * Created by Victor Valencia on 20/10/2015.
 */
public class InfoTurnosDeserializer  extends JsonDeserializer<InfoTurno> {
    @Override
    public InfoTurno deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JsonProcessingException {
        final JsonNode node = jsonParser.getCodec().readTree(jsonParser);
        final String numeroTicket = node.get("ticketId").asText();
        final long idTurno = (Long) ((LongNode) node.get("id")).numberValue();
        final int tiempoEspera = (Integer) ((IntNode) node.get("waitingTime")).numberValue();
        final int tiempoTotalEspera = (Integer) ((IntNode) node.get("totalWaitingTime")).numberValue();
        final int tiempoDesdeLlamado = (Integer) ((IntNode) node.get("timeSinceCalled")).numberValue();

        return new  InfoTurno(idTurno, numeroTicket, tiempoEspera, tiempoTotalEspera, tiempoDesdeLlamado);
    }
}
