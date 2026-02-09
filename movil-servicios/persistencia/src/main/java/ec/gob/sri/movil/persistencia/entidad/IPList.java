package ec.gob.sri.movil.persistencia.entidad;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Created by vovm010815 on 18/01/2016.
 */

@Entity
@Table(name = "AWB_IPLISTS")
@NamedQueries({
@NamedQuery(name = "consultaEstadoNumeroIntentosUsuario", query="SELECT new IPList (ip.intfallidos, ip.activo, ip.horaLogin) FROM IPList ip WHERE ip.usuario.codigoUsuario=:codigoUsuario and ip.ultimoIp=:ultimoIp")
})
public class IPList implements Serializable {
    private static final long serialVersionUID = 8912816494428140272L;
    @ManyToOne
    @JoinColumn(name = "CODIGO_USUARIO")
    private Usuario usuario;
    @Column(name = "INTFALLIDOS")
    private Long intfallidos;
    @Id
    @Column(name = "ULTIMOIP")
    private String ultimoIp;
    @Column(name = "ACTIVO")
    private String activo;
    @Id
    @Column(name = "HORALOGIN")
    private Long horaLogin;


    public IPList(){}

    public IPList(Long intfallidos, String activo, Long horaLogin) {
        this.intfallidos = intfallidos;
        this.activo = activo;
        this.horaLogin = horaLogin;
    }

    public Long getIntfallidos() {
        return intfallidos;
    }

    public void setIntfallidos(Long intfallidos) {
        this.intfallidos = intfallidos;
    }

    public String getUltimoIp() {
        return ultimoIp;
    }

    public void setUltimoIp(String ultimoIp) {
        this.ultimoIp = ultimoIp;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    public Long getHoraLogin() {
        return horaLogin;
    }

    public void setHoraLogin(Long horaLogin) {
        this.horaLogin = horaLogin;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

}
