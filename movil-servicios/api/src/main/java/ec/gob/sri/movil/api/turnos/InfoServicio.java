package ec.gob.sri.movil.api.turnos;

/**
 * Created by vovm010815 on 08/10/2015.
 */
public class InfoServicio implements Comparable<InfoServicio>{
    Integer idServicio;
    String nombreServicio;
    String descripcionExterna;
    Integer idCola;

     public InfoServicio(Integer servicioId, String nombreServicio,
                        String descripcionExterna) {
        this.idServicio = servicioId;
        this.nombreServicio = nombreServicio;
        this.descripcionExterna = descripcionExterna;
    }

    public Integer getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Integer idServicio) {
        this.idServicio = idServicio;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getDescripcionExterna() {
        return descripcionExterna;
    }

    public void setDescripcionExterna(String descripcionExterna) {
        this.descripcionExterna = descripcionExterna;
    }

    public Integer getIdCola() {
        return idCola;
    }

    public void setIdCola(Integer idCola) {
        this.idCola = idCola;
    }

    public int compareTo(InfoServicio o) {
        return this.getNombreServicio().compareTo(o.getNombreServicio());
    }

}
