package ec.gob.sri.movil.core.util;

import ec.gob.sri.movil.api.tramites.TramitePublico;
import ec.gob.sri.movil.core.EjbRemoto;
import ec.gob.sri.movil.core.common.*;
import ec.gob.sri.movil.core.service.TramitePublicoBean;
import ec.gob.sri.movil.core.remote.tramites.TramitePublicoRemotoProducer;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.spec.JavaArchive;

public final class MovilServicosCoreDeployer {

    private static final String MOVIL_SERVICIOS_CORE_JAR = "movil-servicios-core.jar";

    private MovilServicosCoreDeployer() {
    }

    public static JavaArchive balanceo() {
        return ShrinkWrap.create(JavaArchive.class, MOVIL_SERVICIOS_CORE_JAR)
                .addClass(IteradorNodoBean.class)
                .addClass(NodoIterable.class)
                .addClass(Nodo.class)
                .addClass(NodoDisponibilidad.class)
                .addClass(IteradorNodoDisponibilidadDecorador.class)
                .addClass(Sistema.class)
                .addClass(ConcurrenceAssertion.class);
    }

    public static JavaArchive tramitePublico() {
        return ShrinkWrap.create(JavaArchive.class, MOVIL_SERVICIOS_CORE_JAR)
                .addClass(TramitePublicoBean.class)
                .addClass(TramitePublicoRemotoProducer.class)
                .addClass(EjbRemoto.class)
                .addClass(FechaUtil.class)
                .addClass(TramitePublico.class);
    }
}
