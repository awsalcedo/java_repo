package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.entidad.BannerMovil;
import org.junit.Ignore;
import org.junit.Test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class BannerMovilStoreJpaTest {

    @Test
    @Ignore
    public void debeCrearBannerVigente() throws NoResultadosException {
        final EntityManagerFactory emf = Persistence.createEntityManagerFactory("PitPUTest");
        final EntityManager em = emf.createEntityManager();
        final EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(new BannerMovil());
        tx.commit();
    }
}
