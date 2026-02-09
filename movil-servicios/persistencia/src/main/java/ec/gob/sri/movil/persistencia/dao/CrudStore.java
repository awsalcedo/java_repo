package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;

import java.io.Serializable;
import java.util.List;

public interface CrudStore<T, I extends Serializable> {

    void guardar(T entidad) throws EntidadYaExisteException;

    T actualizar(T entidad);

    void eliminar(T entidad);

    T porCodigo(I clavePrimaria) throws NoResultadosException;

    List<T> todos();

}
