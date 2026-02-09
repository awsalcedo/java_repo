(function (calculadoraMenu) {
	
	calculadoraMenu.ViewModel = {};
    var vm = calculadoraMenu.ViewModel;
	
	vm.initConsultas = function () {
        ko.applyBindings(SRIApp.CalculadoraMenu.ViewModel, document.getElementById('calculadoraMenuContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('calculadoraMenuHeader'));
        //vm.consultas(SRIApp.Helpers.cargarConsultas());
        //vm.cargarBanner();
    };

})(SRIApp.CalculadoraMenu = {});