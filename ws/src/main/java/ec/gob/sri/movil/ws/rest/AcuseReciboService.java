package ec.gob.sri.movil.ws.rest;


import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.OPTIONS;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.wordnik.swagger.annotations.Api;

import ec.gob.sri.movil.core.service.EnvioCorreoBean;
import ec.gob.sri.movil.core.service.RegistroCivilBean;
import ec.gob.sri.movil.core.service.RucBean;
import ec.gob.sri.movil.persistencia.AcuseReciboMovil;
import ec.gob.sri.movil.persistencia.AcuseReciboTributariaMovil;
import ec.gob.sri.movil.persistencia.Plantilla;
import ec.gob.sri.movil.persistencia.PlantillaTributaria;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import ec.gov.sri.registro.civil.info.ejb.entity.interfaces.DatosRegistroCivilValue;
import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;

@Path("v1.0/acuseRecibo")
@Api(value = "/v1.0/acuseRecibo", description = "Envia correo electronico a contribuyente")
public class AcuseReciboService {

	private static final String CODIGO_CONTRIBUYENTE_NO_ENCONTRADO = "DF002";
	
	private static final String CEDULA = "CED";
	private static final String RUC = "RUC";
	private static final String PASAPORTE = "PAS";
	private static final String DENUNCIA_TRIBUTARIA = "DT";
	private static final String DENUNCIA_ADMINSITRATIVA = "DA";
	
	@Inject
	private RegistroCivilBean registroCivilBean;
	
	@Inject
	private RucBean rucBean;
	
	@Inject
	private EnvioCorreoBean correoBean;
	
	@Inject
    private RespuestaErrorFactory respuestaErrorFactory;
	
	
	@GET
	@PermitAll
	@Path("envioCorreo/{correo}")
	public Response enviarCorreo(@PathParam("correo") String correo, 
			@QueryParam("informacionAcuseRecibo") String informacionAcuseRecibo,
			@QueryParam("plantilla") String plantilla){
		
		Boolean generacionContacto = false;
		Boolean generacionCorreoZonal = false;
		Boolean generacionCorreoContribuyente = false;
		String adjuntos = null;
		
		String[] datosAcuse = informacionAcuseRecibo.split(";");
		
		String tipoDocumento = datosAcuse[0];
		String nombres = datosAcuse[1];
		
		generacionCorreoZonal = correoBean.enviarCorreoZonalQSF(plantilla, adjuntos, tipoDocumento);
		
		if(generacionCorreoZonal){
			generacionCorreoContribuyente = correoBean.enviarCorreoContribuyenteQSF(nombres, correo, tipoDocumento);
			if(generacionCorreoContribuyente){
				generacionContacto = true;
			}
		}
		
        return Response.ok().entity(generacionContacto).build();
	}
	
	@GET
	@PermitAll
	@Path("envioCorreoAnonimo/{informacionAcuseRecibo}")
	public Response enviarCorreoAnonimo(@PathParam("informacionAcuseRecibo") String informacionAcuseRecibo, 
			@QueryParam("plantilla") String plantilla){
		
		Boolean generacionCorreoZonal = false;
		
		String adjuntos = null;
		
		generacionCorreoZonal = correoBean.enviarCorreoZonalQSF(plantilla, adjuntos, informacionAcuseRecibo);
		
		
        return Response.ok().entity(generacionCorreoZonal).build();
	}
	
	
	@POST
	@OPTIONS
	@PermitAll
	@Path("denunciaTributaria")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response generarAcuseReciboTributaria(AcuseReciboTributariaMovil objJson) {
		
		Boolean generacionDenuncia = false;
		String adjunto = null;
	
		String[] datosAcuse = objJson.getInformacionAcuseRecibo().split(";");
		
		if(objJson.getImagen() != null){
			adjunto = objJson.getImagen();
		}
		
		String tipoDocumento = datosAcuse[0]; 
		String correo = datosAcuse[1];
		String nombresPasaporte = datosAcuse[2];
		
		switch (tipoDocumento) {
		case CEDULA:
			final DatosRegistroCivilValue existeRegistroCivil= registroCivilBean.existeRegistroCivil(objJson.getIdentificacion());
			if (existeRegistroCivil == null){
				return respuestaErrorFactory.noEncontradoConCodigo(CODIGO_CONTRIBUYENTE_NO_ENCONTRADO, objJson.getIdentificacion());
			}else {
				objJson.getPlantillaTributaria().getTributariaDenunciante().setNombre(existeRegistroCivil.getNombreCompleto());
				generacionDenuncia = procesarAcuseReciboDenunciasTributarias(objJson.getPlantillaTributaria(), adjunto,
						correo, DENUNCIA_TRIBUTARIA, existeRegistroCivil.getNombreCompleto());
			}
			break;
		case RUC:
			final RucContribuyenteValue existeRuc= rucBean.existeRuc(objJson.getIdentificacion());
			if (existeRuc == null){
				return respuestaErrorFactory.noEncontradoConCodigo(CODIGO_CONTRIBUYENTE_NO_ENCONTRADO, objJson.getIdentificacion());
			}else {
				objJson.getPlantillaTributaria().getTributariaDenunciante().setNombre(existeRuc.getRazonSocial());
				generacionDenuncia = procesarAcuseReciboDenunciasTributarias(objJson.getPlantillaTributaria(), adjunto,
						correo, DENUNCIA_TRIBUTARIA, existeRuc.getRazonSocial());
			}
			break;
		case PASAPORTE:
			generacionDenuncia = procesarAcuseReciboDenunciasTributarias(objJson.getPlantillaTributaria(), adjunto,
					correo, DENUNCIA_TRIBUTARIA, nombresPasaporte);			
			break;
		default:
			break;
		}
		
        return Response.ok().entity(generacionDenuncia).build();
	}
	
	@POST
	@OPTIONS
	@PermitAll
	@Path("denunciaAdministrativa")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response generarAcuseReciboAdministrativa(AcuseReciboMovil json) {
		
		Boolean generacionDenuncia = false;
		String adjunto = null;
	
		String[] datosAcuse = json.getInformacionAcuseRecibo().split(";");
		
		if(json.getImagen() != null){
			adjunto = json.getImagen();
		}
		
		String tipoDocumento = datosAcuse[0]; 
		String correo = datosAcuse[1];
		String nombresPasaporte = datosAcuse[2];
		
		
		switch (tipoDocumento) {
		case CEDULA:
			final DatosRegistroCivilValue existeRegistroCivil= registroCivilBean.existeRegistroCivil(json.getIdentificacion());
			if (existeRegistroCivil == null){
				return respuestaErrorFactory.noEncontradoConCodigo(CODIGO_CONTRIBUYENTE_NO_ENCONTRADO, json.getIdentificacion());
			}else {
				json.getPlantilla().setNombre(existeRegistroCivil.getNombreCompleto());
				generacionDenuncia = procesarAcuseReciboDenuncias(json.getPlantilla(), adjunto, 
						correo, DENUNCIA_ADMINSITRATIVA, existeRegistroCivil.getNombreCompleto());
			}
			break;
		case RUC:
			final RucContribuyenteValue existeRuc= rucBean.existeRuc(json.getIdentificacion());
			if (existeRuc == null){
				return respuestaErrorFactory.noEncontradoConCodigo(CODIGO_CONTRIBUYENTE_NO_ENCONTRADO, json.getIdentificacion());
			}else {
				json.getPlantilla().setNombre(existeRuc.getRazonSocial());
				generacionDenuncia = procesarAcuseReciboDenuncias(json.getPlantilla(), adjunto,
						correo, DENUNCIA_ADMINSITRATIVA, existeRuc.getRazonSocial());
			}
			break;
		case PASAPORTE:
			generacionDenuncia = procesarAcuseReciboDenuncias(json.getPlantilla(), adjunto,
					correo, DENUNCIA_ADMINSITRATIVA, nombresPasaporte);
			
			break;
		default:
			break;
		}
		
        return Response.ok().entity(generacionDenuncia).build();
	}
	
	private Boolean procesarAcuseReciboDenuncias(Plantilla plantilla, String adjunto,
												 String correo,
												 String codigoDenunciaTributaria,
												 final String nombres) {
		Boolean generacionCorreoZonal = false;
		Boolean generacionCorreoContribuyente = false;
		Boolean generacionDenuncia = false;
		generacionCorreoZonal = correoBean.enviarCorreoZonalDenuncias(plantilla, adjunto, codigoDenunciaTributaria);
		if(generacionCorreoZonal){
			generacionCorreoContribuyente = correoBean.enviarCorreoContribuyente(nombres, correo, codigoDenunciaTributaria);
			if(generacionCorreoContribuyente){
				generacionDenuncia = true;
			}
		}
		return generacionDenuncia;
	}

	private Boolean procesarAcuseReciboDenunciasTributarias(PlantillaTributaria plantilla, String adjunto,
															String correo,
															String codigoDenunciaTributaria,
															final String nombres) {
		Boolean generacionCorreoZonal = false;
		Boolean generacionCorreoContribuyente = false;
		Boolean generacionDenuncia = false;
		generacionCorreoZonal = correoBean.enviarCorreoZonalDenunciasTributarias(plantilla, adjunto, codigoDenunciaTributaria);
		if(generacionCorreoZonal){
			generacionCorreoContribuyente = correoBean.enviarCorreoContribuyente(nombres, correo, codigoDenunciaTributaria);
			if(generacionCorreoContribuyente){
				generacionDenuncia = true;
			}
		}
		return generacionDenuncia;
	}
}
