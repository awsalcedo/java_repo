package ec.gob.sri.movil.core.util;

import org.jboss.shrinkwrap.resolver.api.maven.Maven;

import java.io.File;

public final class LibreriaResolver {

    private static final String POM_XML = "pom.xml";

    private LibreriaResolver() {
    }

    public static File[] guava() {
        return Maven.resolver()
                .loadPomFromFile(POM_XML)
                .resolve("com.google.guava:guava:jar:cdi1.0:15.0")
                .withTransitivity()
                .asFile();
    }

    public static File sriFacturacionServicioClient() {
        return Maven.resolver()
                .loadPomFromFile(POM_XML)
                .resolve("ec.gob.sri:sri-facturacion-servicio:jar:client:4.0")
                .withTransitivity()
                .asSingleFile();
    }

    public static File[] springContext() {
        return Maven.resolver()
                .loadPomFromFile(POM_XML)
                .resolve("org.springframework:spring-context:3.2.2.RELEASE")
                .withTransitivity()
                .asFile();
    }

    public static File springRmiCompatibility() {
        return Maven.resolver()
                .loadPomFromFile(POM_XML)
                .resolve("org.springframework:spring-rmi-compatibility:2.5.6")
                .withTransitivity()
                .asSingleFile();
    }

    public static File seguimientoTramitesApiClient() {
        return Maven.resolver()
                .loadPomFromFile(POM_XML)
                .resolve("ec.gob.sri.tramites:seguimiento-tramites-api:jar:client:1.0-SNAPSHOT")
                .withTransitivity()
                .asSingleFile();
    }

    public static File commonsCodec() {
        return Maven.resolver()
                .loadPomFromFile(POM_XML)
                .resolve("commons-codec:commons-codec:1.5")
                .withTransitivity()
                .asSingleFile();
    }

    public static File jodaTime() {
        return Maven.resolver()
                .loadPomFromFile(POM_XML)
                .resolve("joda-time:joda-time:2.1")
                .withTransitivity()
                .asSingleFile();
    }
}
