package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "PIT_PARAMETRO_MOVIL")
public class ParametroMovil implements Serializable {

    /**
     * Código de serializacion
     */
    private static final long serialVersionUID = -8266341613667136990L;

    @Id
    @Column(name = "CODIGO_PARAMETRO_MOVIL")
    @SequenceGenerator(name = "PIT_SEQ_PARAMETRO_MOVIL", sequenceName = "PIT_SEQ_PARAMETRO_MOVIL", initialValue = 1, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PIT_SEQ_PARAMETRO_MOVIL")
    private Long identificador;

    @Column(name = "NOMBRE_PARAMETRO")
    private String nombreParametro;

    @Column(name = "VALOR_PARAMETRO")
    private String valorParametro;

    @Column(name = "ESTADO")
    private String estado;

    public Long getIdentificador() {
        return identificador;
    }

    public void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public String getNombreParametro() {
        return nombreParametro;
    }

    public void setNombreParametro(String nombreParametro) {
        this.nombreParametro = nombreParametro;
    }

    public String getValorParametro() {
        return valorParametro;
    }

    public void setValorParametro(String valorParametro) {
        this.valorParametro = valorParametro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
