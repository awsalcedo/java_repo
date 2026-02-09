package ec.gob.sri.movil.api.turnos;

/**
 * Created by Victor Valencia on 01/10/2015.
 */
public class ColaAgencia {

    Integer id;
    Integer branchId;
    String name;
    String queueType;
    String branchName;
    Integer customersWaiting;
    Integer openServicePoints;
    Integer waitingTime;
    Integer appointmentWaitingTime;
    Integer estimatedWaitingTime;
    Integer customersServed;
    Integer numberOfServedServices;
    Integer serviceLevel;

    public Integer getCustomersServed() {
        return customersServed;
    }

    public void setCustomersServed(Integer customersServed) {
        this.customersServed = customersServed;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBranchId() {
        return branchId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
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

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Integer getCustomersWaiting() {
        return customersWaiting;
    }

    public void setCustomersWaiting(Integer customersWaiting) {
        this.customersWaiting = customersWaiting;
    }

    public Integer getOpenServicePoints() {
        return openServicePoints;
    }

    public void setOpenServicePoints(Integer openServicePoints) {
        this.openServicePoints = openServicePoints;
    }

    public Integer getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(Integer waitingTime) {
        this.waitingTime = waitingTime;
    }

    public Integer getAppointmentWaitingTime() {
        return appointmentWaitingTime;
    }

    public void setAppointmentWaitingTime(Integer appointmentWaitingTime) {
        this.appointmentWaitingTime = appointmentWaitingTime;
    }

    public Integer getEstimatedWaitingTime() {
        return estimatedWaitingTime;
    }

    public void setEstimatedWaitingTime(Integer estimatedWaitingTime) {
        this.estimatedWaitingTime = estimatedWaitingTime;
    }

	public Integer getNumberOfServedServices() {
		return numberOfServedServices;
	}

	public void setNumberOfServedServices(Integer numberOfServedServices) {
		this.numberOfServedServices = numberOfServedServices;
	}

	public Integer getServiceLevel() {
		return serviceLevel;
	}

	public void setServiceLevel(Integer serviceLevel) {
		this.serviceLevel = serviceLevel;
	}
    
}
