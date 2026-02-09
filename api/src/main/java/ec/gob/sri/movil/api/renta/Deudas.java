package ec.gob.sri.movil.api.renta;

public class Deudas {

    private RemisionDeuda sinRemision;
    private RemisionDeuda conRemision;

    public RemisionDeuda getSinRemision() {
        return sinRemision;
    }

    public void setSinRemision(RemisionDeuda sinRemision) {
        this.sinRemision = sinRemision;
    }

    public RemisionDeuda getConRemision() {
        return conRemision;
    }

    public void setConRemision(RemisionDeuda conRemision) {
        this.conRemision = conRemision;
    }
}
