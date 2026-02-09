package ec.gob.sri.movil.api.turnos;

/**
 * Created by vovm010815 on 20/10/2015.
 */
public class ServicioMovilAgencia {

    String name;
    Long id;
    String externalDescription;
    Integer estimatedWait;
    Integer waitingTime;
    public ServicioMovilAgencia(){}

    public ServicioMovilAgencia(String name, Long id, String externalDescription, Integer estimatedWait, Integer waitingTime) {
        this.name = name;
        this.id = id;
        this.externalDescription = externalDescription;
        this.estimatedWait = estimatedWait;
        this.waitingTime = waitingTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getEstimatedWait() {
        return estimatedWait;
    }

    public void setEstimatedWait(Integer estimatedWait) {
        this.estimatedWait = estimatedWait;
    }

    public Integer getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(Integer waitingTime) {
        this.waitingTime = waitingTime;
    }

	public String getExternalDescription() {
		return externalDescription;
	}

	public void setExternalDescription(String externalDescription) {
		this.externalDescription = externalDescription;
	}
    
}
