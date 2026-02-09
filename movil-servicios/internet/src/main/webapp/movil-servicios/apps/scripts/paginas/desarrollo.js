(function (desarrollo) {

    desarrollo.ViewModel = {};
    var vm = desarrollo.ViewModel;

    //Direccion donde se encuentra alojada la API
    vm.direccionServicios = ko.observable(SRIApp.Config.direccionServicios);
    vm.contextoApi = ko.observable(SRIApp.Config.contextoApi);

    vm.enablelog = ko.observable(SRIApp.Config.enablelog);
    vm.contextoCalculadora = ko.observable(SRIApp.Config.contextoCalculadora);
    vm.paramsCalculadora = ko.observable(SRIApp.Config.paramsCalculadora);

    vm.enablelogalert = ko.observable(SRIApp.Config.enablelogalert);

    vm.enablelog.subscribe(function(value) {
        //alert(value);
        $('#logActivar').checkboxradio("refresh");
        //$('#cmbProvincia').selectmenu("refresh");
    });
    vm.enablelogalert.subscribe(function(value) {
        //alert(value);
        $('#alertActivar').checkboxradio("refresh");
        //$('#cmbProvincia').selectmenu("refresh");
    });

    vm.guardar = function() {

        SRIApp.Config.direccionServicios = vm.direccionServicios();
        SRIApp.Config.contextoApi = vm.contextoApi();
        SRIApp.Config.enablelog = vm.enablelog();
        SRIApp.Config.enablelogalert = vm.enablelogalert();
        SRIApp.Config.contextoCalculadora = vm.contextoCalculadora();
        SRIApp.Config.paramsCalculadora = vm.paramsCalculadora();

        window.localStorage.setItem("direccionServicios", vm.direccionServicios());
        window.localStorage.setItem("contextoApi", vm.contextoApi());
        window.localStorage.setItem("enablelog", vm.enablelog());
        window.localStorage.setItem("enablelogalert", vm.enablelogalert());
        window.localStorage.setItem("contextoCalculadora", vm.contextoCalculadora());
        window.localStorage.setItem("paramsCalculadora", vm.paramsCalculadora());

        navigator.notification.alert('Guardado', SRIApp.Helpers.aceptarDialogo,SRIApp.Config.tituloAlert,SRIApp.Config.okAlert);

    };

    vm.borrarCache = function(){
        window.localStorage.removeItem("noticiasDestacadas");
        window.localStorage.removeItem("agencias");
        window.localStorage.removeItem("fechaAgencias");
        window.localStorage.removeItem("provinciasAgencias");
        window.localStorage.removeItem("contextoCalculadora");
        window.localStorage.removeItem("paramsCalculadora");
        navigator.notification.alert('Se eliminaron los datos de cache.', SRIApp.Helpers.aceptarDialogo,SRIApp.Config.tituloAlert,SRIApp.Config.okAlert);
    };

    vm.reinicializar = function(){
        window.localStorage.clear();
        navigator.notification.alert('Reinicializado. Cierre la Aplicación.', SRIApp.Helpers.aceptarDialogo,SRIApp.Config.tituloAlert,SRIApp.Config.okAlert);
    };

    vm.aplicarBindings = function(){

        SRIApp.Desarrollo.ViewModel.direccionServicios(SRIApp.Config.direccionServicios);
        SRIApp.Desarrollo.ViewModel.contextoApi(SRIApp.Config.contextoApi);
        SRIApp.Desarrollo.ViewModel.enablelog(SRIApp.Config.enablelog);
        SRIApp.Desarrollo.ViewModel.enablelogalert(SRIApp.Config.enablelogalert);
        SRIApp.Desarrollo.ViewModel.contextoCalculadora(SRIApp.Config.contextoCalculadora);
        SRIApp.Desarrollo.ViewModel.paramsCalculadora(SRIApp.Config.paramsCalculadora);

        ko.applyBindings(SRIApp.Desarrollo.ViewModel, document.getElementById('desarrolloContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('desarrolloHeader'));

        $('#logActivar').checkboxradio();
        $('#alertActivar').checkboxradio();
    };

    vm.abrirEnlace = function(){
        var ref = window.open(vm.direccionServicios()+vm.contextoCalculadora(), '_blank', SRIApp.Config.paramsCalculadora);
    };

})(SRIApp.Desarrollo = {});
