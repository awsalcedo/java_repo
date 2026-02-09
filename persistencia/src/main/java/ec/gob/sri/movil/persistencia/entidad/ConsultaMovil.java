package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;
import java.util.List;

import javax.persistence.*;

@Entity
@Table(name = "PIT_CONSULTA_MOVIL")
public class ConsultaMovil implements Serializable {

    /**
     * Codigo de Serialización
     */
    private static final long serialVersionUID = 1090534280574741036L;

    @Id
    @Column(name = "CODIGO_CONSULTA_MOVIL")
    private String identificador;

    @Column(name = "NOMBRE_CONSULTA_MOVIL")
    private String nombre;

    @OneToMany(mappedBy = "consultaMovil")
    private List<EstadoConsultaMovil> estadoConsultaMovil;

    public List<EstadoConsultaMovil> getEstadoConsultaMovil() {
        return estadoConsultaMovil;
    }

    public void setEstadoConsultaMovil(List<EstadoConsultaMovil> estadoConsultaMovil) {
        this.estadoConsultaMovil = estadoConsultaMovil;
    }

    public String getIdentificador() {
        return identificador;
    }

    protected void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
