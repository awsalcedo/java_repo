package ec.gob.sri.movil.persistencia;

import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

public class BaseDatosProducer {

    @Produces
    @PersistenceContext(unitName = "PitPU")
    @BasePit
    protected EntityManager gestorEntidadesPit;
}
