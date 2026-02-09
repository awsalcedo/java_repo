package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.persistencia.entidad.MotivoError;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.InjectMocks;

public class MotivoErrorStoreTest extends AbstractCrudStore<MotivoError> {

    @InjectMocks
    protected MotivoErrorStore motivoErrorStore;

    @Override
    protected void inicializarOtrosMocks() {
        // No necesario implementar
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        Assert.assertEquals(gestorEntidades, motivoErrorStore.getGestorEntidades());
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        Assert.assertEquals(MotivoError.class, motivoErrorStore.getTipoEntidad());
    }
}