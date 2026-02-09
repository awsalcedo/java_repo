package ec.gob.sri.movil.persistencia;

public class Plantilla extends PlantillaBase {

	private String bien;

	private String fechaAdquisicion;

	private String descripcion;

	private String establecimiento;

	private String provincia;

	private String canton;

	private String direccion;

	private String referencia;

	private String nombreFuncionario;

	private String fechaHecho;

	private String agencia;

	private String documentacionAdicional;

	public String getNombreFuncionario() {
		return nombreFuncionario;
	}
	public void setNombreFuncionario(String nombreFuncionario) {
		this.nombreFuncionario = nombreFuncionario;
	}
	public String getFechaHecho() {
		return fechaHecho;
	}
	public void setFechaHecho(String fechaHecho) {
		this.fechaHecho = fechaHecho;
	}
	public String getAgencia() {
		return agencia;
	}
	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}
	public String getBien() {
		return bien;
	}
	public void setBien(String bien) {
		this.bien = bien;
	}
	public String getFechaAdquisicion() {
		return fechaAdquisicion;
	}
	public void setFechaAdquisicion(String fechaAdquisicion) {
		this.fechaAdquisicion = fechaAdquisicion;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getEstablecimiento() {
		return establecimiento;
	}
	public void setEstablecimiento(String establecimiento) {
		this.establecimiento = establecimiento;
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
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getReferencia() {
		return referencia;
	}
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
	public String getDocumentacionAdicional() {
		return documentacionAdicional;
	}
	public void setDocumentacionAdicional(String documentacionAdicional) {
		this.documentacionAdicional = documentacionAdicional;
	}
}
