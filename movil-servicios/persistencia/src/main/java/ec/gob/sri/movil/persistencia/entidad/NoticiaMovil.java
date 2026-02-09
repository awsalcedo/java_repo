package ec.gob.sri.movil.persistencia.entidad;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

@Entity
@Table(name = "PIT_NOTICIA_MOVIL")
public class NoticiaMovil implements Serializable {

    /**
     * Codigo de Serialización
     */
    private static final long serialVersionUID = 688174420204546558L;

    @Id
    @Column(name = "CODIGO_NOTICIA_MOVIL")
    @SequenceGenerator(name = "PIT_SEQ_NOTICIA_MOVIL", sequenceName = "PIT_SEQ_NOTICIA_MOVIL", initialValue = 1, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PIT_SEQ_NOTICIA_MOVIL")
    private Long identificador;

    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.DATE)
    private Date fecha;

    @Column(name = "TITULO")
    private String titulo;

    @Column(name = "CONTENIDO")
    private String contenido;

    @Column(name = "ESTADO")
    private String estado;

    @Column(name = "ORDEN_MARQUESINA")
    private Integer ordenMarquesina;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "CODIGO_NOTICIA", referencedColumnName = "CODIGO_NOTICIA")
    private NoticiaPortal noticiaPortal;

    @Lob
    @Column(name = "IMAGEN")
    @Basic(fetch = FetchType.LAZY)
    private byte[] imagen;

    @Column(name = "CONTENT_TYPE")
    private String contentType;

    @Column(name = "NOTICIA_PORTAL")
    private boolean presentarNoticiaPortal;

    public Long getIdentificador() {
        return identificador;
    }

    public void setIdentificador(Long identificador) {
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

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getOrdenMarquesina() {
        return ordenMarquesina;
    }

    public void setOrdenMarquesina(Integer ordenMarquesina) {
        this.ordenMarquesina = ordenMarquesina;
    }

    public NoticiaPortal getNoticiaPortal() {
        return noticiaPortal;
    }

    public void setNoticiaPortal(NoticiaPortal noticiaPortal) {
        this.noticiaPortal = noticiaPortal;
    }

    public byte[] getImagen() {
        return imagen;
    }

    public void setImagen(byte... imagen) {
        if (imagen != null) {
            this.imagen = Arrays.copyOf(imagen, imagen.length);
        }
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public boolean isPresentarNoticiaPortal() {
        return presentarNoticiaPortal;
    }

    public void setPresentarNoticiaPortal(boolean presentarNoticiaPortal) {
        this.presentarNoticiaPortal = presentarNoticiaPortal;
    }
}
