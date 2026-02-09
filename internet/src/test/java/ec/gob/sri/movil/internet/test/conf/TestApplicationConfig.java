package ec.gob.sri.movil.internet.test.conf;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.runners.MockitoJUnitRunner;

import ec.gob.sri.movil.internet.conf.ApplicationConfig;

@RunWith(MockitoJUnitRunner.class)
public class TestApplicationConfig {

    private static final ApplicationConfig appConfig = new ApplicationConfig();

    @Test
    public void probarIncializacion() {
        appConfig.getSingletons();
    }

}
