(function (detalleEstPeriodo) {

    detalleEstPeriodo.ViewModel = {};
    var vm = detalleEstPeriodo.ViewModel;

    vm.mensajePrincipal = ko.observable(undefined);

    vm.detalle = ko.observable();

    vm.aplicarBindings = function(){
        ko.applyBindings(SRIApp.DetalleEstPeriodo.ViewModel, document.getElementById('detalleEstPeriodoContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('detalleEstPeriodoHeader'));

    };

    vm.cargarDetalle = function (data){
        vm.detalle(data);
    };


})(SRIApp.DetalleEstPeriodo = {});