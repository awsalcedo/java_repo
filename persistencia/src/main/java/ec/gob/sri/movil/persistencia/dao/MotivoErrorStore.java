package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.MotivoError;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.EntityManager;

@Stateless
// pit_error_movil.xml
public class MotivoErrorStore extends BaseCrudStore<MotivoError, String> {

    @Inject
    @BasePit
    private EntityManager gestorEntidades;

    @Override
    protected EntityManager getGestorEntidades() {
        return gestorEntidades;
    }

    @Override
    protected Class<MotivoError> getTipoEntidad() {
        return MotivoError.class;
    }
}
