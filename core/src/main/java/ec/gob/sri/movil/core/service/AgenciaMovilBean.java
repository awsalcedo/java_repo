package ec.gob.sri.movil.core.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.turnos.CoutaCacheAgencia;
import ec.gob.sri.movil.core.util.AgenciaPortalMapper;
import ec.gob.sri.movil.core.util.CoutaTurnosUtil;
import ec.gob.sri.movil.persistencia.dao.AgenciaPortalStore;
import ec.gob.sri.movil.persistencia.dao.ParametroMovilStore;
import ec.gob.sri.movil.persistencia.entidad.AgenciaPortal;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class AgenciaMovilBean {

    @Inject
    private AgenciaPortalStore agenciaPortalStore;
    @Inject
    private AgenciaPortalMapper agenciaPortalMapper;
    @Inject
    private ParametroMovilStore parametroMovilStore;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public List<Agencia> obtenerAgencias(final String nombreProvincia) {
        final List<AgenciaPortal> agenciasPortal = agenciaPortalStore.obtenerAgenciasProvincia(nombreProvincia);
        return obtenerAgencias(agenciasPortal);
    }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public List<Agencia> obtenerTodasAgencias() {
        final List<AgenciaPortal> agenciasPortal = agenciaPortalStore.todos();
        return obtenerAgencias(agenciasPortal);
    }

    private List<Agencia> obtenerAgencias(List<AgenciaPortal> agenciasPortal) {
        final List<Agencia> agencias = new ArrayList<>();
        for (final AgenciaPortal agenciaPortal : agenciasPortal) {
            agencias.add(agenciaPortalMapper.mapear(agenciaPortal));
        }
        return agencias;
    }

    @TransactionAttribute(TransactionAttributeType.SUPPORTS)
    public Map<String,CoutaCacheAgencia> obtenerCoutaPorHoraAgencias(List<Agencia> listaAgencias) {
        final String horasResiduoStr = parametroMovilStore.obtenerPorNombre("horasResiduo").getValorParametro();
        final Integer[] horasResiduo = CoutaTurnosUtil.convertirTextoEnArrayEntera(horasResiduoStr,",");
        ConcurrentHashMap<String, CoutaCacheAgencia> resultado = new ConcurrentHashMap<String, CoutaCacheAgencia>();
        for (final Agencia agenciaMovil : listaAgencias) {
            if(agenciaMovil.getCuotaDiaria()!=null) {
                resultado.putAll(obtenerCoutaPorHoraAgencia(horasResiduo,agenciaMovil));
            }
        }
        return resultado;
    }

    public Map<String,CoutaCacheAgencia> obtenerCoutaPorHoraAgencia(Integer[] horasResiduo ,Agencia agencia) {
    	ConcurrentHashMap<String,CoutaCacheAgencia> resultado = new ConcurrentHashMap<String, CoutaCacheAgencia>();
        int coutaHora = agencia.getCuotaDiaria()/8;
        int residuo =  agencia.getCuotaDiaria() % 8;

        for(int i=8; i<17;i++) {
            CoutaCacheAgencia objetoCouta = crearCuotaCacheAgencia(agencia, i);
            objetoCouta.setCouta(coutaHora);
            resultado.put(objetoCouta.toString(),objetoCouta);
        }

        while(residuo>0) {
            for (int horaResiduo : horasResiduo) {
                CoutaCacheAgencia objetoCoutaResiduo = resultado.get(agencia.getCodigoAgenciaTurnos() + " - " + horaResiduo);
                if(residuo>0) {
                    objetoCoutaResiduo.setCouta(objetoCoutaResiduo.getCouta() + 1);
                    residuo--;
                }else{
                    break;
                }
            }
        }

        return resultado;
    }

	private CoutaCacheAgencia crearCuotaCacheAgencia(Agencia agencia, int i) {
		return new CoutaCacheAgencia(agencia.getCodigoAgenciaTurnos(),i);
	}
}
