package ec.gob.sri.movil.api.turnos;

/**
 * Created by Victor Valencia on 01/10/2015.
 */
public class ServicioSDKAgencia {

    Integer id;
    String internalName;
    String externalName;
    String internalDescription;
    String externalDescription;
    Integer targetTransactionTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getInternalName() {
        return internalName;
    }

    public void setInternalName(String internalName) {
        this.internalName = internalName;
    }

    public String getExternalName() {
        return externalName;
    }

    public void setExternalName(String externalName) {
        this.externalName = externalName;
    }

    public String getInternalDescription() {
        return internalDescription;
    }

    public void setInternalDescription(String internalDescription) {
        this.internalDescription = internalDescription;
    }

    public String getExternalDescription() {
        return externalDescription;
    }

    public void setExternalDescription(String externalDescription) {
        this.externalDescription = externalDescription;
    }

    public Integer getTargetTransactionTime() {
        return targetTransactionTime;
    }

    public void setTargetTransactionTime(Integer targetTransactionTime) {
        this.targetTransactionTime = targetTransactionTime;
    }
}
