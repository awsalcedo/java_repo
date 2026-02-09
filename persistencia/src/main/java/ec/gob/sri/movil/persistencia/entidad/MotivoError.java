package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PIT_ERROR_MOVIL")
public class MotivoError implements Serializable {

    /**
     * Codigo de Serializacion
     */
    private static final long serialVersionUID = 7263579719705468366L;

    @Id
    @Column(name = "CODIGO_ERROR")
    private String codigo;

    @Column(name = "MENSAJE_ERROR")
    private String mensaje;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
