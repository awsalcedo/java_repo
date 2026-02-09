package ec.gob.sri.movil.core.service;

import static java.util.logging.Level.FINE;
import static java.util.logging.Level.SEVERE;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;

import ec.gob.sri.movil.api.turnos.InfoContacto;
import ec.gob.sri.movil.core.exception.ControladaException;
import ec.gob.sri.movil.core.exception.CorreoNoEnviadoException;
import ec.gob.sri.movil.core.mapper.InfoContactoDeserializer;
import ec.gob.sri.movil.core.mapper.ObjetosMapper;
import ec.gob.sri.movil.persistencia.Plantilla;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class EnvioCorreoBean {
	
	private static final Logger LOGGER = Logger.getLogger(EnvioCorreoBean.class.getName());
	private static final String EMAIL = "email";
	private static final String FECHA = "fecha";
	private static final String PROVINCIA = "provincia";
	private static final String AGENCIA = "agencia";
	private static final String NOMBRE = "nombre";
	private static final String TITULO = "titulo";
	private static final String IDENTIFICACION = "identificacion";
	private static final String CORREO = "correo";
	private static final String TELEFONO = "telefono";
	private static final String CANTON = "canton";
	private static final String HORA = "hora";
	private static final String DETALLE = "detalle";
	private static final String AUTORIZO = "autorizo";
	private static final String QUEJA = "queja";
	private static final String SUGERENCIA = "sugerencia";
	private static final String FELICITACION = "felicitación";

	
	@Inject
	private CorreoElectronicoBean correoElectronicoBean;
	
	/**
	 * enviar correo electrónico
	 * @param nombre
	 * @param correo 
	 * @param tipoAcuseRecibo 
	 */
	public Boolean enviarCorreoContribuyente(final String nombre, String correo, final String tipoAcuseRecibo) {
		Boolean envioExitoso = false;
		try {
			//Datos para la plantilla
			ConcurrentHashMap<String, Object> mapaContenidoCorreo = new ConcurrentHashMap<String, Object>();
			mapaContenidoCorreo.put("nombres", nombre);
			mapaContenidoCorreo.put(EMAIL, correo);
			
			correoElectronicoBean.enviarCorreoElectronicoContribuyente(mapaContenidoCorreo, tipoAcuseRecibo);
			
			envioExitoso = true;
			
		} catch ( CorreoNoEnviadoException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		} catch (  ControladaException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		}
		
		return envioExitoso;
	}
	
	
	/**
	 * enviar correo electrónico QSF
	 * @param nombre
	 * @param correo 
	 * @param tipoAcuseRecibo 
	 */
	public Boolean enviarCorreoContribuyenteQSF(final String nombre, String correo, final String tipoAcuseRecibo) {
		Boolean envioExitoso = false;
		try {
			String titulo = null;
			switch (tipoAcuseRecibo) {
			case "QJ":
				titulo = QUEJA;
				break;
			case "SG":
				titulo = SUGERENCIA;
				break;
			case "FL":
				titulo = FELICITACION;
				break;
			default:
				titulo = FELICITACION;
				break;
			}
			
			//Datos para la plantilla
			ConcurrentHashMap<String, Object> mapaContenidoCorreo = new ConcurrentHashMap<String, Object>();
			mapaContenidoCorreo.put("nombres", nombre);
			mapaContenidoCorreo.put(EMAIL, correo);
			mapaContenidoCorreo.put(TITULO, titulo);
			
			correoElectronicoBean.enviarCorreoElectronicoContribuyente(mapaContenidoCorreo, tipoAcuseRecibo);
			
			envioExitoso = true;
			
		} catch ( CorreoNoEnviadoException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		} catch (  ControladaException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		}
		
		return envioExitoso;
	}
	
	

	private ConcurrentHashMap<String, Object> contenidoCorreoTri(
			Plantilla infoDenunciaTributaria) {
		ConcurrentHashMap<String, Object> mapaContenidoCorreoTri;
		mapaContenidoCorreoTri = new ConcurrentHashMap<String, Object>();
		mapaContenidoCorreoTri.put(FECHA, infoDenunciaTributaria.getFecha());
		mapaContenidoCorreoTri.put("bien", infoDenunciaTributaria.getBien());
		mapaContenidoCorreoTri.put("fechaAdquisicion", infoDenunciaTributaria.getFechaAdquisicion());
		mapaContenidoCorreoTri.put("adjuntos", infoDenunciaTributaria.getAdjuntos());
		mapaContenidoCorreoTri.put("descripcion", infoDenunciaTributaria.getDescripcion());
		mapaContenidoCorreoTri.put("establecimiento", infoDenunciaTributaria.getEstablecimiento());
		mapaContenidoCorreoTri.put(PROVINCIA, infoDenunciaTributaria.getProvincia());
		mapaContenidoCorreoTri.put(CANTON, infoDenunciaTributaria.getCanton());
		mapaContenidoCorreoTri.put("direccion", infoDenunciaTributaria.getDireccion());
		mapaContenidoCorreoTri.put("referencia", infoDenunciaTributaria.getReferencia());
		mapaContenidoCorreoTri.put(NOMBRE, infoDenunciaTributaria.getNombre());
		mapaContenidoCorreoTri.put("tipoIdentificacion", infoDenunciaTributaria.getTipoIdentificacion());
		mapaContenidoCorreoTri.put(IDENTIFICACION, infoDenunciaTributaria.getIdentificacion());
		mapaContenidoCorreoTri.put(CORREO, infoDenunciaTributaria.getCorreo());
		mapaContenidoCorreoTri.put(TELEFONO, infoDenunciaTributaria.getTelefono());
		mapaContenidoCorreoTri.put(AUTORIZO, infoDenunciaTributaria.getAutorizo());
		mapaContenidoCorreoTri.put(EMAIL, infoDenunciaTributaria.getObtenerCorreoZonal());
		return mapaContenidoCorreoTri;
	}

	private ConcurrentHashMap<String, Object> contenidoCorreoAdm(
			Plantilla infoDenunciaAdminsitrativa) {
		ConcurrentHashMap<String, Object> mapaContenidoCorreoAdmin;
		mapaContenidoCorreoAdmin = new ConcurrentHashMap<String, Object>();
		mapaContenidoCorreoAdmin.put(FECHA, infoDenunciaAdminsitrativa.getFecha());
		mapaContenidoCorreoAdmin.put("nombreFuncionario", infoDenunciaAdminsitrativa.getNombreFuncionario());
		mapaContenidoCorreoAdmin.put("fechaHecho", infoDenunciaAdminsitrativa.getFechaHecho());
		mapaContenidoCorreoAdmin.put(PROVINCIA, infoDenunciaAdminsitrativa.getProvincia());
		mapaContenidoCorreoAdmin.put(AGENCIA, infoDenunciaAdminsitrativa.getAgencia());
		mapaContenidoCorreoAdmin.put("adjuntos", infoDenunciaAdminsitrativa.getAdjuntos());
		mapaContenidoCorreoAdmin.put("descripcion", infoDenunciaAdminsitrativa.getDescripcion());
		mapaContenidoCorreoAdmin.put(NOMBRE, infoDenunciaAdminsitrativa.getNombre());
		mapaContenidoCorreoAdmin.put("tipoIdentificacion", infoDenunciaAdminsitrativa.getTipoIdentificacion());
		mapaContenidoCorreoAdmin.put(IDENTIFICACION, infoDenunciaAdminsitrativa.getIdentificacion());
		mapaContenidoCorreoAdmin.put(CORREO, infoDenunciaAdminsitrativa.getCorreo());
		mapaContenidoCorreoAdmin.put(TELEFONO, infoDenunciaAdminsitrativa.getTelefono());
		mapaContenidoCorreoAdmin.put(AUTORIZO, infoDenunciaAdminsitrativa.getAutorizo());
		mapaContenidoCorreoAdmin.put(EMAIL, infoDenunciaAdminsitrativa.getObtenerCorreoZonal());
		return mapaContenidoCorreoAdmin;
	}

	private ConcurrentHashMap<String, Object> contenidoCorreo(
			InfoContacto infoContacto) {
		ConcurrentHashMap<String, Object> mapaContenidoContacto;
		mapaContenidoContacto = new ConcurrentHashMap<String, Object>();
		mapaContenidoContacto.put(TITULO, infoContacto.getContenidoC().getTitulo());
		mapaContenidoContacto.put(NOMBRE, infoContacto.getContenidoC().getNombre());
		mapaContenidoContacto.put(IDENTIFICACION, infoContacto.getContenidoC().getIdentificacion());
		mapaContenidoContacto.put(CORREO, infoContacto.getContenidoC().getCorreo());
		mapaContenidoContacto.put(TELEFONO, infoContacto.getContenidoC().getTelefono());
		mapaContenidoContacto.put(FECHA, infoContacto.getContenidoC().getFecha());
		mapaContenidoContacto.put(PROVINCIA, infoContacto.getContactoDetalle().getProvincia());
		mapaContenidoContacto.put(CANTON, infoContacto.getContactoDetalle().getCanton());
		mapaContenidoContacto.put(AGENCIA, infoContacto.getContactoDetalle().getAgencia());
		mapaContenidoContacto.put(HORA, infoContacto.getContactoDetalle().getHora());
		mapaContenidoContacto.put(DETALLE, infoContacto.getContactoDetalle().getDetalle());
		mapaContenidoContacto.put(EMAIL, infoContacto.getContactoDetalle().getObtenerCorreoZonal());
		return mapaContenidoContacto;
	}
	
	/**
	 * enviar correo electrónico a la zonal cuando son quejas, sugerencias y felicitaciones
	 * @param plantilla
	 * @param adjuntos 
	 * @param tipoAcuseRecibo 
	 */
	public Boolean enviarCorreoZonalQSF(final String plantilla, final String adjunto, final String tipoAcuseRecibo) {
		Boolean envioExitoso = false;
		InfoContacto infoContacto = null;
		ConcurrentHashMap<String, Object> mapaContenidoContacto;

		try {
			ObjetosMapper mapper = new ObjetosMapper();
		    LOGGER.log(FINE,"Objeto json plantilla contacto: " + plantilla);
		    LOGGER.log(FINE,"Datos adjunto: " + adjunto);
		    
		    switch (tipoAcuseRecibo) {
			case "QJ":
				infoContacto = mapper.deserializarObjeto(plantilla,InfoContacto.class, new InfoContactoDeserializer());
				mapaContenidoContacto = contenidoCorreo(infoContacto);
				correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoContacto, tipoAcuseRecibo, adjunto);
				envioExitoso = true;
				break;
			case "SG":
				infoContacto = mapper.deserializarObjeto(plantilla,InfoContacto.class, new InfoContactoDeserializer());
				mapaContenidoContacto = contenidoCorreo(infoContacto);
				correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoContacto, tipoAcuseRecibo, adjunto);
				envioExitoso = true;
				break;
			case "FL":
				infoContacto = mapper.deserializarObjeto(plantilla,InfoContacto.class, new InfoContactoDeserializer());
				mapaContenidoContacto = contenidoCorreo(infoContacto);
				correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoContacto, tipoAcuseRecibo, adjunto);
				envioExitoso = true;
				break;
			default:
				infoContacto = mapper.deserializarObjeto(plantilla,InfoContacto.class, new InfoContactoDeserializer());
				mapaContenidoContacto = contenidoCorreo(infoContacto);
				correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoContacto, tipoAcuseRecibo, adjunto);
				envioExitoso = true;
				break;
			}
		    
			
		} catch (IOException ex) {
			envioExitoso = false;
            LOGGER.log(SEVERE, "Se ha producido un error al deserializar la plantilla de QSF para correo: " +
            		ex.getMessage(), ex);
         } catch ( CorreoNoEnviadoException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		} catch (  ControladaException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		} 
		
		return envioExitoso;

	}
	
	/**
	 * enviar correo electrónico a la zonal cuando son denuncias Tributarias y Administrativas
	 * @param plantilla
	 * @param adjuntos 
	 * @param tipoAcuseRecibo 
	 */
	public Boolean enviarCorreoZonalDenuncias(final Plantilla plantilla, final String adjunto, final String tipoAcuseRecibo) {
		Boolean envioExitoso = false;

		ConcurrentHashMap<String, Object> mapaContenidoCorreoAdmin;
		ConcurrentHashMap<String, Object> mapaContenidoCorreoTri;

		try {
		    LOGGER.log(FINE,"Objeto json plantilla contacto: " + plantilla);
		    LOGGER.log(FINE,"Datos adjunto: " + adjunto);
		    
		    switch (tipoAcuseRecibo) {
		    case "DA":
		    	mapaContenidoCorreoAdmin = contenidoCorreoAdm(plantilla);		
				correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoCorreoAdmin, tipoAcuseRecibo, adjunto);
				envioExitoso = true;
				break;
			case "DT":
				mapaContenidoCorreoTri = contenidoCorreoTri(plantilla);		
				correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoCorreoTri, tipoAcuseRecibo, adjunto);
				envioExitoso = true;
				break;
			default:
				envioExitoso = false;
				break;
			}
			
		} catch ( CorreoNoEnviadoException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		} catch (  ControladaException mailException) {
			envioExitoso = false;
			LOGGER.log(SEVERE, mailException.getMessage(), mailException);
		
		} 
		
		return envioExitoso;
	}
	
}
