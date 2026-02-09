package ec.gob.sri.movil.persistencia.entidad;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

@Entity
@Table(name = "PIT_BANNER_MOVIL")
@NamedQueries(value = {
        @NamedQuery(
                name = "BannerMovil.obtenerBannerVigente",
                query = "SELECT bm FROM BannerMovil bm WHERE bm.habilitada = 'SI'")})
public class BannerMovil implements Serializable {

    private static final long serialVersionUID = -3519374992550225062L;

    @Id
    @Column(name = "CODIGO_BANNER_MOVIL")
    @SequenceGenerator(name = "PIT_SEQ_BANNER_MOVIL", sequenceName = "PIT_SEQ_BANNER_MOVIL", initialValue = 1, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PIT_SEQ_BANNER_MOVIL")
    private Long identificador;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FECHA_CREACION")
    private Date fechaCreacion;

    @Lob
    @Column(name = "IMAGEN", length = 100000)
    private byte[] imagen;

    @Column(name = "CONTENT_TYPE")
    private String contentType;

    @Column(name = "URL")
    private String url;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "HABILITADA")
    private String habilitada;

    public Long getIdentificador() {
        return identificador;
    }

    protected void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public byte[] getImagen() {
        return imagen;
    }

    protected void setImagen(byte... imagen) {
        if (imagen != null) {
            this.imagen = Arrays.copyOf(imagen, imagen.length);
        }
    }

    public String getContentType() {
        return contentType;
    }

    protected void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getUrl() {
        return url;
    }

    protected void setUrl(String url) {
        this.url = url;
    }

    public String getDescripcion() {
        return descripcion;
    }

    protected void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getHabilitada() {
        return habilitada;
    }

    protected void setHabilitada(String habilitada) {
        this.habilitada = habilitada;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    protected void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
