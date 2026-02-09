(function(detalleImpuestoRenta) {
    detalleImpuestoRenta.ViewModel = {};
    var vm = detalleImpuestoRenta.ViewModel;
    vm.mensajePrincipal = ko.observable(undefined);
    vm.detalle = ko.observable();

    vm.aplicarBindings = function() {
        ko.applyBindings(SRIApp.DetalleImpuestoRenta.ViewModel, document.getElementById('detalleImpuestoRentaContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('detalleImpuestoRentaHeader'));

    };

    vm.cargarDetalle = function(data) {
        vm.detalle(data);
        //$.mobile.changePage("detalleNoticia.html", { transition: "none" });
    };

})(SRIApp.DetalleImpuestoRenta = {});