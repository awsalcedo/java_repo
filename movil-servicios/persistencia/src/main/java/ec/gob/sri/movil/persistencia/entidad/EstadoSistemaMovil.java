package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "PIT_ESTADO_SISTEMA")
public class EstadoSistemaMovil implements Serializable {

    /**
     * Codigo de Serialización
     */
    private static final long serialVersionUID = -4418799123694034341L;

    @Id
    @Column(name = "CODIGO_ESTADO_SISTEMA")
    private Long identificador;

    @Column(name = "MENSAJE_GENERAL")
    private String mensajeGeneral;

    @Column(name = "MENSAJE_DESTACADO")
    private String mensajeDestacado;

    @Column(name = "FECHA_ESTADO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEstado;

    @Column(name = "FECHA_INFORMACION_AGENCIAS")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInformacionAgencias;

    @Column(name = "FECHA_BANNER")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBanner;

    @Column(name = "HABILITADO")
    private boolean habilitado;

    @OneToMany(mappedBy = "estadoSistemaMovil")
    private List<EstadoConsultaMovil> estadosConsultasMoviles;

    public Long getIdentificador() {
        return identificador;
    }

    protected void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public String getMensajeGeneral() {
        return mensajeGeneral;
    }

    protected void setMensajeGeneral(String mensajeGeneral) {
        this.mensajeGeneral = mensajeGeneral;
    }

    public String getMensajeDestacado() {
        return mensajeDestacado;
    }

    protected void setMensajeDestacado(String mensajeDestacado) {
        this.mensajeDestacado = mensajeDestacado;
    }

    public Date getFechaEstado() {
        return fechaEstado;
    }

    protected void setFechaEstado(Date fechaEstado) {
        this.fechaEstado = fechaEstado;
    }

    public Date getFechaInformacionAgencias() {
        return fechaInformacionAgencias;
    }

    public void setFechaInformacionAgencias(Date fechaInformacionAgencias) {
        this.fechaInformacionAgencias = fechaInformacionAgencias;
    }

    public Date getFechaBanner() {
        return fechaBanner;
    }

    protected void setFechaBanner(Date fechaBanner) {
        this.fechaBanner = fechaBanner;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    protected void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public List<EstadoConsultaMovil> getEstadosConsultasMoviles() {
        return estadosConsultasMoviles;
    }

    protected void setEstadosConsultasMoviles(
            List<EstadoConsultaMovil> estadosConsultasMoviles) {
        this.estadosConsultasMoviles = estadosConsultasMoviles;
    }
}
