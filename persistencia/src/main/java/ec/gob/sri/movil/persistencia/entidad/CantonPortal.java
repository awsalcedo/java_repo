package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "PIT_CANTON")
public class CantonPortal implements Serializable {

    /**
     * Codigo de Serializacion
     */
    private static final long serialVersionUID = 8383679972486692225L;

    @Id
    @Column(name = "CODIGO_CANTON")
    private Long identificador;

    @Column(name = "NOMBRE")
    private String nombre;

    @OneToMany(mappedBy = "cantonPortal")
    private List<AgenciaPortal> agenciasPortal;

    @ManyToOne
    @JoinColumn(name = "CODIGO_PROVINCIA")
    private ProvinciaPortal provinciaPortal;

    public Long getIdentificador() {
        return identificador;
    }

    protected void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public String getNombre() {
        return nombre;
    }

    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<AgenciaPortal> getAgenciasPortal() {
        return agenciasPortal;
    }

    protected void setAgenciasPortal(List<AgenciaPortal> agenciasPortal) {
        this.agenciasPortal = agenciasPortal;
    }

    public ProvinciaPortal getProvinciaPortal() {
        return provinciaPortal;
    }

    protected void setProvinciaPortal(ProvinciaPortal provinciaPortal) {
        this.provinciaPortal = provinciaPortal;
    }
}
