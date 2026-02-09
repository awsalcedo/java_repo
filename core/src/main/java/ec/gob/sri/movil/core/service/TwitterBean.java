package ec.gob.sri.movil.core.service;

import static java.lang.String.format;
import static java.util.logging.Level.FINE;
import static java.util.logging.Level.SEVERE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

import javax.ejb.Schedule;
import javax.ejb.Singleton;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;

import twitter4j.Paging;
import twitter4j.Status;
import twitter4j.Twitter;
import twitter4j.TwitterException;
import twitter4j.TwitterObjectFactory;
import twitter4j.auth.OAuth2Token;

import com.google.common.base.Optional;

import ec.gob.sri.movil.core.IntegracionTwitter;

@Singleton
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class TwitterBean {

    private static final Logger LOG = Logger.getLogger(TwitterBean.class.getName());
    private static final int NO_ES_RETWITT = -1;
    private static final int PRIMERA_PAGINA = 1;
    private static final int NUMERO_TWITTS = 100;

    @Inject
    @IntegracionTwitter
    private Instance<Twitter> twitters;
    private final ConcurrentHashMap<Long, String> cachedTwitts = new ConcurrentHashMap<Long, String>();

    @Schedule(minute = "*/5", hour = "*", persistent = false)
    private void loadTwitts() {
        LOG.log(FINE, "Cargando Twitts...");
        final Twitter twitter = twitters.get();
        try {
            final OAuth2Token oAuth2Token = twitter.getOAuth2Token();
            LOG.log(FINE, format("OAuth2Token: AccessToken[%s], TokenType[%s]", oAuth2Token.getAccessToken(), oAuth2Token.getTokenType()));
            final List<Status> twitts = twitter.getUserTimeline("srioficialec", new Paging(PRIMERA_PAGINA, NUMERO_TWITTS));
            if (twitts != null && !twitts.isEmpty()) {
                cachedTwitts.clear();
                for (final Status twitt : twitts) {
                    if (twitt.getInReplyToUserId() == NO_ES_RETWITT) {
                        cachedTwitts.put(twitt.getId(), TwitterObjectFactory.getRawJSON(twitt));
                    }
                }
            }
        } catch (TwitterException e) {
            // TODO lanzar excepcion
            LOG.log(SEVERE, format("Error al obtener los twitts. StatusCode: %d", e.getStatusCode()), e);
        }
    }

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public List<String> obtenerTwitts(final Optional<Long> idPaginacionOptional, final int cantidad) {
        if (cachedTwitts.isEmpty()) {
            loadTwitts();
        }
        if (!cachedTwitts.isEmpty()) {
            final List<String> retriveTwitts = new ArrayList<>();
            if (idPaginacionOptional.isPresent()) {
                agregarElementosDesde(idPaginacionOptional.get(), cantidad, retriveTwitts);
            } else {
                agregarElementos(cantidad, retriveTwitts);
            }
            return retriveTwitts;
        }
        return Collections.emptyList();
    }

    private void agregarElementos(final Integer cantidad, final List<String> retriveTwitts) {
        int contadorElementos = 0;
        for (final Map.Entry<Long, String> entry : cachedTwitts.entrySet()) {
            ++contadorElementos;
            if (agregarTwitt(cantidad, retriveTwitts, contadorElementos, entry.getValue())) {
                break;
            }
        }
    }

    private void agregarElementosDesde(final long idPaginacion, final int cantidad, final List<String> retriveTwitts) {
        int contadorElementos = 0;
        for (final Map.Entry<Long, String> entry : cachedTwitts.entrySet()) {
            if (entry.getKey() < idPaginacion) {
                ++contadorElementos;
                if (agregarTwitt(cantidad, retriveTwitts, contadorElementos, entry.getValue())) {
                    break;
                }
            }
        }
    }

    private boolean agregarTwitt(final int cantidad, final List<String> retriveTwitts, final int contadorElementos, final String entry) {
        retriveTwitts.add(entry);
        return contadorElementos == cantidad;
    }
}
