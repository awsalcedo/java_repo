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
import ec.gob.sri.movil.persistencia.PlantillaTributaria;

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
	private static final String DOCUMENTO_ADICIONAL = "documentacionAdicional";

	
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
			PlantillaTributaria infoDenunciaTributaria) {
		ConcurrentHashMap<String, Object> mapaContenidoCorreoTri;
		mapaContenidoCorreoTri = new ConcurrentHashMap<String, Object>();

		mapaContenidoCorreoTri.put(FECHA, infoDenunciaTributaria.getFecha());
		mapaContenidoCorreoTri.put("tipoDenuncia", infoDenunciaTributaria.getTributariaDenuncia().getTipoDenuncia());
		mapaContenidoCorreoTri.put("descripcionTipoDenuncia", infoDenunciaTributaria.getTributariaDenuncia().getDescripcionTipoDenuncia());
		mapaContenidoCorreoTri.put("bien", infoDenunciaTributaria.getTributariaDenuncia().getBien());
		mapaContenidoCorreoTri.put("precio", infoDenunciaTributaria.getTributariaDenuncia().getPrecio());
		mapaContenidoCorreoTri.put("fechaAdquisicion", infoDenunciaTributaria.getTributariaDenuncia().getFechaAdquisicion());
		mapaContenidoCorreoTri.put("formaPago", infoDenunciaTributaria.getTributariaDenuncia().getFormaPago());
		mapaContenidoCorreoTri.put("descripcion", infoDenunciaTributaria.getTributariaDenuncia().getDescripcion());
		mapaContenidoCorreoTri.put("adjuntos", infoDenunciaTributaria.getTributariaDenuncia().getAdjuntos());
		mapaContenidoCorreoTri.put("documentacionAdicional", infoDenunciaTributaria.getTributariaDenuncia().getDocumentacionAdicional());

		mapaContenidoCorreoTri.put("identificacionDenunciado", infoDenunciaTributaria.getTributariaDenunciado().getIdentificacionDenunciado());
		mapaContenidoCorreoTri.put("nombreRazonSocial", infoDenunciaTributaria.getTributariaDenunciado().getNombreRazonSocial());
		mapaContenidoCorreoTri.put("establecimiento", infoDenunciaTributaria.getTributariaDenunciado().getComercial()); //establecimiento
		mapaContenidoCorreoTri.put("actividadDenunciada", infoDenunciaTributaria.getTributariaDenunciado().getActividadDenunciada());
		mapaContenidoCorreoTri.put(PROVINCIA, infoDenunciaTributaria.getTributariaDenunciado().getProvincia());
		mapaContenidoCorreoTri.put(CANTON, infoDenunciaTributaria.getTributariaDenunciado().getCanton());
		mapaContenidoCorreoTri.put("direccion", infoDenunciaTributaria.getTributariaDenunciado().getDireccion());
		mapaContenidoCorreoTri.put("referencia", infoDenunciaTributaria.getTributariaDenunciado().getReferencia());
		mapaContenidoCorreoTri.put("mediosDigitales", infoDenunciaTributaria.getTributariaDenunciado().getMediosDigitales());
		mapaContenidoCorreoTri.put("paginaUrl", infoDenunciaTributaria.getTributariaDenunciado().getPaginaUrl());
		mapaContenidoCorreoTri.put("entregaRecepcion", infoDenunciaTributaria.getTributariaDenunciado().getEntregaRecepcion());
		mapaContenidoCorreoTri.put("mecanismo", infoDenunciaTributaria.getTributariaDenunciado().getMecanismo());

		mapaContenidoCorreoTri.put("tipoIdentificacion", infoDenunciaTributaria.getTributariaDenunciante().getTipoIdentificacion());
		mapaContenidoCorreoTri.put(IDENTIFICACION, infoDenunciaTributaria.getTributariaDenunciante().getIdentificacion());
		mapaContenidoCorreoTri.put("razonRegistrada", infoDenunciaTributaria.getTributariaDenunciante().getRazonRegistrada());
		mapaContenidoCorreoTri.put(NOMBRE, infoDenunciaTributaria.getTributariaDenunciante().getNombre());
		mapaContenidoCorreoTri.put(CORREO, infoDenunciaTributaria.getTributariaDenunciante().getCorreo());
		mapaContenidoCorreoTri.put(TELEFONO, infoDenunciaTributaria.getTributariaDenunciante().getTelefono());
		mapaContenidoCorreoTri.put(AUTORIZO, infoDenunciaTributaria.getTributariaDenunciante().getRevelarDatosPersonales());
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

		mapaContenidoCorreoAdmin.put(DOCUMENTO_ADICIONAL, infoDenunciaAdminsitrativa.getDocumentacionAdicional());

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
	 * @param adjunto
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
	 * enviar correo electrónico a la zonal cuando son denuncias Administrativas
	 * @param plantilla
	 * @param adjunto
	 * @param tipoAcuseRecibo 
	 */
	public Boolean enviarCorreoZonalDenuncias(final Plantilla plantilla, final String adjunto, final String tipoAcuseRecibo) {
		Boolean envioExitoso = false;
		ConcurrentHashMap<String, Object> mapaContenidoCorreoAdmin;

		try {
		    LOGGER.log(FINE,"Objeto json plantilla contacto: " + plantilla);
		    LOGGER.log(FINE,"Datos adjunto: " + adjunto);

			mapaContenidoCorreoAdmin = contenidoCorreoAdm(plantilla);
			correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoCorreoAdmin, tipoAcuseRecibo, adjunto);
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
	 * enviar correo electrónico a la zonal cuando son denuncias Tributarias
	 * @param plantilla
	 * @param adjunto
	 * @param tipoAcuseRecibo
	 */
	public Boolean enviarCorreoZonalDenunciasTributarias(final PlantillaTributaria plantilla, final String adjunto, final String tipoAcuseRecibo) {
		Boolean envioExitoso = false;
		ConcurrentHashMap<String, Object> mapaContenidoCorreoTri;

		try {
			LOGGER.log(FINE,"Objeto json plantilla contacto: " + plantilla);
			LOGGER.log(FINE,"Datos adjunto: " + adjunto);

			mapaContenidoCorreoTri = contenidoCorreoTri(plantilla);
			correoElectronicoBean.enviarCorreoElectronicoZonal(mapaContenidoCorreoTri, tipoAcuseRecibo, adjunto);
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
	
}
