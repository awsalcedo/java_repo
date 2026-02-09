package ec.gob.sri.movil.api.turnos;

/**
 * Created by Victor Valencia on 21/10/2015.
 */
public class CoutaCacheAgencia {

    Integer idAgenciaTurnos;
    Integer hora24;
    Integer couta;

    public CoutaCacheAgencia(Integer idAgenciaTurnos, Integer hora24, Integer couta) {
        this.idAgenciaTurnos = idAgenciaTurnos;
        this.hora24 = hora24;
        this.couta = couta;
    }

    public CoutaCacheAgencia(Integer idAgenciaTurnos, Integer hora24) {
        this.idAgenciaTurnos = idAgenciaTurnos;
        this.hora24 = hora24;
    }

    public Integer getIdAgenciaTurnos() {
        return idAgenciaTurnos;
    }

    public void setIdAgenciaTurnos(Integer idAgenciaTurnos) {
        this.idAgenciaTurnos = idAgenciaTurnos;
    }

    public Integer getHora24() {
        return hora24;
    }

    public void setHora24(Integer hora24) {
        this.hora24 = hora24;
    }

    @Override
    public String toString(){
       return idAgenciaTurnos +" - " +hora24;
    }

    public Integer getCouta() {
        return couta;
    }

    public void setCouta(Integer couta) {
        this.couta = couta;
    }
}
