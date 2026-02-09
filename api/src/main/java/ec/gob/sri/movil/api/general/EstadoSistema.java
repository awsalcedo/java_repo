package ec.gob.sri.movil.api.general;

import java.util.Date;
import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "estadoSistema")
public class EstadoSistema {

    @ApiModelProperty(required = false, value = "Mensaje de estado general del sistema")
    private String mensajeGeneral;

    @ApiModelProperty(required = false, value = "Bandera que indica si el mensaje es destacado o no, Por defecto, false; Obligatorio si se especifica un mensaje general")
    private boolean mensajeDestacado;

    @ApiModelProperty(required = true, value = "Fecha asociada a la consulta actual; Milisegundos")
    private Date fechaEstado;

    @ApiModelProperty(required = true, value = "Fecha y hora en la cual los datos de las agencias se actualizaron por ultima vez; Milisegundos")
    private Date fechaInfoAgencias;

    @ApiModelProperty(required = true, value = "Fecha en la que se actualizo el banner; Milisegundos")
    private Date fechaBanner;

    @ApiModelProperty(required = true, value = "Bandera que indica el estado de habilitacion global del sistema; El valor falso indica que ninguna de las consultas del sistema esta disponible. verdadero indica que todas las consultas estan eventualmente activas")
    private boolean habilitado;

    @ApiModelProperty(required = false, value = "Igual que 'estado' con la diferencia que excluye tramites (TR001) y los valores de 'mensajeSecundario' por compatibilidad hacia atras.")
    private List<EstadoConsulta> estadoConsultas;

    @ApiModelProperty(required = false, value = "Coleccion de objetos que indican el estado individual de las consultas; Si habilitado tiene el valor falso, no es necesario verificar el estado individual de las consultas")
    private List<EstadoConsulta> estado;

    public String getMensajeGeneral() {
        return mensajeGeneral;
    }

    public void setMensajeGeneral(String mensajeGeneral) {
        this.mensajeGeneral = mensajeGeneral;
    }

    public boolean isMensajeDestacado() {
        return mensajeDestacado;
    }

    public void setMensajeDestacado(boolean mensajeDestacado) {
        this.mensajeDestacado = mensajeDestacado;
    }

    public Date getFechaEstado() {
        return fechaEstado;
    }

    public void setFechaEstado(Date fechaEstado) {
        this.fechaEstado = fechaEstado;
    }

    public Date getFechaInfoAgencias() {
        return fechaInfoAgencias;
    }

    public void setFechaInfoAgencias(Date fechaInfoAgencias) {
        this.fechaInfoAgencias = fechaInfoAgencias;
    }

    public Date getFechaBanner() {
        return fechaBanner;
    }

    public void setFechaBanner(Date fechaBanner) {
        this.fechaBanner = fechaBanner;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public List<EstadoConsulta> getEstadoConsultas() {
        return estadoConsultas;
    }

    public void setEstadoConsultas(List<EstadoConsulta> estadoConsultas) {
        this.estadoConsultas = estadoConsultas;
    }

    public List<EstadoConsulta> getEstado() {
        return estado;
    }

    public void setEstado(List<EstadoConsulta> estado) {
        this.estado = estado;
    }
}
