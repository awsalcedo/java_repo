package ec.gob.sri.movil.api.agencia;

import com.wordnik.swagger.annotations.ApiModelProperty;

public class AgenciaAtributos {

	@ApiModelProperty(required = true, value = "Hora de inicio de la agencia")
    private String horaInicio;
    
    @ApiModelProperty(required = true, value = "Hora de fin de la agencia")
    private String horaFin;
    
    public AgenciaAtributos(){
    	
    }
    
    public String getHoraInicio() {
		return horaInicio;
	}


	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}



	public String getHoraFin() {
		return horaFin;
	}



	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}
	
}
