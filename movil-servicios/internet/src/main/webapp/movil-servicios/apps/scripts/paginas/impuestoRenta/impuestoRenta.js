(function (impuestoRenta) {

    impuestoRenta.ViewModel = {};
    var vm = impuestoRenta.ViewModel;
    vm.tipoContribuyente = ko.observable('natural');
    vm.tipoIdentificacion = ko.observable();
    vm.nombres = ko.observable();
    vm.apellidos = ko.observable();
    vm.identificacion = ko.observable();
    vm.consultaHabilitada = ko.observable();
    vm.consultaMensajeSecundario = ko.observable();
    vm.nombreCompleto = ko.computed(function () {
        if (vm.nombres() && vm.apellidos()) {
            return vm.apellidos().toUpperCase().trim() + ' %' + vm.nombres().toUpperCase().trim();
        }
        if (vm.apellidos() && !vm.nombres()) {
            return vm.apellidos().toUpperCase().trim() + ' ';
        }
        if (vm.nombres() && !vm.apellidos()) {
            return '% ' + vm.nombres().toUpperCase().trim();
        }
        return undefined;
    });
    vm.tabJuridico = ko.computed(function () {
        if (vm.tipoContribuyente() === 'natural') {
            return '';
        } else {
            return 'ui-btn-active ui-state-persist';
        }
    });
    vm.tabNatural = ko.computed(function () {
        if (vm.tipoContribuyente() === 'natural') {
            return 'ui-btn-active ui-state-persist';
        } else {
            return '';
        }
    });
    vm.listaTiposIdentificacion = ko.computed(function () {
        if (vm.tipoContribuyente() === 'natural') {
            return datosBase.tiposIdentificacion.natural;
        } else {
            return datosBase.tiposIdentificacion.juridico;
        }
    });
    vm.tipoContribuyenteLetra = ko.computed(function () {
        var letra;
        switch (vm.tipoContribuyente()) {
            case 'natural':
                letra = 'N';
                break;
            case 'juridico':
                letra = 'J';
                break;
        }
        return letra;
    });
    vm.tipoIdentificacionLetra = ko.computed(function () {
        var letra;
        switch (vm.tipoIdentificacion()) {
            case 'RUC':
                letra = 'R';
                break;
            case 'CED':
                letra = 'C';
                break;
            case 'PAS':
                letra = 'P';
                break;
            case 'NOM':
            case 'RAZ':
                letra = 'N';
                break;
        }
        return letra;
    });
    vm.longitudIdentificacion = ko.computed(function () {
        var longitud;
        switch (vm.tipoIdentificacion()) {
            case 'RUC':
                longitud = 13;
                break;
            case 'CED':
                longitud = 10;
                break;
            case 'PAS':
                longitud = 20;
                break;
            case 'RAZ':
                longitud = 100;
                break;
            default:
                longitud = 40;
                break;
        }
        return longitud;
    });
    vm.tipoCaja = ko.computed(function () {
        var tipo;
        switch (vm.tipoIdentificacion()) {
            case 'RUC':
            case 'CED':
                tipo = 'tel';
                break;
            case 'PAS':
            case 'RAZ':
                tipo = 'text';
                break;
            default:
                tipo = 'text';
                break;
        }

        //Fix para windows phone
        if (window.device && window.device.platform) {
            if ((window.device.platform).toUpperCase().indexOf('WIN') > -1) {
                tipo = 'text';
            }
        }

        return tipo;
    });

    vm.etiquetaIdentificacion = ko.computed(function () {
        return $("#tipoIdentificacion option[value='" + vm.tipoIdentificacion() + "']").text() + ':';
    });

    vm.tipoIdentificacion.subscribe(function (newValue) {
        vm.identificacion(undefined);
        vm.nombres(undefined);
        vm.apellidos(undefined);
    });

    vm.seleccionarTipoContibuyente = function (tipo) {
//        if(vm.tipoContribuyente() === 'natural'){
//            vm.tipoContribuyente('juridico');
//        }else{
//            vm.tipoContribuyente('natural');
//        }
        vm.tipoContribuyente(tipo);
    };

    vm.tipoContribuyente.subscribe(function (value) {
        vm.tipoIdentificacion('RUC');
    });

    vm.aplicarBindings = function () {
        ko.applyBindings(SRIApp.ImpuestoRenta.ViewModel, document.getElementById('impuestoRentaContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('impuestoRentaHeader'));
    };

    vm.consultarApiNombre = function () {
        var datos;
        var razon = vm.identificacion();
        if (vm.tipoContribuyenteLetra() == 'N') {
            razon = vm.nombreCompleto();
        }
        if (razon) {
            razon = encodeURIComponent(razon.toUpperCase());
        }
        razon = razon.toUpperCase(); //TODO: Cambiar en las propiedades del view model 
        var peticion = $.ajax({
            url: SRIApp.Config.direccionServicios + SRIApp.Config.contextoApi + "v1.0/impuestos/renta/contribuyentes/" + razon + "?tipoPersona=" + vm.tipoContribuyenteLetra() + "&resultados=" + SRIApp.Config.rentaNumeroResultados,
            type: 'GET',
            timeout: SRIApp.Config.rentaConsultaNombreTimeout,
            crossDomain: true,
            dataType: "json"
        })
            .done(function (data) {
                datos = data;
                SRIApp.Analytics.registrarEvento("Consultas","Impuesto a la Renta","Éxito",1);
            })
            .fail(function (xhr, ajaxOptions, thrownError) {

                if (xhr.status === 404 && xhr.responseJSON) {
                    SRIApp.DetalleImpuestoLista.ViewModel.mensajePrincipal(xhr.responseJSON.mensaje);
                    SRIApp.Analytics.registrarEvento("Consultas","Impuesto a la Renta","Éxito",1);
                }else{
                    SRIApp.DetalleImpuestoLista.ViewModel.mensajePrincipal(SRIApp.Config.Mensajes.errorConsulta);
                    SRIApp.Analytics.registrarEvento("Consultas","Impuesto a la Renta","Error",0);
                }
            })
            .always(function (primero, segundo, tercero) {
                $.mobile.loading('hide');
                if (segundo === "abort") {
                    return;
                }
                vm.verListaContribuyentes(datos);

            });

        SRIApp.Helpers.agregarPeticionAjax(peticion);
    };

    vm.consultarApiId = function () {
        var datos;
        var peticion = $.ajax({
            url: SRIApp.Config.direccionServicios + SRIApp.Config.contextoApi + "v1.0/impuestos/renta/" + vm.identificacion() + "?tipo=" + vm.tipoIdentificacionLetra() + "&tipoPersona=" + vm.tipoContribuyenteLetra(),
            type: 'GET',
            timeout: SRIApp.Config.rentaConsultaIdTimeout,
            crossDomain: true,
            dataType: "json"
        })
            .done(function (data) {
                datos = data;
                SRIApp.Analytics.registrarEvento("Consultas","Impuesto a la Renta","Éxito",1);
            })
            .fail(function (xhr, ajaxOptions, thrownError) {


                if (xhr.status === 404 && xhr.responseJSON) {
                    SRIApp.DetalleImpuestoRenta.ViewModel.mensajePrincipal(xhr.responseJSON.mensaje);
                    SRIApp.Analytics.registrarEvento("Consultas","Impuesto a la Renta","Éxito",1);
                } else {
                    SRIApp.DetalleImpuestoRenta.ViewModel.mensajePrincipal(SRIApp.Config.Mensajes.errorConsulta);
                    SRIApp.Analytics.registrarEvento("Consultas","Impuesto a la Renta","Error",0);
                }
            })
            .always(function (primero, segundo, tercero) {
                $.mobile.loading('hide');
                if (segundo === "abort") {
                    return;
                }
                vm.verDetalleImpuesto(datos);

            });

        SRIApp.Helpers.agregarPeticionAjax(peticion);
    };

    vm.consultarImpuesto = function () {

        if (!vm.validarCampos()) {
            return;
        }

        if (vm.tipoIdentificacionLetra() === 'N') {
            vm.consultarApiNombre();
        } else {
            vm.consultarApiId();
        }

        $.mobile.loading('show');
    };

    vm.verDetalleImpuesto = function (data) {
        SRIApp.DetalleImpuestoRenta.ViewModel.cargarDetalle(data);
        $.mobile.changePage("detalleImpuestoRenta.html", SRIApp.Config.changePage);
    };

    vm.verListaContribuyentes = function (data) {
        SRIApp.DetalleImpuestoLista.ViewModel.listaResultados(data);
        SRIApp.DetalleImpuestoLista.ViewModel.tipoContribuyenteLetra(vm.tipoContribuyenteLetra());
        $.mobile.changePage("detalleImpuestoLista.html", SRIApp.Config.changePage);
    };

    vm.validarCampos = function () {
        // Start validation:
        $.validity.setup({outputMode: "custom"});

        $.validity.start();

        // Validator methods go here:
        if (vm.tipoIdentificacion() === 'NOM') {
            $("#impuestoRentaPage #apellidos").require();
            //$("#impuestoRentaPage #nombres").require();
        } else {
            $("#impuestoRentaPage #identificacion").require();
        }

        switch (vm.tipoIdentificacion()) {
            case 'RUC':
                $("#impuestoRentaPage #identificacion").minLength(13);
                $("#impuestoRentaPage #identificacion").maxLength(13);
                $("#impuestoRentaPage #identificacion").match("number");
                break;
            case 'CED':
                $("#impuestoRentaPage #identificacion").minLength(10);
                $("#impuestoRentaPage #identificacion").maxLength(10);
                $("#impuestoRentaPage #identificacion").match("number");
                break;
            case 'PAS':
                $("#impuestoRentaPage #identificacion").minLength(1);//TODO Validar
                $("#impuestoRentaPage #identificacion").maxLength(20);
                break;
            case 'NOM':
                $("#impuestoRentaPage #apellidos").minLength(2);
//                $("#impuestoRentaPage #nombres").minLength(2);
                $("#impuestoRentaPage #apellidos").maxLength(30);
                //$("#impuestoRentaPage #nombres").maxLength(30);
                break;
            case 'RAZ':
                $("#impuestoRentaPage #identificacion").minLength(2);
                $("#impuestoRentaPage #identificacion").maxLength(100);
                break;
        }

        var result = $.validity.end();

        // Return whether it's okay to proceed with the Ajax:
        return result.valid;
    };


})(SRIApp.ImpuestoRenta = {});