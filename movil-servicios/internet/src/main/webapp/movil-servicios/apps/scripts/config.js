
(function (config) {

    /////////////////////////////////////////////////
    // CONFIGURACIONES GENERALES                   //
    /////////////////////////////////////////////////

    //Direccion donde se encuentra alojada la API
    config.direccionServicios = "https://srienlinea.sri.gob.ec/";
    config.contextoApi = "movil-servicios/api/";
    config.sufijoMoneda = ' USD';
    config.formatoFecha = 'DD/MM/YYYY'; //TODO: Cambiar en los lugares que aplique
    //Alerts
    config.tituloAlert = "SRI Móvil";
    config.okAlert = "Aceptar";
    config.timeoutGenerico = 30000;
    //Calculadora
    config.contextoCalculadora = "movil-servicios/apps/calculadoraMenu.html";
    config.paramsCalculadora = 'location=no,closebuttoncaption=Volver';

    /////////////////////////////////
    //           TIMER            //
    /////////////////////////////////

    //Frecuencia con la que se ejecuta el timer en el telefono
    config.timerConsultas = 90000;
    //Frecuencia con la que se trae el estado del sistema para la disponibilidad 
    //tomar en cuenta que cada cada 5 min de frecuencia consume 10 MB al mes 
    //config.actualizarEstado = 180000;
    
    /////////////////////////////////
    //           BANNER            //
    /////////////////////////////////

    //Tamaño de timeout del banner
    config.bannerTimeout = 5000;
    
    /////////////////////////////////
    //          NOTICIAS           //
    /////////////////////////////////

    //Tamaño de cada pagina de noticias generales
    config.tamanoPaginaNoticias = 5;
    //Máximo de noticias generales a mostrar
    config.maximoNoticias = 30;
    //PeriodoValidez
    config.validezNoticiasDestacadas = 1800000;//3600000;
    config.validezNoticiasGenerales = 1800000;//3600000;
    //Timeouts
    config.noticiasGeneralesTimeout = 30000;
    config.noticiasDestacadasTimeout = 30000;
    config.noticiasGeneralesDetalleTimeout = 30000;
    
    /////////////////////////////////
    //           TWITTER           //
    /////////////////////////////////
    
    //Tamaño de cada pagina de tweets
    config.tamanoPaginaTweets = 5;
    //Máximo de noticias generales a mostrar
    config.maximoTweets = 30;
    //PeriodoValidez
    config.validezTwitter = 1800000;
    config.twitterTimeout = 30000;
    
    /////////////////////////////////
    //           YOUTUBE           //
    /////////////////////////////////
    
    //Tamaño de cada pagina de tweets
    config.tamanoPaginaVideos = 5;
    //Máximo de noticias generales a mostrar
    config.maximoVideos = 30;
    //PeriodoValidez
    config.validezYoutube = 3600000;
    config.youtubeTimeout = 30000;
    //Youtube API key
    config.youtubeApiKey = 'AIzaSyCrQN5axH-JUzFrrgUWr9F3o4nKqGj0a_U';
    //Playlist Id
    config.youtubePlaylistId = 'PLGEzfmIMgEMOZeRvbE3rIyfB-8DM-1Fpm';
    //Direccion Playlist
    config.direccionPlaylistYoutube = 'https://www.googleapis.com/youtube/v3/playlistItems?part=snippet&playlistId='+config.youtubePlaylistId+'&key='+config.youtubeApiKey+'&maxResults='+SRIApp.Config.tamanoPaginaVideos;
    //'https://gdata.youtube.com/feeds/api/playlists/PL4cccGPfNBKIgHkhfeH0KnwyKiZzmqU2j?alt=json'


    /////////////////////////////////
    //        Consultas            //
    /////////////////////////////////
    config.estadoTimeout = 2500;
    config.validezEstado = 180000;
    
    /////////////////////////////////
    //           Agencias          //
    /////////////////////////////////
    config.validezCoordenadas = 600000;
    config.agenciasGpsMaximumAge = 60000;
    config.agenciasGpsTimeout = 60000;
    config.agenciasGpsEnableHighAccuracy = true;
    config.agenciasEstadoTimeout = 5000;
    config.agenciasConsultaTimeout = 30000;
    config.numeroAgenciasMapa = 5;
    config.distanciaRadioMapa = 15000;
    config.urlGeocoding = 'http://maps.googleapis.com/maps/api/geocode/json?latlng=';
    config.urlGeocodingSufijo = '&sensor=false';


    /////////////////////////////////
    //       Matriculacion         //
    /////////////////////////////////
    config.matriculacionConsultaTimeout = 30000;

    /////////////////////////////////
    //     Estado Tributario       //
    /////////////////////////////////
    config.estadoTributarioConsultaTimeout = 30000;

    /////////////////////////////////
    //       Impuesto Renta        //
    /////////////////////////////////
    config.rentaConsultaNombreTimeout = 60000;
    config.rentaConsultaIdTimeout = 30000;
    config.rentaNumeroResultados = 30;
    
    /////////////////////////////////
    //            Deuda            //
    /////////////////////////////////
    config.deudaConsultaNombreTimeout = 60000;
    config.deudaConsultaIdTimeout = 30000;
    config.deudaNumeroResultados = 30;
    
    /////////////////////////////////
    //     Validez Documentos      //
    /////////////////////////////////
    config.validezConsultaTimeout = 30000;
    
    /////////////////////////////////
    //         Desarrollo          //
    /////////////////////////////////
    config.enablelog = false;
    config.enablelogalert = false;

    /////////////////////////////////
    //          Analytics          //
    /////////////////////////////////
    config.analyticsTrackingId = "UA-41643468-5";//"UA-51590003-1";
    config.analyticsInterval = 10;

    /////////////////////////////////
    //        Jquery Mobile        //
    /////////////////////////////////
    config.changePage = {};//{transition: "slide"};

    /////////////////////////////////
    //      Correo Electronico     //
    /////////////////////////////////
    //config.prefijoAsunto = 'SRI Móvil - ';
    config.correoDenunciaTributaria = 'DDCNacional@sri.gob.ec';
    config.correoDenunciaAdministrativa = 'DDCNacional@sri.gob.ec';
    config.correoQueja = 'DDCNacional@sri.gob.ec';
    config.correoSugerencia = 'DDCNacional@sri.gob.ec';
    config.correoFelicitacion = 'DDCNacional@sri.gob.ec';
    
    /////////////////////////////////
    //            Camara           //
    /////////////////////////////////
    //config.prefijoAsunto = 'SRI Móvil - ';
    config.calidadImagen = 40;//{transition: "slide"};

    /////////////////////////////////
    //          Mensajes           //
    /////////////////////////////////
    config.Mensajes = {};

    //Alerts
    config.Mensajes.tituloAlert = "SRI Móvil";
    config.Mensajes.okAlert = "Aceptar";


    //Prefijos y Sufijos
    config.Mensajes.sufijoMoneda = ' USD';
    config.Mensajes.sufijoVehiculoNoEncontrado = '. Si no hay resultados para la placa en la matrícula, llame al 1700 SRI SRI y solicite RAMV o CPN para realizar el pago.';
    config.Mensajes.prefijoAsunto = 'SRI Móvil - ';

    //Mensajes
    config.Mensajes.agradecimientoGenerico = 'Estimado contribuyente, gracias por su aporte.';

    //Error
    config.Mensajes.errorConsulta = 'No se pudo realizar la consulta';

})(SRIApp.Config = {});