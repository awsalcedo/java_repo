package ec.gob.sri.movil.persistencia.entidad;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

@Entity
@Table(name = "PIT_NOTICIA")
public class NoticiaPortal implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "CODIGO_NOTICIA")
    private Long identificador;

    @Column(name = "FECHA_INICIO_PUBLICACION")
    @Temporal(TemporalType.DATE)
    private Date fechaIncioPublicacion;

    @Column(name = "TITULO")
    private String titulo;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "DESCRIPCION_GRANDE")
    private String descripcionGrande;

    @Lob
    @Column(name = "IMAGEN")
    @Basic(fetch = FetchType.LAZY)
    private byte[] imagen;

    @Column(name = "IMPORTANCIA")
    private boolean importancia;

    @Column(name = "ORDEN_MARQUESINA")
    private Integer ordenMarquesina;

    @Column(name = "ESTADO")
    private String estado;

    @Column(name = "FECHA_CREACION")
    @Temporal(TemporalType.DATE)
    private Date fechaCreacion;

    @Column(name = "FECHA_FIN_PUBLICACION")
    @Temporal(TemporalType.DATE)
    private Date fechaFinPublicacion;

    public Long getIdentificador() {
        return identificador;
    }

    public void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public Date getFechaIncioPublicacion() {
        return fechaIncioPublicacion;
    }

    protected void setFechaIncioPublicacion(Date fechaIncioPublicacion) {
        this.fechaIncioPublicacion = fechaIncioPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    protected void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    protected void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcionGrande() {
        return descripcionGrande;
    }

    protected void setDescripcionGrande(String descripcionGrande) {
        this.descripcionGrande = descripcionGrande;
    }

    public byte[] getImagen() {
        return imagen;
    }

    protected void setImagen(byte... imagen) {
        if (imagen != null) {
            this.imagen = Arrays.copyOf(imagen, imagen.length);
        }
    }

    public boolean isImportancia() {
        return importancia;
    }

    protected void setImportancia(boolean importancia) {
        this.importancia = importancia;
    }

    public Integer getOrdenMarquesina() {
        return ordenMarquesina;
    }

    protected void setOrdenMarquesina(Integer ordenMarquesina) {
        this.ordenMarquesina = ordenMarquesina;
    }

    public String getEstado() {
        return estado;
    }

    protected void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    protected void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaFinPublicacion() {
        return fechaFinPublicacion;
    }

    protected void setFechaFinPublicacion(Date fechaFinPublicacion) {
        this.fechaFinPublicacion = fechaFinPublicacion;
    }
}
