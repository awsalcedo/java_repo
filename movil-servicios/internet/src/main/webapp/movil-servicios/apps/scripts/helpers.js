(function (helpers) {

    //Bindings para listviews
    ko.bindingHandlers.jqmRefreshList = {
        update: function (element, valueAccessor) {
            ko.utils.unwrapObservable(valueAccessor()); // make this update fire each time the array is updated.
            try {
                $(element).listview();
                $(element).listview("refresh");
            } catch (ex) {
            }

        }
    };

    ko.bindingHandlers.jqmRefreshCheckbox = {
        /*        init: function(element, valueAccessor) {

         // set the dom element to a checkbox and initialize it (for jquerymobile)
         var checkbox = $(element);
         checkbox.checkboxradio();
         checkbox.attr('type', 'checkbox');

         // register change event to update the model on changes to the dom
         ko.utils.registerEventHandler(element, "change", function() {
         valueAccessor()(

         // off because it is before the ui has refreshed
         $(this).siblings('label.ui-checkbox-off').length > 0
         );
         });
         },*/
        init: ko.bindingHandlers.checked.init,
        update: function (element, valueAccessor) {

            //ko.bindingHandlers.checked.update.apply(this, arguments);
            //$(element).checkboxradio("refresh");


            if (ko.bindingHandlers.checked.update)
                ko.bindingHandlers.checked.update.apply(this, arguments); //for KO < v3, delegate the call
            else
                ko.utils.unwrapObservable(valueAccessor()); //for KO v3, force a subscription to get further updates

            //if ($(element).data("mobile-checkboxradio")) //calling 'refresh' only if already enhanced by JQM
            $(element).checkboxradio();
            $(element).checkboxradio('refresh');
        }
    };

    ko.bindingHandlers.jqmOptions = {

        update: function (element, valueAccessor, allBindingsAccessor, context) {
            ko.bindingHandlers.options.update(element, valueAccessor, allBindingsAccessor, context);
            $(element).selectmenu();
            $(element).selectmenu("refresh", true);
        }
    };

    ko.bindingHandlers.jqSlider = {
        init: function (element, valueAccessor, allBindingsAccessor) {
            var currentValue = valueAccessor();
            var bindings = allBindingsAccessor();
            if (bindings.options === undefined) {
                $(element).slider(currentValue);
            }
            else {
                var called = 0;
                bindings.optionsAfterRender = function (option, item) {
                    called++;
                    if (called == 2)
                        $(element).slider(currentValue);
                };
            }

        },
        update: function (element) {
            $(element).slider("refresh");
        }
    };

    ko.bindingHandlers.jqmRadio = {
        init: function (element, valueAccessor) {
            var result = ko.bindingHandlers.checked.init.apply(this, arguments);
            try {
                $(element).checkboxradio("refresh");
            } catch (x) {
            }
            return result;
        },
        update: function (element, valueAccessor) {
            ko.bindingHandlers.checked.update.apply(this, arguments);
            //var value = valueAccessor();
            //var valueUnwrapped = ko.utils.unwrapObservable(value);
            try {
                $(element).checkboxradio("refresh");
            } catch (x) {
            }
        }
    };

    ko.bindingHandlers.jqmFlip = {
        init: function (element, valueAccessor) {
            $('[data-role="slider"]').slider();
            var result = ko.bindingHandlers.value.init.apply(this, arguments);
            try {
                $(element).slider("refresh");
            } catch (x) {
            }
            return result;
        },
        update: function (element, valueAccessor) {
            $('[data-role="slider"]').slider();
            ko.bindingHandlers.value.update.apply(this, arguments);
            var value = valueAccessor();
            var valueUnwrapped = ko.utils.unwrapObservable(value);
            try {
                $(element).slider("refresh");
            } catch (x) {
            }
        }
    };

    ko.bindingHandlers.jqmSlider = {
        init: function (element, valueAccessor) {
            $('[data-role="slider"]').slider();
        }
    };

    ko.bindingHandlers.allCheckboxes = {
        init: function (element, valueAccessor) {
            $('[type="checkbox"]').checkboxradio();
        }
    };

    ko.bindingHandlers.jqmChecked = {
        init: ko.bindingHandlers.checked.init,
        update: function (element, valueAccessor) {
            //KO v3 and previous versions of KO handle this differently
            //KO v3 does not use 'update' for 'checked' binding
            if (ko.bindingHandlers.checked.update)
                ko.bindingHandlers.checked.update.apply(this, arguments); //for KO < v3, delegate the call
            else
                ko.utils.unwrapObservable(valueAccessor()); //for KO v3, force a subscription to get further updates

            if ($(element).data("mobile-checkboxradio")) //calling 'refresh' only if already enhanced by JQM
                $(element).checkboxradio('refresh');
        }
    };

    ko.bindingHandlers.lista = {
        update: function (elemento, valueAccessor) {
            ko.utils.unwrapObservable(valueAccessor());
            try {
                $(elemento).listview('refresh');
            } catch (ex) {
            }
        }
    };

    ko.bindingHandlers.mobileEnable = {
        update: function (el) {
            ko.bindingHandlers.enable.update.apply(el, arguments);
            $.fn.button && $(el).button() && $(el).button('refresh'); // jshint ignore:line
        }
    };

    ko.extenders.booleanValue = function (target) {
        target.formattedValue = ko.computed({
            read: function () {
                if (target() === true)
                    return "true";
                else if (target() === false)
                    return "false";
            },
            write: function (newValue) {
                if (newValue) {
                    if (newValue === "false")
                        target(false);
                    else if (newValue === "true")
                        target(true);
                }
            }
        });

        target.formattedValue(target());
        return target;
    };


    /**
     * Asocia todos los enlaces de un contenedor al navegador externo
     * @param contenedor Selector del elemento HTML que contiene los enlaces
     */
    helpers.asociarEnlacesAlNavegadorExterno = function (contenedor) {
        $(contenedor).on('click', 'a', function () {
            window.open($(this).attr('href'), '_system');
            return false;
        });
    };


    // Funciones Utilitarias Generales
    helpers.aplicarBindings = function () {
        // Inicializar los bindings de la pagina principal

        ko.applyBindings(SRIApp.Principal.ViewModel, document.getElementById('principal'));
        //ko.applyBindings(SRIApp.Principal.Noticias.ViewModel, document.getElementById('contenedorNoticias'));
        //ko.applyBindings(new principal.ViewModel(), document.getElementById('detalleNoticia'));

    };

    helpers.aplicarBindingDetalleNoticias = function () {
        ko.applyBindings(SRIApp.DetalleNoticia.ViewModel, document.getElementById('detalleNoticia'));
    };


    /**
     * Cambia la imagen de la marquesina según la direccion dada
     * @param direccion Direccion a la que se hizo el gesto DER o IZQ
     * @private Para uso del control de marquesina solamente
     */
    helpers._cambiarMarquesina = function (direccion) {
        var galeria = $('.marquesina');
        var barraProgreso = galeria.find('.progreso');
        var elementoActual = $('.ui-galeria li.activo');
        var elementoLimite = (direccion == 'DER') ? galeria.find('li.ultimo') : galeria.find('li.primero');
        barraProgreso.stop().css('width', 0);
        $('#galeriaHF').val((new Date()).getTime());
        elementoActual.removeClass('activo');
        elementoActual.hide();
        if (direccion == 'DER') {
            elementoActual = elementoActual.hasClass('primero') ? elementoLimite : elementoActual.prev();
        } else {
            elementoActual = elementoActual.hasClass('ultimo') ? elementoLimite : elementoActual.next();
        }
        elementoActual.addClass("activo");
        elementoActual.fadeIn(500);
        var leyendaElemento = elementoActual.find('.leyenda');
        var zonaMensajes = $('.ui-galeria .mensaje');
        zonaMensajes.empty().append(leyendaElemento.clone(true));
    };

    /**
     * Asocia los gestos para los elementos con la clase .marquesina
     */
    helpers.asociarGestosEnMarquesina = function () {


        /*
         // ALTERNATIVA 01 - HAMMER.JS
        var marquesinas = document.getElementsByClassName('marquesina');
        var i;
        for (i = 0; i < marquesinas.length; i++) {
            var marquesina = marquesinas[i];
            var mc = new Hammer(marquesina);
            mc.on("swipeleft", function () {
                srilog.log('swipe izquierda');
                SRIApp.Helpers._cambiarMarquesina('IZQ');
            });
            mc.on("swiperight", function () {
                srilog.log('swipe derecha');
                SRIApp.Helpers._cambiarMarquesina('DER');
            });
        }*/



        /*
        // ALTERNATIVA 02 - HAMMER.JS
        var marquesina = $(".marquesina");
        marquesina.hammer().off();

        marquesina.hammer().on("swipeleft", function () {
            srilog.log('swipe izquierda');
            SRIApp.Helpers._cambiarMarquesina('IZQ');
        });

        marquesina.hammer().on("swiperight", function () {
            srilog.log('swipe derecha');
            SRIApp.Helpers._cambiarMarquesina('DER');
        });
        */

        //SOLUCION OPERATIVA - Problemas en KitKat y WP8
        var marquesina = $(".marquesina");
        marquesina.on("swipeleft", function () {
            srilog.log('swipe izquierda');
            SRIApp.Helpers._cambiarMarquesina('IZQ');
        });
        marquesina.on("swiperight", function () {
            srilog.log('swipe derecha');
            SRIApp.Helpers._cambiarMarquesina('DER');
        });

    };

    helpers.procesarDatosGeograficos = function (data) {
        var resultados = data.results;
        var provincias = [];
        if (resultados && resultados.length > 0) {
            for (var i = 0; i < resultados.length; i++) { // iterar sobre los results
                var item = resultados[i].address_components;
                if (item && item.length)
                    for (var j = 0; j < item.length; j++) { // iterar sobre los address_components
                        var area = item[j].types;
                        if (area && area.length > 0) {
                            if ($.inArray('administrative_area_level_1', area) != -1) {
                                if ($.inArray(item[j].long_name, provincias)) {
                                    provincias.push(item[j].long_name);
                                }
                            }
                        }
                    }
            }
        }
        return provincias;
    };


    /**
     * Obtiene las agencias de una provincia seleccionada
     * @param provincia Nombre de la provincia
     * @param agencias Arreglo de agencias
     * @returns {Array} Arreglo de agencias de la provincia ordenadas alfabeticamente
     */
    helpers.obtenerAgenciasProvincia = function (provincia, agencias) {
        var agenciasCercanas = [];
        if (provincia && agencias) {
            var claveProvincia = provincia.toUpperCase();
            for (var i = 0; i < agencias.length; i++) {
                if (agencias[i].provincia == claveProvincia) {
                    agenciasCercanas.push(agencias[i]);
                }
            }
        }
        agenciasCercanas = _.sortBy(agenciasCercanas, 'nombre');
        return agenciasCercanas;
    };

    /**
     * Devuelve la agencia con el id especificado
     * @param id Identificador de la agencia a buscar
     * @param agencias Arreglo de agencias
     * @returns {*} Agencia con id especificado o undefined
     */
    helpers.obtenerAgenciaPorId = function (id, agencias) {
        return _.find(agencias, function (agencia) {
            return agencia.identificador == id;
        });
    };

    helpers.obtenerAgencias = function () {
        var agencias;
        var agenciasJson = window.localStorage.getItem("agencias");

        if (agenciasJson) {
            agencias = JSON.parse(agenciasJson);
        } else {
            agencias = helpers.inicializarAgencias();
        }

        return agencias;
    };

    helpers.inicializarAgencias = function () {
        //PRIMERA VEZ
        //setear data base en localstorage
        window.localStorage.setItem("agencias", JSON.stringify(datosBase.agencias));
        //setear fecha base en locastorage
        window.localStorage.setItem("fechaAgencias", datosBase.fechaAgencias);
        //setear agencias
        return datosBase.agencias;
    };

    helpers.compararProvincias = function(n, i) {
        return (n.provincia == SRIApp.Temporales.agenciaObtenerProvincias.provincia);
    };

    helpers.obtenerProvincias = function(agencias) {
        var todasAgencias = agencias; // TODO: Obtener de un servicio RESTful.

        if(!agencias){
            return [];
        }

        var provincias = [];
        SRIApp.Temporales.agenciaObtenerProvincias = undefined;
        // Recorrer la lista de todas las agencias
        for (var i = 0; i < todasAgencias.length; i++) {
            var agencia = todasAgencias[i];
            SRIApp.Temporales.agenciaObtenerProvincias = agencia;

            // Ver si existe la provincia, y si no, crearla.
            var provinciaObj;

            var arr = jQuery.grep(provincias, SRIApp.Helpers.compararProvincias);

            if (arr && arr.length > 0) {
                continue; //ya existe la provincia
            } else {
                provinciaObj = {
                    provincia: agencia.provincia,
                    provinciaMapa: agencia.provinciaMapa
                };
                provincias.push(provinciaObj);
            }

        }

        SRIApp.Temporales.agenciaObtenerProvincias = undefined;

        return provincias;

    };

    helpers.obtenerProvinciaDespliegue = function(provincias) {
        var p = [];
        for (var i = 0; i < provincias.length; i++) {
            p.push(provincias[i].provincia);
        }
        p.sort();
        return p;
    };

    helpers.cargarLibreriaGoogleMaps = function () {

        if (window.google && window.google.maps) {
            srilog.log('Esta cargado GoogleMaps');
        } else {
            srilog.log('Cargando GoogleMaps');
            var script = document.createElement("script");
            script.type = "text/javascript";
            script.src = "http://maps.googleapis.com/maps/api/js?libraries=geometry,drawing&sensor=false&callback=SRIApp.Helpers.inicializarLibreriaGoogleMaps";
            document.body.appendChild(script);
        }
    };

    helpers.inicializarLibreriaGoogleMaps = function () {
        console.log('Inicializando Google Maps');
        SRIApp.Agencias.ViewModel.googleMaps(true);
    };

    helpers.abrirInterfazDesarrollo = function () {
        $.mobile.changePage("detalleAgencia.html", {transition: "none"});
    };

    helpers.stringToBoolean = function (string) {
        switch (string.toLowerCase()) {
            case "true":
            case "yes":
            case "1":
                return true;
            case "false":
            case "no":
            case "0":
            case null:
                return false;
            default:
                return Boolean(string);
        }
    };

    helpers.completarConCeros = function (cadena, longitud) {
        if (!cadena) {
            return '';
        }
        cadena = String(cadena);
        var ceros = '';
        var numeroCeros = longitud - cadena.length;
        if (numeroCeros > 0) {
            for (var i = 0; i < numeroCeros; i++) {
                ceros = String(ceros) + String('0');
            }
            cadena = String(ceros) + String(cadena);
        }
        return cadena;
    };

    helpers.cancelarPeticionesAjax = function () {
        var peticiones = SRIApp.peticionesAjax;
        srilog.log('Peticiones: ' + peticiones.length);
        _.each(peticiones, function (element, index, list) {
            srilog.log('Cancelando Peticion AJAX');
            element.abort();
        });
        helpers.limpiarPeticionesAjax();
    };

    helpers.limpiarPeticionesAjax = function () {
        SRIApp.peticionesAjax = [];
    };

    helpers.agregarPeticionAjax = function (peticion) {
        SRIApp.peticionesAjax.push(peticion);
    };

    helpers.cargarLibreriaMobipick = function (callback) {
        if ($.fn.mobipick) {
            srilog.log('Mobipick ya esta en memoria');
            callback();
        }
        else {
            srilog.log('Agregando Mobipick');
            LazyLoad.js(['platform/xdate.js', 'platform/xdate.i18n.js', 'platform/mobipick.js'], callback);
        }
    };

    helpers.cargarConsultas = function () {

        var consultas =  datosBase.consultas;
        var consultasStorage = window.localStorage.getItem("estadoConsultas");
        var fechaEstado = window.localStorage.getItem("fechaEstado");
        var fechaEstadoArchivoBase = datosBase.fechaEstado;

        if(fechaEstado && consultasStorage){

            if(fechaEstado >= fechaEstadoArchivoBase){
                consultas = JSON.parse(consultasStorage);
            } else {
                //Reemplazar cache con consultas en archivo
                helpers.guardarConsultas(consultas, fechaEstadoArchivoBase);
            }
        } else {
            //PRIMERA VEZ
            srilog.log('Inicializo consultas primera vez');
            helpers.guardarConsultas(consultas, fechaEstadoArchivoBase);
        }

        return consultas;
    };

    helpers.guardarConsultas = function (datosConsultas, fechaEstado) {
        window.localStorage.setItem("estadoConsultas", JSON.stringify(datosConsultas));
        window.localStorage.setItem("fechaEstado", JSON.stringify(fechaEstado));
    };

    helpers.encontrarConsulta = function (consultas, data) {
        return _.find(consultas, function (cons) {
            return cons.id === data.idConsulta;
        });
    };

    helpers.actualizarConsultas = function (data, fechaEstado) {
        var consultas = helpers.cargarConsultas();

        for (var i = 0; i < data.length; i++) {
            var consulta = helpers.encontrarConsulta(consultas, data[i]);
            if(consulta){
                consulta.habilitada = data[i].habilitada;
                consulta.mensajeSecundario = data[i].mensajeSecundario;
            }

            /* CODIGO PARA DESHABILITAR CONSULTAS
             var id = "#".concat(consulta.id);
             if(consulta.habilitada) {
             $(id.concat("T")).attr("data-bind","click: function(data, event) { accederConsulta('".concat(id).concat("'); }"));
             $(id.concat("I")).attr("style",null);
             } else {
             $(id.concat("T")).attr("data-bind",null);
             $(id.concat("I")).attr("style","-webkit-filter: grayscale(1); -webkit-filter: grayscale(100%); -moz-filter: grayscale(100%); filter: gray; filter: grayscale(100%); filter: url(desaturate.svg#greyscale);");
             }*/
        }

        helpers.guardarConsultas(consultas, fechaEstado);
        return consultas;
    };

    helpers.navegarHacia = function (url, config) {
        if (!config) {
            config = SRIApp.Config.changePage;
        }
        $.mobile.changePage(url, config);
    };

    helpers.correoNoDisponible = function () {
        navigator.notification.alert('No existe una cuenta de correo electrónico configurada', SRIApp.Helpers.aceptarDialogo, SRIApp.Config.tituloAlert, SRIApp.Config.okAlert);
    };

    helpers.aceptarDialogo = function () {

    };


})(SRIApp.Helpers = {});