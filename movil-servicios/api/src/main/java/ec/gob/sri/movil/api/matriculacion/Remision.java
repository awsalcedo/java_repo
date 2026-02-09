package ec.gob.sri.movil.api.matriculacion;

import java.util.List;

public class Remision {

    private String titulo;
    private String mensaje;
    private List<BeneficioRemision> beneficios;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public List<BeneficioRemision> getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(List<BeneficioRemision> beneficios) {
        this.beneficios = beneficios;
    }

}
