package ec.gob.sri.movil.api.turnos;

/**
 * Created by Victor Valencia on 01/10/2015.
 */
public class ColaAgenciaEntry {

    Integer id;
    String name;
    String queueType;
    Integer customersWaiting;
    Integer waitingTime;
    Integer serviceLevel;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getQueueType() {
        return queueType;
    }

    public void setQueueType(String queueType) {
        this.queueType = queueType;
    }

    public Integer getCustomersWaiting() {
        return customersWaiting;
    }

    public void setCustomersWaiting(Integer customersWaiting) {
        this.customersWaiting = customersWaiting;
    }

    public Integer getWaitingTime() {
        return waitingTime;
    }

    public Integer getWaitingTimeMinutes() {
        return waitingTime/60;
    }

    public void setWaitingTime(Integer waitingTime) {
        this.waitingTime = waitingTime;
    }

	public Integer getServiceLevel() {
		return serviceLevel;
	}

	public void setServiceLevel(Integer serviceLevel) {
		this.serviceLevel = serviceLevel;
	}
        
}
