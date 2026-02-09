package ec.gob.sri.movil.api.turnos;

import java.util.Map;

/**
 * Created by Victor Valencia on 01/10/2015.
 */
public class AgenciaTurnos {

    private Integer id;
    private String name ;
    private Integer customersWaiting;
    private Integer openServicePoints;
    private Integer maxWaitingTime;
    private Integer averageWaitingTime;
    private Integer totalWaitingTime;
    private Integer maxCurrentWaitingTime;
    private Integer averageCurrentWaitingTime;
    private Integer totalCurrentWaitingTime;
    private Integer customersBeingServed;
    private Map<String, String> parameters;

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

    public Integer getMaxWaitingTime() {
        return maxWaitingTime;
    }

    public void setMaxWaitingTime(Integer maxWaitingTime) {
        this.maxWaitingTime = maxWaitingTime;
    }

    public Integer getAverageWaitingTime() {
        return averageWaitingTime;
    }

    public void setAverageWaitingTime(Integer averageWaitingTime) {
        this.averageWaitingTime = averageWaitingTime;
    }

    public Integer getTotalWaitingTime() {
        return totalWaitingTime;
    }

    public void setTotalWaitingTime(Integer totalWaitingTime) {
        this.totalWaitingTime = totalWaitingTime;
    }

    public Integer getCustomersBeingServed() {
        return customersBeingServed;
    }

    public void setCustomersBeingServed(Integer customersBeingServed) {
        this.customersBeingServed = customersBeingServed;
    }

    public Map<String, String> getParameters() {
        return parameters;
    }

    public void setParameters(Map<String, String> parameters) {
        this.parameters = parameters;
    }

	public Integer getMaxCurrentWaitingTime() {
		return maxCurrentWaitingTime;
	}

	public void setMaxCurrentWaitingTime(Integer maxCurrentWaitingTime) {
		this.maxCurrentWaitingTime = maxCurrentWaitingTime;
	}

	public Integer getAverageCurrentWaitingTime() {
		return averageCurrentWaitingTime;
	}

	public void setAverageCurrentWaitingTime(Integer averageCurrentWaitingTime) {
		this.averageCurrentWaitingTime = averageCurrentWaitingTime;
	}

	public Integer getTotalCurrentWaitingTime() {
		return totalCurrentWaitingTime;
	}

	public void setTotalCurrentWaitingTime(Integer totalCurrentWaitingTime) {
		this.totalCurrentWaitingTime = totalCurrentWaitingTime;
	}

}


