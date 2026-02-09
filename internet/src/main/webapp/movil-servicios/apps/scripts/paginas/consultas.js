(function (consultas) {

    consultas.ViewModel = {};
    var vm = consultas.ViewModel;

    //Variable de timer
    var SRIConsultasTimer = [];

    //Propiedades
    vm.estadoConsultas = ko.observableArray(datosBase.estadoConsultas);
    vm.consultas = ko.observableArray();

    //Banner - gecl080213
    vm.banner = ko.observable();

    vm.cargarBannerCache = function (){
        if (window.localStorage.getItem("banner")) {
            vm.banner(JSON.parse(window.localStorage.getItem("banner")));
        }
    };

    vm.cargarBanner = function (fecha) {
        $.mobile.loading('show');
        $.ajax({
            url: SRIApp.Config.direccionServicios + SRIApp.Config.contextoApi + "v1.0/banner",
            type: 'GET',
            timeout: SRIApp.Config.bannerTimeout,
            crossDomain: true,
            //contentType: "application/json; charset=utf-8"
            dataType: "json"

        })
            .done(function (data) {
                vm.banner(data);
                window.localStorage.setItem("banner", JSON.stringify(data)); //descomentar
                window.localStorage.setItem("fechaBanner", fecha);
                SRIApp.bannerTimestamp = new Date().getTime();
                srilog.log('[LOG] Se cargo desde Banner');
            })
            .fail(function (jqXHR, textStatus) {
                if (jqXHR.status == 204) {
                    vm.banner(undefined);
                } else {
                    vm.cargarBannerCache();
                }
                srilog.log("Cargar de cache Banner: " + textStatus);
            })
            .always(function () {
                $.mobile.loading('hide');
            });
    };

    //Metodos
    vm.consultarEstado = function (navegar, id) {
        $.mobile.loading('show');
        srilog.log('Consultando servicios habilitados');
        var peticion = $.ajax({
            url: SRIApp.Config.direccionServicios + SRIApp.Config.contextoApi + "v1.0/estado",
            type: 'GET',
            timeout: SRIApp.Config.estadoTimeout,
            crossDomain: true,
            dataType: "json"
        })
            .done(function (data) {
                srilog.log('Consulta estado EXITO');
                var datosEstado = data.estado ? data.estado : data.estadoConsultas;
                vm.consultas(SRIApp.Helpers.actualizarConsultas(datosEstado, data.fechaEstado));
                if (data.fechaBanner) {
                    if (window.localStorage.getItem("fechaBanner") < data.fechaBanner) {
                        //window.localStorage.setItem("fechaBanner", data.fechaBanner);
                        vm.cargarBanner(data.fechaBanner);
                    }else{
                        vm.cargarBannerCache();
                    }
                    SRIApp.estadoTimestamp = new Date().getTime();
                }
            })
            .fail(function (xhr, ajaxOptions, thrownError) {
                srilog.log('Consulta estado ERROR ' + JSON.stringify(xhr) + ' ' + ajaxOptions + ' ' +thrownError );
                vm.cargarBannerCache();
            })
            .always(function (primero, segundo, tercero) {
                $.mobile.loading('hide');
                if (segundo === "abort") {
                    return;
                }
                if (navegar) {
                    navegar(id);
                }
            });
        //SRIApp.Helpers.agregarPeticionAjax(peticion);
    };

    vm.initConsultas = function () {
        ko.applyBindings(SRIApp.Consultas.ViewModel, document.getElementById('consultasContent'));
        ko.applyBindings(SRIApp.Global.ViewModel, document.getElementById('consultasHeader'));
        vm.consultas(SRIApp.Helpers.cargarConsultas());
        //vm.cargarBanner();
    };

    vm.localTimerConsultas = function () {
        var d = new Date();
        if (!window.localStorage.getItem("timer")) {
            window.localStorage.setItem("timer", d.getTime());
        }
        //Valido que la no se traslapen dos estados de tiempo
        /*if (d.getTime() > parseInt(window.localStorage.getItem("timer")) + SRIApp.Config.actualizarEstado + SRIApp.Config.timerConsultas - 1) {
            SRIApp.Consultas.ViewModel.consultarEstado();
            window.localStorage.setItem("timer", d.getTime());
            *//*for(var i in SRIConsultasTimer){
                clearInterval(SRIConsultasTimer.pop());
            }
            SRIConsultasTimer.push(setInterval(SRIApp.Consultas.ViewModel.localTimerConsultas, SRIApp.Config.timerConsultas));*//*
        }*/
        if (d.getTime() > (parseInt(window.localStorage.getItem("timer")) + SRIApp.Config.validezEstado)) {
            SRIApp.Consultas.ViewModel.consultarEstado();
            window.localStorage.setItem("timer", d.getTime());
        }
    };

    vm.showConsultas = function () {
        SRIApp.Consultas.ViewModel.localTimerConsultas();
        SRIConsultasTimer.push(setInterval(SRIApp.Consultas.ViewModel.localTimerConsultas, SRIApp.Config.timerConsultas));
        vm.consultarValidez(vm.consultarEstado);
    };


    //Detengo el timer si no estoy en la pagina de consultas
    vm.hideConsultas = function () {
        for(var i in SRIConsultasTimer){
            clearInterval(SRIConsultasTimer.pop());
        }
    };

    vm.consultarValidez = function (consulta, navegar, id) {
        srilog.log('Ingreso consultar validez');
        var tiempoActual = new Date().getTime();
        if (!SRIApp.estadoTimestamp) {
            srilog.log('No hay timestamp estado');
            SRIApp.estadoTimestamp = 0;
        }
        if (tiempoActual - SRIApp.estadoTimestamp > SRIApp.Config.validezEstado) {
            srilog.log('Se consulto el estado');
            srilog.log((tiempoActual - SRIApp.estadoTimestamp) + ' : ' + SRIApp.Config.validezEstado);
            if (navegar) {
                consulta(navegar, id);
            } else {
                consulta();
            }
        } else {
            srilog.log('No se consulto el estado');
            if (navegar) {
                navegar(id);
            }
        }
    };


    vm.navegarHaciaConsulta = function (id) {
        srilog.log('Navegando a la consulta ' + id);
        var consulta = _.find(vm.consultas(), function (cons) {
            return cons.id === id;
        });

        if (!consulta) {
            return;
        }

        var pantalla = eval(consulta.objeto); // jshint ignore:line
        pantalla.consultaHabilitada(consulta.habilitada);
        pantalla.consultaMensajeSecundario(consulta.mensajeSecundario);

        $.mobile.changePage(consulta.url, SRIApp.Config.changePage);
    };

    vm.accederConsulta = function (id) {
        srilog.log('Ingreso acceder consulta');
        vm.consultarValidez(vm.consultarEstado, vm.navegarHaciaConsulta, id);
    };


})(SRIApp.Consultas = {});