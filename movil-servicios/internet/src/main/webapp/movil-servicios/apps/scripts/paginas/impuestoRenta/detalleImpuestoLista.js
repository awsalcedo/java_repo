(function(detalleImpuestoLista) {

    detalleImpuestoLista.ViewModel = {};
    var vm = detalleImpuestoLista.ViewModel;
    vm.tipoContribuyenteLetra = ko.observable();
    vm.tipoIdentificacion = ko.observable();
    vm.mensajePrincipal = ko.observable();
    vm.listaResultados = ko.observableArray();
    vm.consultarApi = function() {
        var datos;
        $.mobile.loading('show');
        var peticion = $.ajax({
            url: SRIApp.Config.direccionServicios + SRIApp.Config.contextoApi + "v1.0/impuestos/renta/" + this.identificacion + "?tipo=" + this.tipoIdentificacion + "&tipoPersona=" + vm.tipoContribuyenteLetra(),
            type: 'GET',
            timeout: SRIApp.Config.rentaConsultaIdTimeout,
            crossDomain: true,
            dataType: "json"
        })
                .done(function(data) {

                    datos = data;
                })
                .fail(function(xhr, ajaxOptions, thrownError) {

                    SRIApp.DetalleImpuestoRenta.ViewModel.mensajePrincipal(SRIApp.Config.Mensajes.errorConsulta);
                    if (xhr.status === 404 && xhr.responseJSON) {
                        SRIApp.DetalleImpuestoRenta.ViewModel.mensajePrincipal(xhr.responseJSON.mensaje);
                    }
                })
                .always(function(primero, segundo, tercero) {
                    $.mobile.loading('hide');
                    if (segundo === "abort") {
                        return;
                    }
                    vm.verDetalleImpuesto(datos);

                });

        SRIApp.Helpers.agregarPeticionAjax(peticion);
    };

    vm.verDetalleImpuesto = function(data) {
        //vm.consultarApi(this.identificacion);
        $.mobile.loading('hide');
        SRIApp.DetalleImpuestoRenta.ViewModel.cargarDetalle(data);
        $.mobile.changePage("detalleImpuestoRenta.html", SRIApp.Config.changePage);
    };

    vm.aplicarBindings = function() {
        ko.applyBindings(SRIApp.DetalleImpuestoLista.ViewModel, document.getElementById('detalleImpuestoListaContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('detalleImpuestoListaHeader'));

    };


})(SRIApp.DetalleImpuestoLista = {});