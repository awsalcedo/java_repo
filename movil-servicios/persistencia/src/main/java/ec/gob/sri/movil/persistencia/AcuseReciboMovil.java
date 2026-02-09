package ec.gob.sri.movil.persistencia;

public class AcuseReciboMovil {
	
	private String identificacion;
	
	private String informacionAcuseRecibo;
	
	private Plantilla plantilla;
	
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
	public Plantilla getPlantilla() {
		return plantilla;
	}
	public void setPlantilla(Plantilla platilla) {
		this.plantilla = platilla;
	}
	public String getImagen() {
		return imagen;
	}
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	

}
