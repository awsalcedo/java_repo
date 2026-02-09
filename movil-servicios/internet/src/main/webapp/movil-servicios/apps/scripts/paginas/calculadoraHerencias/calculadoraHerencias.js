(function (calculadoraHerencias) {
	
	calculadoraHerencias.ViewModel = {};
    var vm = calculadoraHerencias.ViewModel;
	
	vm.unionHecho = ko.observable();
	vm.valorPatrimonioFamiliar = ko.observable();
	vm.heredaVivienda = ko.observable();
	vm.valorVivienda = ko.observable(); 
	vm.numeroHerederos = ko.observable(); 
	
	vm.initConsultas = function () {
        ko.applyBindings(SRIApp.CalculadoraHerencias.ViewModel, document.getElementById('calculadoraMenuContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('calculadoraMenuHeader'));
        //vm.consultas(SRIApp.Helpers.cargarConsultas());
        //vm.cargarBanner();
    };

})(SRIApp.CalculadoraHerencias = {});