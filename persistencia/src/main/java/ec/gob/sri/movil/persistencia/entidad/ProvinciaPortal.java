package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "PIT_PROVINCIA")
public class ProvinciaPortal implements Serializable {

    /**
     * Codigo de Serializacion
     */
    private static final long serialVersionUID = 5507539471025199523L;

    @Id
    @Column(name = "CODIGO_PROVINCIA")
    private Long identificador;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "PROVINCIA_MAPA")
    private String provinciaMapa;

    @OneToMany(mappedBy = "provinciaPortal", fetch = FetchType.EAGER)
    private List<CantonPortal> cantonesPortal;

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

    public List<CantonPortal> getCantonesPortal() {
        return cantonesPortal;
    }

    protected void setCantonesPortal(List<CantonPortal> cantonesPortal) {
        this.cantonesPortal = cantonesPortal;
    }

    public String getProvinciaMapa() {
        return provinciaMapa;
    }

    protected void setProvinciaMapa(String provinciaMapa) {
        this.provinciaMapa = provinciaMapa;
    }
}
