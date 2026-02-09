(function(estadoTributario) {

    estadoTributario.ViewModel = {};
    var vm = estadoTributario.ViewModel;
    vm.ruc = ko.observable();
    vm.consultaHabilitada = ko.observable();
    vm.consultaMensajeSecundario = ko.observable();

    vm.consultarApi = function() {
        var datos;
        var peticion = $.ajax({
            url: SRIApp.Config.direccionServicios + SRIApp.Config.contextoApi + "v1.0/estadoTributario/" + vm.ruc(),
            type: 'GET',
            timeout: SRIApp.Config.estadoTributarioConsultaTimeout,
            crossDomain: true,
            dataType: "json"
        })
                .done(function(data) {
                    datos = data;
                    SRIApp.Analytics.registrarEvento("Consultas","Estado Tributario","Éxito",1);
                })
                .fail(function(xhr, ajaxOptions, thrownError) {
                    if (xhr.status == 404 && xhr.responseJSON) {
                        SRIApp.Analytics.registrarEvento("Consultas","Estado Tributario","Éxito",1);
                        SRIApp.DetalleEstadoTributario.ViewModel.mensajePrincipal(xhr.responseJSON.mensaje);
                    } else {
                        SRIApp.DetalleEstadoTributario.ViewModel.mensajePrincipal(SRIApp.Config.Mensajes.errorConsulta);
                        SRIApp.Analytics.registrarEvento("Consultas","Estado Tributario","Error",0);
                    }
                })
                .always(function(primero, segundo, tercero) {
                    $.mobile.loading('hide');
                    if (segundo === "abort") {
                        return;
                    }
                    vm.verDetalleEstado(datos);
                });

        SRIApp.Helpers.agregarPeticionAjax(peticion);
    };

    vm.consultarEstado = function() {
        if (!vm.validarCampos()) {
            return;
        }
        vm.consultarApi();
        $.mobile.loading('show');
    };

    vm.aplicarBindings = function() {
        ko.applyBindings(SRIApp.EstadoTributario.ViewModel, document.getElementById('estadoTributarioContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('estadoTributarioHeader'));
    };

    vm.validarCampos = function() {
        // Start validation:
        $.validity.setup({outputMode: "custom"});

        $.validity.start();

        // Validator methods go here:

        // For instance:
        $("#estadoTributarioPage").find("#idRucEstado").require()
                .minLength(13)
                .match("number");

        // etc.

        // All of the validator methods have been called:
        // End the validation session:
        var result = $.validity.end();

        // Return whether it's okay to proceed with the Ajax:
        return result.valid;
    };

    vm.verDetalleEstado = function(data) {
        SRIApp.DetalleEstadoTributario.ViewModel.ruc(vm.ruc());
        SRIApp.DetalleEstadoTributario.ViewModel.cargarDetalle(data);
        $.mobile.changePage("detalleEstadoTributario.html", SRIApp.Config.changePage);
    };


})(SRIApp.EstadoTributario = {});