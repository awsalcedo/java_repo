SRIApp.Analytics = {};

SRIApp.Analytics.inicializar = function(){
    if(window.plugins && window.plugins.gaPlugin){
        SRIApp.Analytics.gaPlugin = window.plugins.gaPlugin;
    }
    if(SRIApp.Analytics.gaPlugin){
        SRIApp.Analytics.gaPlugin.init(SRIApp.Helpers.initGoogleAnalyticsExito, SRIApp.Helpers.initGoogleAnalyticsError, SRIApp.Config.analyticsTrackingId, SRIApp.Config.analyticsInterval);
    }
};

SRIApp.Analytics.trackEventExito = function(){
    srilog.log('Google Analytics trackEvent exitoso');
};

SRIApp.Analytics.trackEventError = function(){
    srilog.log('Error trackEvent Google Analytics');
};

SRIApp.Analytics.initExito = function(){
    srilog.log('Google Analytics iniciado con éxito');
    SRIApp.Analytics.inicializado = true;
};

SRIApp.Analytics.initError = function(){
    srilog.log('Error init Google Analytics');
    SRIApp.Analytics.inicializado = false;
};


SRIApp.Analytics.registrarEvento = function(categoria, accion, etiqueta, valor, exito, error){
    exito = exito || SRIApp.Analytics.trackEventExito;
    error = error || SRIApp.Analytics.trackEventError;
    if(SRIApp.Analytics.gaPlugin) {
        SRIApp.Analytics.gaPlugin.trackEvent(exito, error, categoria, accion, etiqueta, valor);
        /*1)  resultHandler - a function that will be called on success
         2)  errorHandler - a function that will be called on error.
         3)  category - This is the type of event you are sending such as "Button", "Menu", etc.
         4)  eventAction - This is the type of event you are sending such as "Click", "Select". etc.
         5)  eventLabel - A label that describes the event such as Button title or Menu Item name.
         6)  eventValue - An application defined integer value that can mean whatever you want it to mean*/
    }
};

SRIApp.Analytics.registrarPagina = function(pagina, exito, error){
    exito = exito || SRIApp.Analytics.trackEventExito;
    error = error || SRIApp.Analytics.trackEventError;
    if(SRIApp.Analytics.gaPlugin) {
        SRIApp.Analytics.gaPlugin.trackPage(exito, error, pagina);
    }
};