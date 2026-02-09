package ec.gob.sri.movil.api.general;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "estadoConsulta")
public class EstadoConsulta {

    @ApiModelProperty(required = true, value = "Codigo de identificacion de la consulta")
    private String idConsulta;

    @ApiModelProperty(required = true, value = "Indica el estado de habilitacion de la consulta; El valor falso indica que la consulta no se encuentra activa")
    private boolean habilitada;

    @ApiModelProperty(required = true, value = "Mensaje secundario de estado de la consulta; Usualmente indica indisponibilidades programadas del sistema")
    private String mensajeSecundario;

    public String getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(String idConsulta) {
        this.idConsulta = idConsulta;
    }

    public boolean isHabilitada() {
        return habilitada;
    }

    public void setHabilitada(boolean habilitada) {
        this.habilitada = habilitada;
    }

    public String getMensajeSecundario() {
        return mensajeSecundario;
    }

    public void setMensajeSecundario(String mensajeSecundario) {
        this.mensajeSecundario = mensajeSecundario;
    }
}
