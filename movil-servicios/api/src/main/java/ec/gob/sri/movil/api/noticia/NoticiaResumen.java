package ec.gob.sri.movil.api.noticia;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "noticiaResumen")
public class NoticiaResumen {

    @ApiModelProperty(required = true, value = "Identificador de la noticia")
    protected String identificador;

    @ApiModelProperty(required = true, value = "Fecha de creacion de la noticia en milisegundos")
    protected Date fecha;

    @ApiModelProperty(required = true, value = "Titulo de la noticia")
    protected String titulo;

    public NoticiaResumen(final Long identificador, final Date fecha, final String titulo) {
        this.identificador = String.valueOf(identificador);
        this.fecha = fecha;
        this.titulo = titulo;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
