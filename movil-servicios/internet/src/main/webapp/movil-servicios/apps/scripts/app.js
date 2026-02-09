var SRIApp = {
    // Propiedades
    inicializado: false,

    // Operaciones
    configurar: function () {

        // Configurar la plataforma.
        $.support.cors = true;
        $.mobile.allowCrossDomainPages = true;
        $.mobile.page.prototype.options.backBtnText = "Volver";
        $.mobile.page.prototype.options.backBtnTheme = "d";
        $.mobile.ignoreContentEnabled = true;
        $.ajaxSetup({timeout: 5000, cache: false});
        $.mobile.defaultPageTransition = 'slide';
        
        //Configurar Numeral
        numeral.language('es');


        /*Configuraciones Desarrollo*/

        var direccionServicios = window.localStorage.getItem("direccionServicios");
        var contextoApi = window.localStorage.getItem("contextoApi");
        var contextoCalculadora = window.localStorage.getItem("contextoCalculadora");
        var paramsCalculadora = window.localStorage.getItem("paramsCalculadora");
        var enablelog = window.localStorage.getItem("enablelog");
        var enablelogalert = window.localStorage.getItem("enablelogalert");

        if(direccionServicios){ SRIApp.Config.direccionServicios = direccionServicios; }
        if(contextoApi){ SRIApp.Config.contextoApi = contextoApi; }
        if(contextoCalculadora){ SRIApp.Config.contextoCalculadora = contextoCalculadora; }
        if(paramsCalculadora){ SRIApp.Config.paramsCalculadora = paramsCalculadora; }
        if(enablelog){ SRIApp.Config.enablelog = SRIApp.Helpers.stringToBoolean(enablelog); }
        if(enablelogalert){ SRIApp.Config.enablelogalert = SRIApp.Helpers.stringToBoolean(enablelogalert); }

        moment.lang('es');

        var calculadoraMenuPage = $('#calculadoraMenuPage');
        calculadoraMenuPage.on('pageinit', SRIApp.CalculadoraMenu.ViewModel.initConsultas);
        //calculadoraMenuPage.on('pageshow', SRIApp.CalculadoraMenu.ViewModel.showConsultas);
        //calculadoraMenuPage.on('pagehide', SRIApp.CalculadoraMenu.ViewModel.hideConsultas);

        SRIApp.peticionesAjax = [];

        $(document).on('pagehide','[data-role="page"]',function(){
            srilog.log('Se cerro la pagina '+this.id);
            SRIApp.Helpers.cancelarPeticionesAjax();
        });

        $(document).on('pagehide', '.paginaHija', function() {
            var element = $(this)[0];
            srilog.log('pagehide '+ element.id);
            $(element).find("*").each(function () {
                $(this).unbind();
            });

            ko.cleanNode(element);
            srilog.log('Se limpiaron los bindings');
        });

        // Configurar la ejecucion del evento de preparacion del entorno
        // cuando PhoneGap se haya inicializado.
        document.addEventListener('deviceready', SRIApp.terminarInicializacion, false);


    },
    terminarInicializacion: function () {
        // Indicar que la aplicacion se ha inicializado correctamente.

        SRIApp.inicializado = true;
        SRIApp.peticionesAjax = [];

        navigator.splashscreen.hide();

        //SRIApp.Analytics.inicializar();

        document.addEventListener("pause", SRIApp.appPausa, false);
        document.addEventListener("resume", SRIApp.appResume, false);

        FastClick.attach(document.body);

        //SRIApp.Analytics.registrarEvento("Aplicación", "Iniciada", "Éxito", 1);

        SRIApp.Modificadores.plataformas();


    },
    appPausa: function(){
        SRIApp.Consultas.ViewModel.hideConsultas();//TODO: Poner en eventos genericos
    },
    appResume: function(){
        SRIApp.Consultas.ViewModel.showConsultas();//TODO: Poner en eventos genericos
    },
    // Objetos
    Temporales: {},

    Servicios: {}
};