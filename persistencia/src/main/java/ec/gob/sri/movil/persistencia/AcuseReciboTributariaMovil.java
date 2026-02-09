package ec.gob.sri.movil.persistencia;

public class AcuseReciboTributariaMovil {
    private String identificacion;
    private String informacionAcuseRecibo;
    private PlantillaTributaria plantillaTributaria;
    private String imagen;

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getInformacionAcuseRecibo() {
        return informacionAcuseRecibo;
    }

    public void setInformacionAcuseRecibo(String informacionAcuseRecibo) {
        this.informacionAcuseRecibo = informacionAcuseRecibo;
    }

    public PlantillaTributaria getPlantillaTributaria() {
        return plantillaTributaria;
    }

    public void setPlantillaTributaria(PlantillaTributaria plantillaTributaria) {
        this.plantillaTributaria = plantillaTributaria;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
