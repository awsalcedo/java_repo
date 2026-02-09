package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.banner.Banner;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.core.util.ImagenUtil;
import ec.gob.sri.movil.persistencia.dao.BannerMovilStore;
import ec.gob.sri.movil.persistencia.entidad.BannerMovil;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.util.logging.Logger;

import static com.google.common.base.Optional.fromNullable;
import static java.util.logging.Level.FINEST;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class BannerMovilBean {

    private static final Logger LOG = Logger.getLogger(BannerMovilBean.class.getName());
    @Inject
    private BannerMovilStore bannerMovilStore;
    @Inject
    private ImagenUtil imagenUtil;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public Banner obtenerBanner() {
        final Banner banner = new Banner();
        try {
            final BannerMovil bannerMovil = bannerMovilStore.obtenerBannerVigente();
            banner.setImagen64(dataUri(fromNullable(bannerMovil.getContentType()), fromNullable(bannerMovil.getImagen())));
            banner.setUrl(bannerMovil.getUrl());
        } catch (NoResultadosException e) {
            LOG.log(FINEST, "No se encontró ningún banner activo.", e);
            banner.setPredeterminado(true);
        }
        return banner;
    }

    private String dataUri(final Optional<String> tipoContenidoOpcional, final Optional<byte[]> imagenOpcional) {
        if (tipoContenidoOpcional.isPresent() && imagenOpcional.isPresent()) {
            return imagenUtil.dataUri(tipoContenidoOpcional.get(), imagenOpcional.get());
        }
        return null;
    }
}
