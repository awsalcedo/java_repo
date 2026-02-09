package ec.gob.sri.movil.api.turnos;

public class InfoContactoDetalle {

	private String provincia;
	private String canton;
	private String agencia;
	private String hora;
	private String detalle;
	private String obtenerCorreoZonal;
	
	public InfoContactoDetalle() {
		
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getCanton() {
		return canton;
	}

	public void setCanton(String canton) {
		this.canton = canton;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public String getHora() {
		return hora;
	}

	public void setHora(String hora) {
		this.hora = hora;
	}

	public String getDetalle() {
		return detalle;
	}

	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	public String getObtenerCorreoZonal() {
		return obtenerCorreoZonal;
	}

	public void setObtenerCorreoZonal(String obtenerCorreoZonal) {
		this.obtenerCorreoZonal = obtenerCorreoZonal;
	}
}
