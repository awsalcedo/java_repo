(function(detalleEstadoTributario) {

    detalleEstadoTributario.ViewModel = {};
    var vm = detalleEstadoTributario.ViewModel;

    vm.mensajePrincipal = ko.observable(undefined);

    vm.ruc = ko.observable();
    vm.detalle = ko.observable();

    /*    vm.detalle.subscribe(function(newValue) {
     alert("Valor " + newValue);
     });*/

    vm.aplicarBindings = function() {
        ko.applyBindings(SRIApp.DetalleEstadoTributario.ViewModel, document.getElementById('detalleEstadoTributarioContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('detalleEstadoTributarioHeader'));
    };

    vm.cargarDetalle = function(data) {
        vm.detalle(data);
        //$.mobile.changePage("detalleNoticia.html", { transition: "none" });
    };

    vm.verPeriodos = function() {
        SRIApp.DetalleEstPeriodo.ViewModel.cargarDetalle(this);
        $.mobile.changePage("detalleEstPeriodo.html", SRIApp.Config.changePage);
    };

    vm.consultarApiDeudas = function() {
        var datos;
        var peticion = $.ajax({
            url: SRIApp.Config.direccionServicios + SRIApp.Config.contextoApi + "v1.0/deudas/porIdentificacion/" + vm.ruc(),
            type: 'GET',
            timeout: SRIApp.Config.deudaIdNombreTimeout,
            crossDomain: true,
            dataType: "json"
        })
                .done(function(data) {

                    datos = data;
                })
                .fail(function(xhr, ajaxOptions, thrownError) {

                    SRIApp.DetalleDeudas.ViewModel.mensajePrincipal(SRIApp.Config.Mensajes.errorConsulta);
                    if (xhr.status === 404 && xhr.responseJSON) {
                        SRIApp.DetalleDeudas.ViewModel.mensajePrincipal(xhr.responseJSON.mensaje);
                    }

                })
                .always(function(primero, segundo, tercero) {
                    $.mobile.loading('hide');
                    if (segundo === "abort") {
                        return;
                    }
                    vm.navegarDeuda(datos);

                });

        SRIApp.Helpers.agregarPeticionAjax(peticion);
    };

    vm.verDeuda = function(data) {
        $.mobile.loading('show');
        srilog.log('Ver deuda');
        vm.consultarApiDeudas();
    };

    vm.navegarDeuda = function(data) {
        SRIApp.DetalleDeudas.ViewModel.cargarDetalle(data);
        $.mobile.changePage("detalleDeudas.html", SRIApp.Config.changePage);
    };

})(SRIApp.DetalleEstadoTributario = {});