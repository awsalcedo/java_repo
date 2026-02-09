package ec.gob.sri.movil.core.util;

import javax.inject.Inject;

import com.google.common.base.Optional;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.core.cache.ParametrosCacheManager;
import ec.gob.sri.movil.persistencia.entidad.AgenciaPortal;
import ec.gob.sri.movil.persistencia.entidad.AgenciaTurnosBase;
import ec.gob.sri.movil.persistencia.entidad.CantonPortal;
import ec.gob.sri.movil.persistencia.entidad.ProvinciaPortal;
import ec.gov.sri.parametroambiente.model.ParametroAmbiente;

public class AgenciaPortalMapper {

	@Inject
	private ParametrosCacheManager parametrosCacheManager;
	
    public Agencia mapear(final AgenciaPortal agenciaPortal) {
        final Agencia agencia = new Agencia();
        mapearPropiedades(agenciaPortal, agencia);
        return agencia;
    }

    private void mapearPropiedades(final AgenciaPortal agenciaPortal, final Agencia agencia) {
        agencia.setIdentificador(String.valueOf(agenciaPortal.getIdentificador()));
        agencia.setNombre(agenciaPortal.getNombre());
        agencia.setDireccion(agenciaPortal.getDireccion());
        agencia.setTelefonos(agenciaPortal.getTelefono());
        agencia.setLatitudMapa(agenciaPortal.getLatitud());
        agencia.setLongitudMapa(agenciaPortal.getLongitud());
        mapearCantonProvincia(agencia, Optional.fromNullable(agenciaPortal.getCantonPortal()));
        mapearValoresTurnos(agencia, Optional.fromNullable(agenciaPortal.getAgenciaTurnosBase()));
        agencia.setCodigoPostal(agenciaPortal.getCodigoPostal());
        mapearHorarioAtencion(agencia,agenciaPortal);
        agencia.setIslaWeb(agenciaPortal.getIslaWeb());
        mapearHoraInicioFin(agencia, agenciaPortal);
    }
    
	private void mapearCantonProvincia(final Agencia agencia, final Optional<CantonPortal> cantonPortalOpcional) {
        if (cantonPortalOpcional.isPresent()) {
            final CantonPortal cantonPortal = cantonPortalOpcional.get();
            agencia.setCanton(cantonPortal.getNombre());
            mapearProvincia(agencia, Optional.fromNullable(cantonPortal.getProvinciaPortal()));
        }
    }

    private void mapearProvincia(final Agencia agencia, final Optional<ProvinciaPortal> provinciaPortalOptional) {
        if (provinciaPortalOptional.isPresent()) {
            final ProvinciaPortal provinciaPortal = provinciaPortalOptional.get();
            agencia.setProvincia(provinciaPortal.getNombre());
            agencia.setProvinciaMapa(provinciaPortal.getProvinciaMapa());
        }
    }

    private void mapearValoresTurnos(final Agencia agencia, final Optional<AgenciaTurnosBase> agenciaTurnosBaseOptional) {
        if (agenciaTurnosBaseOptional.isPresent()) {
            final AgenciaTurnosBase agenciaTurnosBase = agenciaTurnosBaseOptional.get();
            if(Estado.ACT.equals(agenciaTurnosBase.getEstado())) {
                agencia.setCodigoAgenciaTurnos(agenciaTurnosBase.getCodigoAgenciaTurnos());
                agencia.setCuotaDiaria(agenciaTurnosBase.getCoutaDiaria());
            }
        }
    }
    
    private void mapearHorarioAtencion(final Agencia agencia, final AgenciaPortal agenciaPortal) {   	
		if(agenciaPortal.getHoraInicio() == null || agenciaPortal.getHoraFin() == null){
			agencia.setHorarioAtencion(Constantes.NO_MOSTRAR);
		}else if(Constantes.NO_MOSTRAR.equals(agenciaPortal.getHoraInicio()) || Constantes.NO_MOSTRAR.equals(agenciaPortal.getHoraFin())){
			agencia.setHorarioAtencion(Constantes.NO_MOSTRAR);
		}else if(Constantes.HORARIO_DEFECTO.equals(agenciaPortal.getHoraInicio()) || Constantes.HORARIO_DEFECTO.equals(agenciaPortal.getHoraFin())){
			ParametroAmbiente objHorarioInicio = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_INICIO);
			ParametroAmbiente objHorarioFin = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_FIN);
    		agencia.setHorarioAtencion(Constantes.TEXTO_HORARIO_ATENCION + " " + objHorarioInicio.getValor() + " A " + objHorarioFin.getValor());
		}else{
			agencia.setHorarioAtencion(Constantes.TEXTO_HORARIO_ATENCION + " " + agenciaPortal.getHoraInicio() + " A " + agenciaPortal.getHoraFin());
		} 
    }

//	private void mapearHorarioAtencionNulo(final Agencia agencia,
//			final AgenciaPortal agenciaPortal, Boolean horarioAtencionNulo) {
//		if(horarioAtencionNulo){
//    		ParametroMovil objHorarioDefecto = parametrosCacheManager.obtenerParametroMovil(Constantes.HORARIO);
//    		agencia.setHorarioAtencion(objHorarioDefecto.getValorParametro());
//    	}else{
//    		agencia.setHorarioAtencion(agenciaPortal.getHorarioAtencion());
//    	}
//	}
	
	private void mapearHoraInicioFin(final Agencia agencia, final AgenciaPortal agenciaPortal) {
		if(agenciaPortal.getHoraInicio() == null || agenciaPortal.getHoraFin() == null){
			ParametroAmbiente objHorarioInicio = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_INICIO);
			ParametroAmbiente objHorarioFin = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_FIN);
			agencia.setHoraInicio(objHorarioInicio.getValor());
			agencia.setHoraFin(objHorarioFin.getValor());
		}else if(Constantes.NO_MOSTRAR.equals(agenciaPortal.getHoraInicio()) || Constantes.NO_MOSTRAR.equals(agenciaPortal.getHoraFin())){
			ParametroAmbiente objHorarioInicio = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_INICIO);
			ParametroAmbiente objHorarioFin = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_FIN);
			agencia.setHoraInicio(objHorarioInicio.getValor());
			agencia.setHoraFin(objHorarioFin.getValor());
		}else if(Constantes.HORARIO_DEFECTO.equals(agenciaPortal.getHoraInicio()) || Constantes.HORARIO_DEFECTO.equals(agenciaPortal.getHoraFin())){
			ParametroAmbiente objHorarioInicio = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_INICIO);
			ParametroAmbiente objHorarioFin = parametrosCacheManager.obtenerParametroAmbienteAdm(Constantes.AGENCIA_HORARIO_FIN);
			agencia.setHoraInicio(objHorarioInicio.getValor());
			agencia.setHoraFin(objHorarioFin.getValor());
		}else{
			agencia.setHoraInicio(agenciaPortal.getHoraInicio());
			agencia.setHoraFin(agenciaPortal.getHoraFin());
		}
	}
}