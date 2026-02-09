package ec.gob.sri.movil.api.general;

/**
 * Created by vovm010815 on 02/03/2016.
 */
public class TokenWrapper {

    private final String titulo;
    private final String cuerpo;

    public TokenWrapper(final String titulo, final String cuerpo) {
        this.titulo = titulo;
        this.cuerpo = cuerpo;
    }

    public String getContenido() {
        return this.titulo + " " + this.cuerpo;
    }
}
