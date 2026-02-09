(function (mensajeInicio) {


    //Crear un ViewModel y asociarlo a la variable principal.ViewModel para que sea accesible desde JS
    mensajeInicio.ViewModel = {};

    var vm = mensajeInicio.ViewModel;

    /////////////////////////////////////////////////
    // PROPIEDADES                                 //
    /////////////////////////////////////////////////

    // Interactividad de la Pagina
    vm.mensaje = ko.observable('Ha ocurrido un error. Por favor regrese al inicio e intentelo nuevamente.');
    vm.titulo = ko.observable('Error');

    /////////////////////////////////////////////////
    // FUNCIONES                                   //
    /////////////////////////////////////////////////

    vm.regresarAlInicio = function () {
        $.mobile.navigate( "#consultasPage" );
    };

    vm.aplicarBindings = function() {
        ko.applyBindings(SRIApp.MensajeInicio.ViewModel, document.getElementById('mensajeInicioContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('mensajeInicioHeader'));
    };


})(SRIApp.MensajeInicio = {});
