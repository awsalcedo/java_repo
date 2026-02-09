package ec.gob.sri.movil.api.turnos;

/**
 * Created by Victor Valencia on 12/10/2015.
 */
public class InfoTurno {
        private Long idTurno;
        private String numeroTicket;
        private Integer tiempoEspera;
        private Integer tiempoTotalEspera;
        private Integer tiempoDesdeLlamado;

    public InfoTurno(Long idTurno, String numeroTicket, Integer tiempoEspera, Integer tiempoTotalEspera, Integer tiempoDesdeLlamado) {
        this.idTurno = idTurno;
        this.numeroTicket = numeroTicket;
        this.tiempoEspera = tiempoEspera;
        this.tiempoTotalEspera = tiempoTotalEspera;
        this.tiempoDesdeLlamado = tiempoDesdeLlamado;
    }

    public void setIdTurno(Long id)
        {
            this.idTurno = id;
        }

        public Long getIdTurno()
        {
            return this.idTurno;
        }

        public String getNumeroTicket()
        {
            return this.numeroTicket;
        }

        public void setNumeroTicket(String numeroTicket)
        {
            this.numeroTicket = numeroTicket;
        }

        public Integer getTiempoEspera()
        {
            return this.tiempoEspera;
        }

        public void setTiempoEspera(Integer tiempoEspera)
        {
            this.tiempoEspera = tiempoEspera;
        }

        public Integer getTiempoTotalEspera()
        {
            return this.tiempoTotalEspera;
        }

        public void setTiempoTotalEspera(Integer tiempoTotalEspera)
        {
            this.tiempoTotalEspera = tiempoTotalEspera;
        }

        public Integer getTiempoDesdeLlamado()
        {
            return this.tiempoDesdeLlamado;
        }

        public void setTiempoDesdeLlamado(Integer tiempoDesdeLlamado)
        {
            this.tiempoDesdeLlamado = tiempoDesdeLlamado;
        }
}
