package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.comun.DetalleRubro;
import ec.gob.sri.movil.api.comun.Rubro;
import ec.gob.sri.movil.api.matriculacion.BeneficioRemision;
import ec.gob.sri.movil.api.matriculacion.Deuda;
import ec.gob.sri.movil.api.matriculacion.Remision;
import ec.gob.sri.movil.api.matriculacion.Tasa;
import ec.gob.sri.movil.api.matriculacion.Vehiculo;
import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.util.MatriculacionUtil;
import ec.gov.sri.vehiculos.excepcion.ConsultaRecaudacionNoEncontradaException;
import ec.gov.sri.vehiculos.excepcion.ConsultaValoresPagarException;
import ec.gov.sri.vehiculos.excepcion.VehiculoDuplicadoException;
import ec.gov.sri.vehiculos.excepcion.VehiculoNoEncontradoException;
import ec.gov.sri.vehiculos.modelo.ConfiguracionRemision;
import ec.gov.sri.vehiculos.modelo.ConsultaComponente;
import ec.gov.sri.vehiculos.modelo.ConsultaRecaudacion;
import ec.gov.sri.vehiculos.modelo.ConsultaRubro;
import ec.gov.sri.vehiculos.modelo.RegistroPrescripcion;
import ec.gov.sri.vehiculos.web.servicio.ServicioConsultaValoresPagar;
import ec.gov.sri.vehiculos.web.servicio.ServicioVehiculos;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.math.BigDecimal;
import java.util.*;

import static java.math.BigDecimal.ROUND_HALF_UP;
import static java.math.BigDecimal.ZERO;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class MatriculacionBean {

    private static final String PRESCRIPCION = "PRESCRIPCION";
    private static final String REMISION_INTERES = "REMISION_INTERES";
    private static final String VEHICULO_BLOQUEADO = "BLOQUEADO";

    @Inject
    @ServicioRmi
    private ServicioConsultaValoresPagar servicioConsultaValoresPagar;

    @Inject
    @ServicioRmi
    private ServicioVehiculos servicioVehiculos;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public Vehiculo obtenerVehiculo(String placaCamv) throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException {
        Vehiculo vehiculo = null;
        String tienePropietario = MatriculacionUtil.consultarVehiculo(servicioVehiculos, placaCamv);
        if (tienePropietario != null) {
            if ("SI".equalsIgnoreCase(tienePropietario)) {
                vehiculo = obtenerConsultaRecaudacion(placaCamv);
            } else {
                vehiculo = new Vehiculo();
                vehiculo.setInformacion("El vehiculo no tiene registrado un propietario");
            }
        }
        return vehiculo;
    }

    private Vehiculo obtenerConsultaRecaudacion(String placaCamv) throws ConsultaValoresPagarException, ConsultaRecaudacionNoEncontradaException, VehiculoNoEncontradoException, VehiculoDuplicadoException {
        Vehiculo vehiculo = null;
        ConsultaRecaudacion consultaRecaudacion = servicioConsultaValoresPagar.obtenerObjetoConsultaValoresPagarMovil(placaCamv);
        if (consultaRecaudacion != null) {
            vehiculo = new Vehiculo();
            mapearVehiculo(vehiculo, consultaRecaudacion);
            obtenerConsultaRubros(vehiculo, consultaRecaudacion);
            obtenerConsultaRubrosNacionalYSubnacional(vehiculo, consultaRecaudacion);
            obtenerConfiguracionRemision(vehiculo, consultaRecaudacion);
            obtenerRegistroPrescripciones(vehiculo, consultaRecaudacion);
        }
        return vehiculo;
    }

    private void obtenerConfiguracionRemision(Vehiculo vehiculo, ConsultaRecaudacion consultaRecaudacion) {
        List<ConfiguracionRemision> tmp = consultaRecaudacion.getConfiguracionesRemision();
        Remision remision = new Remision();
        remision.setTitulo("BENEFICIOS LEY DE REMISION 2015");
        List<BeneficioRemision> beneficios = new ArrayList<>();
        ConfiguracionRemision ultimaRemision = null;
        for (ConfiguracionRemision confRemision : tmp) {
            if (REMISION_INTERES.equalsIgnoreCase(confRemision.getTipoComponente())) {
                if (ultimaRemision == null) {
                    ultimaRemision = confRemision;
                } else if (ultimaRemision.getFechaInicio().before(confRemision.getFechaInicio())) {
                    ultimaRemision = confRemision;
                }
            }
            if (confRemision.getEsConfiguracionActual() != null && confRemision.getEsConfiguracionActual()) {
                BeneficioRemision beneficio = crearBeneficioRemision();
                seteaMensajeRemision(confRemision, beneficio);
                beneficio.setValor(confRemision.getValorRemision());
                beneficios.add(beneficio);
            }
        }
        asignaMensajeRemisionInteres(remision, ultimaRemision);
        remision.setBeneficios(beneficios);

        if (beneficios.isEmpty()) {
            vehiculo.setRemision(null);
        } else {
            vehiculo.setRemision(remision);
        }

    }

	private BeneficioRemision crearBeneficioRemision() {
		return new BeneficioRemision();
	}

    private void asignaMensajeRemisionInteres(Remision remision, ConfiguracionRemision ultimaRemision) {
        if (ultimaRemision != null && (ultimaRemision.getEsConfiguracionActual() == null || !ultimaRemision.getEsConfiguracionActual())) {
            remision.setMensaje(
                    String.format("El beneficio de remision de intereses se reduce al 50%% a partir del %s hasta el %s",
                            ultimaRemision.getFechaInicio(), ultimaRemision.getFechaFin()));
        }
    }

    private void obtenerRegistroPrescripciones(Vehiculo vehiculo, ConsultaRecaudacion consultaRecaudacion) {
        List<RegistroPrescripcion> prescripciones = consultaRecaudacion.getVehiculo().getPrescripciones();
        for (RegistroPrescripcion regPrescripcion : prescripciones) {
            BeneficioRemision beneficio = crearBeneficioRemision();
            beneficio.setTitulo("IMPUESTO A LA PROPIEDAD AJUSTES");
            beneficio.setDetalle("Beneficio por prescripcion permanente, ya aplicado.");
            beneficio.setValor(crearValorBeneficio(regPrescripcion));
            vehiculo.getRemision().getBeneficios().add(beneficio);
        }
    }

	private BigDecimal crearValorBeneficio(RegistroPrescripcion regPrescripcion) {
		return new BigDecimal(String.valueOf(regPrescripcion.getValorPrescrito()));
	}

    private void seteaMensajeRemision(ConfiguracionRemision confRemision,
                                      BeneficioRemision beneficio) {
        if (PRESCRIPCION.equalsIgnoreCase(confRemision.getTipoComponente())) {
            beneficio.setDetalle("Beneficio por prescripcion permanente, ya descontado del valor a pagar.");
            beneficio.setTitulo("IMPUESTO A LA PROPIEDAD MATRICULA");
        } else if (REMISION_INTERES.equalsIgnoreCase(confRemision.getTipoComponente())) {
            beneficio.setDetalle(String.format("Reduccion ya aplicada, vigente del %s al %s", confRemision.getFechaInicio(), confRemision.getFechaFin()));
            beneficio.setTitulo(String.format("INTERESES AL %.0f%%", confRemision.getPorcentajeRemision()));
        }
    }

    private void obtenerConsultaRubros(Vehiculo vehiculo,
                                       ConsultaRecaudacion consultaRecaudacion) {
        Collection tmp = consultaRecaudacion.getConsultaRubros();
        if (tmp == null || tmp.isEmpty()) {
            vehiculo.setInformacion("El vehiculo no tiene registros por pagar");
        } else {
            List<ConsultaRubro> consultaRubros = (List<ConsultaRubro>) tmp;
            vehiculo.setDeudas(obtenerDeudas(consultaRubros));
            vehiculo.setTotal(obtenerTotalDeudas(vehiculo.getDeudas()));
        }
    }

    private void obtenerConsultaRubrosNacionalYSubnacional(Vehiculo vehiculo, ConsultaRecaudacion consultaRecaudacion) {
        Collection tmpNacional = consultaRecaudacion.getConsultaRubrosNac();
        Collection tmpSubnacional = consultaRecaudacion.getConsultaRubrosSbn();
        if ((tmpNacional == null || tmpNacional.isEmpty())
                && (tmpSubnacional == null || tmpSubnacional.isEmpty())) {
            vehiculo.setInformacion("El vehiculo no tiene registros por pagar");
        } else {
            List<Tasa> tasas = new ArrayList<>();
            List<ConsultaRubro> consultaRubrosNacionales = (List<ConsultaRubro>) tmpNacional;
            if (consultaRubrosNacionales != null && !consultaRubrosNacionales.isEmpty()) {
                Tasa tasaNacional = new Tasa();
                tasaNacional.setDescripcion("NACIONAL");
                tasaNacional.setDeudas(obtenerDeudas(consultaRubrosNacionales));
                tasaNacional.setSubtotal(obtenerTotalDeudas(tasaNacional.getDeudas()));
                tasas.add(tasaNacional);
            }
            List<ConsultaRubro> consultaRubrosSubNacionales = (List<ConsultaRubro>) tmpSubnacional;
            if (consultaRubrosSubNacionales != null && !consultaRubrosSubNacionales.isEmpty()) {
                Tasa tasaSubNacional = new Tasa();
                tasaSubNacional.setDescripcion("SECCIONAL Y OTROS");
                tasaSubNacional.setDeudas(obtenerDeudas(consultaRubrosSubNacionales));
                tasaSubNacional.setSubtotal(obtenerTotalDeudas(tasaSubNacional.getDeudas()));
                tasas.add(tasaSubNacional);
            }
            vehiculo.setTasas(tasas);
            vehiculo.setTotal(obtenerTotalTasas(vehiculo.getTasas()));
        }
    }

    private void mapearVehiculo(Vehiculo vehiculo, ConsultaRecaudacion consultaRecaudacion) {
        vehiculo.setAnioUltimoPago(convertToShort(consultaRecaudacion.getVehiculo().getUltimoAnioPagado()));
        vehiculo.setCamvCpn(consultaRecaudacion.getVehiculo().getNumeroCAMCPN());
        if (consultaRecaudacion.getVehiculo().getCanton() != null) {
            vehiculo.setCantonMatricula(consultaRecaudacion.getVehiculo().getCanton().getDescripcion());
        }
        vehiculo.setCilindraje(consultaRecaudacion.getVehiculo().getCilindraje());
        if (consultaRecaudacion.getVehiculo().getSubClase() != null
                && consultaRecaudacion.getVehiculo().getSubClase().getClase() != null) {
            vehiculo.setClase(consultaRecaudacion.getVehiculo().getSubClase().getClase().getCodigoClase());
        }
        vehiculo.setFechaCaducidadMatricula(consultaRecaudacion.getVehiculo().getFechaCaducidadMatricula());
        vehiculo.setFechaCompra(consultaRecaudacion.getVehiculo().getFechaCompraRegistro());
        vehiculo.setFechaRevision(consultaRecaudacion.getVehiculo().getFechaRevision());
        vehiculo.setFechaUltimaMatricula(consultaRecaudacion.getVehiculo().getFechaUltimaMatricula());
        mapearVehiculoCategoria(vehiculo, consultaRecaudacion);
        vehiculo.setPlaca(consultaRecaudacion.getVehiculo().getNumeroPlaca());
        if (consultaRecaudacion.getVehiculo().getTipoServicio() != null) {
            vehiculo.setServicio(consultaRecaudacion.getVehiculo().getTipoServicio().getDescripcion());
        }
        vehiculo.setTipoUso(consultaRecaudacion.getVehiculo().getCodigoUso());
        vehiculo.setEstadoAuto(consultaRecaudacion.getVehiculo().getEstadoAuto().getCodigoEstadoAuto());
        if(VEHICULO_BLOQUEADO.equals(consultaRecaudacion.getVehiculo().getEstadoAuto().getCodigoEstadoAuto()) && 
        		consultaRecaudacion.getVehiculo().getMotivoCambioEstadoAuto() != null){
        	vehiculo.setMensajeMotivoAuto(consultaRecaudacion.getVehiculo().getMotivoCambioEstadoAuto().getMensajeMotivoAuto());
        }else{
        	vehiculo.setMensajeMotivoAuto(null);
        }
    }

    private void mapearVehiculoCategoria(Vehiculo vehiculo,
                                         ConsultaRecaudacion consultaRecaudacion) {
        if (consultaRecaudacion.getVehiculo().getSubCategoria() != null) {
            vehiculo.setAnioModelo(convertToShort(consultaRecaudacion.getVehiculo().getSubCategoria().getAnioAuto()));
            obtenerSubcategorias(vehiculo, consultaRecaudacion);
        }
    }

    private void obtenerSubcategorias(Vehiculo vehiculo,
                                      ConsultaRecaudacion consultaRecaudacion) {
        if (consultaRecaudacion.getVehiculo().getSubCategoria().getCategoria() != null) {
            if (consultaRecaudacion.getVehiculo().getSubCategoria().getCategoria().getMarca() != null) {
                vehiculo.setMarca(consultaRecaudacion.getVehiculo().getSubCategoria().getCategoria().getMarca().getDescripcionMarca());
            }
            if (consultaRecaudacion.getVehiculo().getSubCategoria().getCategoria().getModelo() != null) {
                vehiculo.setModelo(consultaRecaudacion.getVehiculo().getSubCategoria().getCategoria().getModelo().getDescripcionModelo());
            }
            if (consultaRecaudacion.getVehiculo().getSubCategoria().getCategoria().getPais() != null) {
                vehiculo.setPaisFabricacion(consultaRecaudacion.getVehiculo().getSubCategoria().getCategoria().getPais().getDescripcion());
            }
        }
    }

    private Short convertToShort(Integer integer) {
        return integer == null ? null : integer.shortValue();
    }

    private BigDecimal obtenerTotalTasas(List<Tasa> tasas) {
        BigDecimal total = ZERO.setScale(2, ROUND_HALF_UP);
        if (tasas != null && !tasas.isEmpty()) {
            for (Tasa tasa : tasas) {
                total = total.add(tasa.getSubtotal()).setScale(2, ROUND_HALF_UP);
            }
        }
        return total;
    }

    private BigDecimal obtenerTotalDeudas(List<Deuda> deudas) {
        BigDecimal total = ZERO.setScale(2, ROUND_HALF_UP);
        if (deudas != null && !deudas.isEmpty()) {
            for (Deuda deuda : deudas) {
                total = total.add(deuda.getSubtotal()).setScale(2, ROUND_HALF_UP);
            }
        }
        return total;
    }

    private List<Deuda> obtenerDeudas(List<ConsultaRubro> consultaRubros) {
        Set<Deuda> deudas;
        List<Deuda> deudasList = null;
        if (consultaRubros != null && !consultaRubros.isEmpty()) {
            deudas = new LinkedHashSet<>();
            Deuda deuda = null;
            Rubro rubro;
            for (ConsultaRubro consultaRubro : consultaRubros) {
                rubro = crearRubro();
                rubro.setBeneficiario(consultaRubro.getNombreCorto());
                rubro.setPeriodoFiscal(consultaRubro.getAnioDesdePago().toString().concat(" - ").concat(consultaRubro.getAnioHastaPago().toString()));
                rubro.setDescripcion(consultaRubro.getTipoRubro() == null
                        ? null : consultaRubro.getTipoRubro().getDescripcionTipoRubro());
                rubro.setValor(crearValorRubro(consultaRubro));
                obtenerDetallesRubro(rubro, consultaRubro);
                if (consultaRubro.getTipoDeuda() != null
                        && consultaRubro.getTipoDeuda().getDescripcion() != null) {
                    deuda = obtenerDeuda(deudas, consultaRubro.getTipoDeuda().getDescripcion(), rubro);
                }
                if (deuda != null) {
                    deudas.add(deuda);
                }
            }
            if (!deudas.isEmpty()) {
                deudasList = new ArrayList<>(deudas);
            }
        }
        return deudasList;
    }

	private BigDecimal crearValorRubro(ConsultaRubro consultaRubro) {
		return new BigDecimal(consultaRubro.getValorRubro()).setScale(2, ROUND_HALF_UP);
	}

	private Rubro crearRubro() {
		return new Rubro();
	}

    private void obtenerDetallesRubro(Rubro rubro, ConsultaRubro consultaRubro) {
        if (consultaRubro.getComponentes() != null && !consultaRubro.getComponentes().isEmpty()) {
            List<DetalleRubro> detallesRubro = new ArrayList<>();
            DetalleRubro detalleRubro;
            for (ConsultaComponente componente : consultaRubro.getComponentes()) {
                detalleRubro = crearDetalleRubro();
                detalleRubro.setDescripcion(componente.getComponente().getCodigoComponente());
                detalleRubro.setAnio(componente.getAnioFiscal());
                detalleRubro.setValor(crearValorDetalleRubro(componente));
                detallesRubro.add(detalleRubro);
            }
            Collections.sort(detallesRubro, new Comparator<DetalleRubro>() {
                @Override
                public int compare(DetalleRubro o1, DetalleRubro o2) {
                    char[] descriptionO2 = o2.getDescripcion().toCharArray();
                    char[] descriptionO1 = o1.getDescripcion().toCharArray();
                    //Ordeno descendente por anio
                    int peso = o2.getAnio() * 1000 - o1.getAnio() * 1000;
                    //Ordeno acendente por las 2 primeras letras
                    peso = peso + (descriptionO1[0] * 10 + descriptionO1[1]) - (descriptionO2[0] * 10 + descriptionO2[1]);
                    //Ordeno por la longitud de la palabra si comienzan con las mismas 2 letras
                    if (o2.getDescripcion().substring(0, 2).equals(o1.getDescripcion().substring(0, 2))) {
                        peso = peso + descriptionO1.length - descriptionO2.length;
                    }
                    return peso;
                }
            });
            rubro.setDetallesRubro(detallesRubro);
        }
    }

	private BigDecimal crearValorDetalleRubro(ConsultaComponente componente) {
		return new BigDecimal(componente.getValorComponente()).setScale(2, ROUND_HALF_UP);
	}

	private DetalleRubro crearDetalleRubro() {
		return new DetalleRubro();
	}

    private Deuda obtenerDeuda(Set<Deuda> deudas, String descripcion, Rubro rubro) {
        Deuda deuda = null;
        List<Rubro> rubros;
        if (deudas == null || deudas.isEmpty()) {
            deuda = inicializarDeuda(descripcion);
        } else {
            for (Deuda deudaTmp : deudas) {
                if (deudaTmp.getDescripcion().equals(descripcion)) {
                    deuda = deudaTmp;
                    break;
                }
            }
        }
        if (deuda == null) {
            deuda = inicializarDeuda(descripcion);
        }
        rubros = deuda.getRubros();
        rubros.add(rubro);
        deuda.setSubtotal(deuda.getSubtotal().add(rubro.getValor()).setScale(2, ROUND_HALF_UP));
        deuda.setRubros(rubros);
        return deuda;
    }

    private Deuda inicializarDeuda(String descripcion) {
        Deuda deuda = new Deuda();
        deuda.setDescripcion(descripcion);
        deuda.setSubtotal(ZERO.setScale(2, ROUND_HALF_UP));
        deuda.setRubros(new ArrayList<Rubro>());
        return deuda;
    }

}
