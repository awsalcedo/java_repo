package ec.gob.sri.movil.persistencia;

public class PlantillaTributaria {
    private String fecha;
    private String obtenerCorreoZonal;
    private TributariaDenuncia tributariaDenuncia;
    private TributariaDenunciado tributariaDenunciado;
    private TributariaDenunciante tributariaDenunciante;

    public TributariaDenuncia getTributariaDenuncia() {
        return tributariaDenuncia;
    }

    public void setTributariaDenuncia(TributariaDenuncia tributariaDenuncia) {
        this.tributariaDenuncia = tributariaDenuncia;
    }

    public TributariaDenunciado getTributariaDenunciado() {
        return tributariaDenunciado;
    }

    public void setTributariaDenunciado(TributariaDenunciado tributariaDenunciado) {
        this.tributariaDenunciado = tributariaDenunciado;
    }

    public TributariaDenunciante getTributariaDenunciante() {
        return tributariaDenunciante;
    }

    public void setTributariaDenunciante(TributariaDenunciante tributariaDenunciante) {
        this.tributariaDenunciante = tributariaDenunciante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getObtenerCorreoZonal() {
        return obtenerCorreoZonal;
    }

    public void setObtenerCorreoZonal(String obtenerCorreoZonal) {
        this.obtenerCorreoZonal = obtenerCorreoZonal;
    }
}
