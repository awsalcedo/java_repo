package ec.gob.sri.movil.api.turnos;

import java.util.Date;

/**
 * Created by Victor Valencia on 05/10/2015.
 */

public class Turno {

   Integer idServicio;
   Integer idAgencia;
   String numeroTicket;
   Integer idTurno;
   Long tiempoEmision;
   String mensaje;
   Integer contribuyentesEnEspera;
   Integer maximoTiempoEspera;


    public Turno() {
    }

    public Turno(Integer idServicio, Integer idAgencia, String numeroTicket, Integer idTurno) {
        this.idServicio = idServicio;
        this.idAgencia = idAgencia;
        this.numeroTicket = numeroTicket;
        this.idTurno = idTurno;
        this.tiempoEmision = new Date().getTime();
    }

    public Integer getIdServicio() {
        return idServicio;
    }

   public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

   public Integer getIdAgencia() {
        return idAgencia;
    }

   public void setIdAgencia(Integer idAgencia) {
        this.idAgencia = idAgencia;
    }

   public String getNumeroTicket() {
        return numeroTicket;
    }

   public void setNumeroTicket(String numeroTicket) {
        this.numeroTicket = numeroTicket;
    }

   public Integer getIdTurno() {
        return idTurno;
    }

   public void setIdTurno(Integer idTurno) {
        this.idTurno = idTurno;
    }

    public Long getTiempoEmision() {
        return tiempoEmision;
    }

    public void setTiempoEmision(Long tiempoEmision) {
        this.tiempoEmision = tiempoEmision;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Integer getContribuyentesEnEspera() {
        return contribuyentesEnEspera;
    }

    public void setContribuyentesEnEspera(Integer contribuyentesEnEspera) {
        this.contribuyentesEnEspera = contribuyentesEnEspera;
    }

    public Integer getMaximoTiempoEspera() {
        return maximoTiempoEspera;
    }

    public void setMaximoTiempoEspera(Integer maximoTiempoEspera) {
        this.maximoTiempoEspera = maximoTiempoEspera;
    }
}
