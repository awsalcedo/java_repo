package ec.gob.sri.movil.api.general;

import com.wordnik.swagger.annotations.ApiModel;

/**
 * Created by Victor Valencia on 12/10/2015.
 */

@ApiModel(value = "estadoSistema")
public class MensajeExitoTurnos {

    private Integer turnoId;
    private String mensaje;

    public MensajeExitoTurnos(String mensaje) {
        this.mensaje = mensaje;
    }

    public MensajeExitoTurnos(Integer turnoId, String mensaje) {
        this.turnoId = turnoId;
        this.mensaje = mensaje;
    }

    public Integer getTurnoId() {
        return turnoId;
    }

    public void setTurnoId(Integer turnoId) {
        this.turnoId = turnoId;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }


}
