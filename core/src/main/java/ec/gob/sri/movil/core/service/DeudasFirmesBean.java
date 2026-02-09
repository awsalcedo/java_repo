package ec.gob.sri.movil.core.service;

import ec.gob.sri.deudafirme.model.*;
import ec.gob.sri.movil.api.comun.*;
import ec.gob.sri.movil.api.renta.*;
import ec.gob.sri.movil.core.EjbRemoto;
import ec.gob.sri.movil.core.util.TributarioUtil;
import ec.gov.sri.renta.servicio.ServicioConsultasRentaRemote;
import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;
import ec.gov.sri.ruc.servicio.ServicioValidacionIdentificacion;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;

import java.math.BigDecimal;
import java.text.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;

import static java.lang.String.format;
import static java.util.logging.Level.SEVERE;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class DeudasFirmesBean {

    private static final Logger LOG = Logger.getLogger(DeudasFirmesBean.class.getName());

    private static final char RUC = 'R';
    private static final String NATURAL = "N";
    private static final String JURIDICA = "J";

    @Inject
    @EjbRemoto
    private ServicioConsultasRentaRemote servicioConsultasRentaRemote;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public InfoDeuda obtenerDeudasFirmesPorIdentificacion(String ruc, String tipo) {

        InfoDeuda infoDeuda = null;
        if (ruc != null) {
            List<RucContribuyenteValue> rucContribuyentes = null;
            if (tipo == null || tipo.isEmpty()) {
                rucContribuyentes = consultaDeudaFirmeSinTipo(ruc);
            } else if (NATURAL.equals(tipo)) {
                rucContribuyentes = consultaNaturalDeudaFirme(ruc);
                //Validar el ruc y que la consulta sea juridica
            } else if (JURIDICA.equals(tipo) && ServicioValidacionIdentificacion.validaIdentificacion(RUC, ruc)) {
                rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorNumeroRucSociedades(ruc);
            }
            try {
                infoDeuda = asignarDatosInfoDeuda(ruc, rucContribuyentes,servicioConsultasRentaRemote);
            } catch (ParseException e) {
                LOG.log(SEVERE, "Error en el formato numerico", e);
            }
        }

        return infoDeuda;
    }

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public List<Tributario> obtenerDeudasFirmesPorDenominacion(String denominacion, String tipo) {

        List<Tributario> contribuyentes = null;
        if (denominacion != null && tipo != null) {
            List<RucContribuyenteValue> rucContribuyentes = null;
            if (NATURAL.equals(tipo)) {
                rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorNombre(denominacion);
            } else if (JURIDICA.equals(tipo)) {
                rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorRazonSocialSociedades(denominacion);
            }
            if (rucContribuyentes != null && !rucContribuyentes.isEmpty()) {
                contribuyentes = TributarioUtil.asignarContribuyentes(rucContribuyentes);
            }
        }

        return contribuyentes;
    }

    public List<RucContribuyenteValue> consultaDeudaFirmeSinTipo(String ruc) {
        List<RucContribuyenteValue> rucContribuyentes;
        rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorNumeroRucSociedades(ruc);
        if (rucContribuyentes == null || rucContribuyentes.isEmpty()) {
            rucContribuyentes = consultaNaturalDeudaFirme(ruc);
        }
        return rucContribuyentes;
    }

    private List<RucContribuyenteValue> consultaNaturalDeudaFirme(String ruc) {
        List<RucContribuyenteValue> rucContribuyentes;
        rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorNumeroRucNaturales(ruc);
        if (rucContribuyentes == null || rucContribuyentes.isEmpty()) {
            rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorIdentificacion(ruc);
        }
        return rucContribuyentes;
    }

    private InfoDeuda asignarDatosInfoDeuda(String ruc, List<RucContribuyenteValue> rucContribuyentes, ServicioConsultasRentaRemote servicioConsultasRentaRemote) throws ParseException {
        List<Tributario> contribuyentes = TributarioUtil.asignarContribuyentes(rucContribuyentes);
        InfoDeuda infoDeuda = null;
        if (contribuyentes != null && !contribuyentes.isEmpty()) {
            infoDeuda = new InfoDeuda();
            infoDeuda.setContribuyente(contribuyentes.get(0));
            Remision remision = obtenerRemision(ruc, servicioConsultasRentaRemote);
            infoDeuda.setRemision(remision);
            Collection<Item> items = servicioConsultasRentaRemote.obtenerDeudaPorRuc(ruc);
            Locale locale = new Locale("es", "ES");
            DateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", locale);
            if (items == null || items.isEmpty()) {
                Collection<Item> itemsFechaCorte = servicioConsultasRentaRemote.obtenerMinimaFechaCorte();
                if (itemsFechaCorte != null && !itemsFechaCorte.isEmpty()) {
                    infoDeuda.getContribuyente().setFechaInformacion(dateFormat.parse(itemsFechaCorte.iterator().next().getFechaCorte()));
                }
            } else {
                asignarRubros(infoDeuda, items, dateFormat, locale);
            }
        }
        return infoDeuda;
    }

    private Remision obtenerRemision(String ruc, ServicioConsultasRentaRemote servicioConsultasRentaRemote) {
        final DeudaRemision deudaRemision = servicioConsultasRentaRemote.calcularDeudaRemision(ruc);
        if (deudaRemision.getFactorRemision() == null) {
            return null;
        }
        final Remision remision = new Remision();
        final Deudas deudas = obtenerDeudas(deudaRemision.getSaldoFirme(), deudaRemision.getMontoPagoFirme(), deudaRemision.getDescuentoFirme());
        final Deudas impugnaciones = obtenerDeudas(deudaRemision.getSaldoImpugnado(), deudaRemision.getMontoPagoImpugnado(), deudaRemision.getDescuentoImpugnado());
        remision.setDeudas(deudas);
        remision.setImpugnaciones(impugnaciones);
        seteaMensajeFechaFactor(deudaRemision, remision);
        return remision;
    }

    private void seteaMensajeFechaFactor(final DeudaRemision deudaRemision,
                                         final Remision remision) {
        remision.setMensajeFechaFactor(format(new Locale("ES"),
                "Del %1$te de %1$tB al %2$te de %2$tB podrán cancelar sus obligaciones ahorrando el %3$d%% de intereses, multas y recargos.",
                deudaRemision.getFactorRemision().getFechaInicio(),
                deudaRemision.getFactorRemision().getFechaFin(),
                (int) (deudaRemision.getFactorRemision().getFactorRemision() * 100)));
    }

    private Deudas obtenerDeudas(SaldoDeuda saldoDeudaSinRemision, SaldoDeuda saldoDeudaConRemision, SaldoDeudaRemision beneficioDeuda) {
        if (BigDecimal.ZERO.compareTo(saldoDeudaSinRemision.getSaldoTotal()) == 0
                && BigDecimal.ZERO.compareTo(saldoDeudaConRemision.getSaldoTotal()) == 0) {
            return null;
        }
        final Deudas deudas = new Deudas();
        final RemisionDeuda deudaSinRemision = obtenerRemisionDeuda(saldoDeudaSinRemision, "Sin Ley Orgánica de Remisión");
        deudas.setSinRemision(deudaSinRemision);
        final RemisionDeuda deudaConRemision = obtenerRemisionDeuda(saldoDeudaConRemision, "Con Ley Orgánica de Remisión");
        final List<Detalle> beneficiosDeudaConRemision = new ArrayList<>();
        beneficiosDeudaConRemision.add(new Detalle("Interés", beneficioDeuda.getSaldoInteres().negate()));
        beneficiosDeudaConRemision.add(new Detalle("Multa", beneficioDeuda.getSaldoMulta().negate()));
        beneficiosDeudaConRemision.add(new Detalle("Recargo", beneficioDeuda.getSaldoRecargo().negate()));
        deudaConRemision.setBeneficios(beneficiosDeudaConRemision);
        deudas.setConRemision(deudaConRemision);
        return deudas;
    }

    private RemisionDeuda obtenerRemisionDeuda(SaldoDeuda saldoDeudaRemision, String mensaje) {
        final RemisionDeuda deudaSinRemision = new RemisionDeuda();
        deudaSinRemision.setTotal(saldoDeudaRemision.getSaldoTotal());
        deudaSinRemision.setMensaje(mensaje);
        final List<Detalle> detalleDeudaSinRemision = new ArrayList<>();
        detalleDeudaSinRemision.add(new Detalle("Impuesto", saldoDeudaRemision.getSaldoImpuesto()));
        detalleDeudaSinRemision.add(new Detalle("Interés", saldoDeudaRemision.getSaldoInteres()));
        detalleDeudaSinRemision.add(new Detalle("Multa", saldoDeudaRemision.getSaldoMulta()));
        detalleDeudaSinRemision.add(new Detalle("Recargo", saldoDeudaRemision.getSaldoRecargo()));
        deudaSinRemision.setDetalle(detalleDeudaSinRemision);
        return deudaSinRemision;
    }

    private void asignarRubros(InfoDeuda infoDeuda, Collection<Item> items, DateFormat dateFormat, Locale locale) throws ParseException {
        LOG.fine("Llamando los objetos requeridos para obtener la deuda firme");
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(locale);
        decimalFormat.applyPattern("###,###.##");
        decimalFormat.setMinimumFractionDigits(2);
        Rubro rubro;
        Tributario contribuyente = infoDeuda.getContribuyente();
        for (Item item : items) {
            if (item.getFechaCorte() != null) {
                asignarFechaCorte(infoDeuda, dateFormat, contribuyente, item);
            }
            int lengthUSD = 4;
            if (item.getDeudaFirme() != null && item.getDeudaFirme().contains("USD")) {
                LOG.fine(item.getDeudaFirme());
                if (infoDeuda.getDeuda() == null) {
                    rubro = crearRubro();
                    rubro.setDescripcion("Saldo Deuda");
                    //Validacion de valor recibido
                    rubro.setValor(crearValor(decimalFormat, item, lengthUSD));
                } else {
                    rubro = infoDeuda.getDeuda();
                    rubro.setValor(rubro.getValor().add(crearValor(decimalFormat, item, lengthUSD)));
                }
                infoDeuda.setDeuda(rubro);
            }
            if (item.getSuspendidas() != null && item.getSuspendidas().contains("USD")) {
                LOG.fine(item.getSuspendidas());
                if (infoDeuda.getImpugnacion() == null) {
                    rubro = crearRubro();
                    rubro.setDescripcion("Saldo Suspendido");
                    //Validacion de valor recibido
                    rubro.setValor(crearValorSuspendidas(decimalFormat, item, lengthUSD));
                } else {
                    rubro = infoDeuda.getImpugnacion();
                    rubro.setValor(rubro.getValor().add(crearValorSuspendidas(decimalFormat, item, lengthUSD)));
                }
                infoDeuda.setImpugnacion(rubro);
            }
        }
    }

	private BigDecimal crearValorSuspendidas(DecimalFormat decimalFormat,
			Item item, int lengthUSD) throws ParseException {
		return new BigDecimal(decimalFormat.parse(item.getSuspendidas()
		        .substring(0, item.getSuspendidas().length() - lengthUSD)).toString());
	}

	private BigDecimal crearValor(DecimalFormat decimalFormat, Item item,
			int lengthUSD) throws ParseException {
		return new BigDecimal(decimalFormat.parse(item.getDeudaFirme()
		        .substring(0, item.getDeudaFirme().length() - lengthUSD)).toString());
	}

	private Rubro crearRubro() {
		return new Rubro();
	}

    private void asignarFechaCorte(InfoDeuda infoDeuda, DateFormat dateFormat,
                                   Tributario contribuyente, Item item) throws ParseException {
        if (contribuyente.getFechaInformacion() == null) {
            contribuyente.setFechaInformacion(dateFormat.parse(item.getFechaCorte()));
        } else if (contribuyente.getFechaInformacion().compareTo(dateFormat.parse(item.getFechaCorte())) < 0) {
            contribuyente.setFechaInformacion(dateFormat.parse(item.getFechaCorte()));
        }
        infoDeuda.setContribuyente(contribuyente);
    }
}
