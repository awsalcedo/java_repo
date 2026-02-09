(function (modificadores) {

    modificadores.plataformas = function () {

        if (!window.device) {
            return;
        }
        var plataforma = window.device.platform;
        var version = window.device.version;
        var versionMayor;
        var versionMenor;
        var versionNumero;
        var patron = /^\d*.\d*/g;
        var res = patron.exec(version);
        if (res) {
            versionNumero = parseFloat(res);
            res = String(res);
            var arreglo = res.split('.');
            for (var i in arreglo) {
                if (i === 0) {
                    versionMayor = arreglo[i];
                } else if (i === 1) {
                    versionMenor = arreglo[i];
                }
            }
        }
        srilog.log("Plataforma: " + plataforma);
        srilog.log("Version: " + version);
        srilog.log("Res: " + res);

        //MODIFICACIONES PARA iOS
        if (plataforma == "iOS") {
            srilog.log("Ingreso a modificadores iOS");
        }
        //MODIFICACIONES PARA Android
        else if (plataforma == "Android") {
            srilog.log("Ingreso a modificadores Android");

            if (versionNumero < 4.1) {
                $.mobile.defaultPageTransition = 'none';
            }
        }
        //MODIFICACIONES PARA Windows Phone
        else if (plataforma.toUpperCase().indexOf('WIN') > -1) {
            srilog.log("Ingreso a modificadores Windows Phone");
        }
    };
})(SRIApp.Modificadores = {});
