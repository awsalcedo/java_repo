package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.dao.NoticiaMovilStore;
import ec.gob.sri.movil.persistencia.dao.NoticiaPortalStore;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.util.List;
import java.util.logging.Logger;

import static java.lang.String.format;
import static java.util.logging.Level.FINE;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class NoticiaBean {

    private static final Logger LOG = Logger.getLogger(NoticiaBean.class.getName());
    private static final int MAXIMO_NOTICIAS_DESTACADAS = 4;

    @Inject
    private NoticiaMovilStore noticiaMovilStore;
    @Inject
    private NoticiaPortalStore noticiaPortalStore;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public List<Noticia> obtenerNoticiasDestacadas() {
        final List<Noticia> noticiasDestacadas = noticiaMovilStore.obtenerDestacadas();
        if (noticiasDestacadas.isEmpty()) {
            return noticiaPortalStore.obtenerDestacadas(MAXIMO_NOTICIAS_DESTACADAS);
        }
        return noticiasDestacadas;
    }

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public List<NoticiaResumen> obtenerNoticiasResumen(final int inicio, final int cantidad) {
        final List<NoticiaResumen> noticias = noticiaMovilStore.obtenerNoticias(inicio, cantidad);
        if (noticias.isEmpty()) {
            final List<Long> noticiasDestacadas = noticiaPortalStore.obtenerIdsDestacadas(MAXIMO_NOTICIAS_DESTACADAS);
            return noticiaPortalStore.obtenerNoticiasExcluyendoLaLista(noticiasDestacadas, inicio, cantidad);
        }
        return noticias;
    }

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public Optional<Imagen> obtenerImagenNoticia(final Long identificador) {
        try {
            return Optional.of(noticiaMovilStore.obtenerImagen(identificador));
        } catch (NoResultadosException e1) {
            LOG.log(FINE, format("No se encontró imagen de la noticia '%s' en db de movil.", identificador), e1);
            try {
                return Optional.of(noticiaPortalStore.obtenerImagen(identificador));
            } catch (NoResultadosException e2) {
                LOG.log(FINE, format("No se encontró imagen de la noticia '%s' en db de portal.", identificador), e2);
                return Optional.absent();
            }
        }
    }

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public Optional<Noticia> obtenerNoticia(final Long identificador) {
        try {
            return Optional.of(noticiaMovilStore.obtenerNoticia(identificador));
        } catch (NoResultadosException e1) {
            LOG.log(FINE, format("No se encontró noticia '%s' en db de movil.", identificador), e1);
            try {
                return Optional.of(noticiaPortalStore.obtenerNoticia(identificador));
            } catch (NoResultadosException e2) {
                LOG.log(FINE, format("No se encontró noticia '%s' en db de portal.", identificador), e2);
                return Optional.absent();
            }
        }
    }
}
