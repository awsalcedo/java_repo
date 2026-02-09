package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.core.IntegracionTwitter;
import ec.gob.sri.movil.persistencia.dao.ParametroMovilStore;
import twitter4j.Twitter;
import twitter4j.TwitterFactory;
import twitter4j.conf.ConfigurationBuilder;

import javax.enterprise.inject.Produces;
import javax.inject.Inject;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;

public class TwitterProducer {

    private static final Logger LOGGER = Logger.getLogger(TwitterProducer.class.getName());
    private static final int HTTP_CONNECTION_TIMEOUT = 5000;
    private static final int HTTP_READ_TIMEOUT = 10000;
    private static final int HTTP_STREAMING_READ_TIMEOUT = 10000;

    @Inject
    private ParametroMovilStore parametroMovilStore;

    @Produces
    @IntegracionTwitter
    Twitter twitterApi() {
        LOGGER.log(FINE, "Creando nueva instancia de Twitter...");
        final ConfigurationBuilder configurationBuilder = new ConfigurationBuilder();
        configurationBuilder.setApplicationOnlyAuthEnabled(true);
        configurationBuilder.setOAuthConsumerKey(parametroMovilStore.obtenerPorNombre("TCK").getValorParametro());
        configurationBuilder.setOAuthConsumerSecret(parametroMovilStore.obtenerPorNombre("TCS").getValorParametro());
        configurationBuilder.setIncludeEntitiesEnabled(true);
        configurationBuilder.setIncludeMyRetweetEnabled(false);
        configurationBuilder.setJSONStoreEnabled(true);
        configurationBuilder.setHttpConnectionTimeout(HTTP_CONNECTION_TIMEOUT);
        configurationBuilder.setHttpReadTimeout(HTTP_READ_TIMEOUT);
        configurationBuilder.setHttpStreamingReadTimeout(HTTP_STREAMING_READ_TIMEOUT);
        return new TwitterFactory(configurationBuilder.build()).getInstance();
    }
}
