(function (srilog) {

    srilog.log = function(mensaje) {
        if(SRIApp.Config.enablelog){
            console.log('[LOG] '+ mensaje);
            if(SRIApp.Config.enablelogalert){
                alert('[LOG] '+ mensaje);
            }
        }
    };

})(srilog = {});