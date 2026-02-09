package ec.gob.sri.movil.api.turnos;

public class InfoContacto {

	private InfoContactoContenido contenidoC;
	private InfoContactoDetalle contactoDetalle;
	
	public InfoContacto(InfoContactoContenido contenidoC, InfoContactoDetalle contactoDetalle) {
		
		this.contenidoC = contenidoC;
		this.contactoDetalle = contactoDetalle;
	}	

	public InfoContactoContenido getContenidoC() {
		return contenidoC;
	}

	public void setContenidoC(InfoContactoContenido contenidoC) {
		this.contenidoC = contenidoC;
	}

	public InfoContactoDetalle getContactoDetalle() {
		return contactoDetalle;
	}

	public void setContactoDetalle(InfoContactoDetalle contactoDetalle) {
		this.contactoDetalle = contactoDetalle;
	}	
}
