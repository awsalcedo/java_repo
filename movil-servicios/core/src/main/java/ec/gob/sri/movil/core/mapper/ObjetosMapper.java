package ec.gob.sri.movil.core.mapper;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

import java.io.IOException;
import java.util.List;

/**
 * Created by Victor Valencia on 01/10/2015.
 */
public class ObjetosMapper {

    public <T> List<T> mapearObjetosALista(String objetosJson)throws IOException, JsonParseException, JsonMappingException {
        ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(objetosJson, new TypeReference<List<T>>(){});
    }

    public <T> T mapearObjeto(String objetoJson,Class<T> parametroClase)throws IOException, JsonParseException, JsonMappingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(objetoJson, parametroClase);
    }

    public <O,D extends JsonDeserializer> O deserializarObjeto(String objetoJson,Class<O> claseObjeto,D deserializador) throws IOException {

        final ObjectMapper mapeador = new ObjectMapper();
        final SimpleModule modulo = new SimpleModule();
        modulo.addDeserializer(claseObjeto, deserializador);
        mapeador.registerModule(modulo);
        return mapeador.readValue(objetoJson, claseObjeto);
    }

}
