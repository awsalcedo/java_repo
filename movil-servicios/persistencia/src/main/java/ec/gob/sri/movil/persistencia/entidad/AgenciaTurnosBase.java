package ec.gob.sri.movil.persistencia.entidad;

import ec.gob.sri.movil.api.enumeracion.Estado;

import javax.persistence.*;

/**
 * Created by Victor Valencia on 29/09/2015.
 */

@Entity
@Table(name = "PIT_AGENCIA_TURNO")
public class AgenciaTurnosBase {

    @Id
    @Column(name = "CODIGO_AGENCIA_TURNO")
    private Long identificador;

    @Column(name = "CODIGO_TURNO_AGENCIA")
    private Integer codigoAgenciaTurnos;

    @Column(name = "CUOTA_DIARIA")
    private Integer coutaDiaria;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO")
    private Estado estado;

    public Long getIdentificador() {
        return identificador;
    }

    public void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public Integer getCodigoAgenciaTurnos() {
        return codigoAgenciaTurnos;
    }

    public void setCodigoAgenciaTurnos(Integer codigoAgenciaTurnos) {
        this.codigoAgenciaTurnos = codigoAgenciaTurnos;
    }

    public Integer getCoutaDiaria() {
        return coutaDiaria;
    }

    public void setCoutaDiaria(Integer coutaDiaria) {
        this.coutaDiaria = coutaDiaria;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
