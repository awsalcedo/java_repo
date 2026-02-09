var datosBase = {
    tiposIdentificacion: {
        natural: [
            {clave: 'RUC', valor: 'RUC', letra: 'R'},
            {clave: 'CED', valor: 'Cédula', letra: 'C'},
            {clave: 'PAS', valor: 'Pasaporte', letra: 'P'},
            {clave: 'NOM', valor: 'Apellidos y Nombres', letra: 'N'}
        ],
        juridico: [
            {clave: 'RUC', valor: 'RUC', letra: 'R'},
            {clave: 'RAZ', valor: 'Razón Social', letra: 'Z'}
        ]
    },
    tiposIdentificacionDeuda: {
        natural: [
            {clave: 'RUC', valor: 'RUC', letra: 'R'},
            {clave: 'CED', valor: 'Cédula', letra: 'C'},
            {clave: 'NOM', valor: 'Apellidos y Nombres', letra: 'N'}
        ],
        juridico: [
            {clave: 'RUC', valor: 'RUC', letra: 'R'},
            {clave: 'RAZ', valor: 'Razón Social', letra: 'Z'}
        ]
    },

    fechaAgencias: 1421211600000, //14-Ene-2015
    fechaEstado: 1421211600000,
    estadoConsultas: [
        {
            "idConsulta": "MV001",
            "habilitada": true,
            "mensajeSecundario": null
        },
        {
            "idConsulta": "ET001",
            "habilitada": true,
            "mensajeSecundario": null
        },
        {
            "idConsulta": "VD001",
            "habilitada": true,
            "mensajeSecundario": null
        },
        {
            "idConsulta": "IR001",
            "habilitada": true,
            "mensajeSecundario": null
        },
        {
            "idConsulta": "DF001",
            "habilitada": true,
            "mensajeSecundario": null
        },
        {
            "idConsulta": "TR001",
            "habilitada": true,
            "mensajeSecundario": null
        }
    ],
    consultas: [
        {id: "ET001", url: "estadoTributario.html", nombre: "Estado Tributario", posicion: 1, habilitada: true, objeto: 'SRIApp.EstadoTributario.ViewModel', "mensajeSecundario": null},
        {id: "VD001", url: "validezDocumentos.html", nombre: "Validez de Documentos", posicion: 2, habilitada: true, objeto: 'SRIApp.ValidezDocumentos.ViewModel', "mensajeSecundario": null},
        {id: "MV001", url: "matriculacionVehicular.html", nombre: "Valor de Matrícula", posicion: 3, habilitada: true, objeto: 'SRIApp.MatriculacionVehicular.ViewModel', "mensajeSecundario": null},
        {id: "IR001", url: "impuestoRenta.html", nombre: "Impuesto a la Renta Causado", posicion: 4, habilitada: true, objeto: 'SRIApp.ImpuestoRenta.ViewModel', "mensajeSecundario": null},
        {id: "DF001", url: "deudas.html", nombre: "Deudas", posicion: 5, habilitada: true, objeto: 'SRIApp.Deudas.ViewModel', "mensajeSecundario": null},
        {id: "TR001", url: "tramites.html", nombre: "Seguimiento de Trámites", posicion: 6, habilitada: true, objeto: 'SRIApp.Tramites.ViewModel', "mensajeSecundario": null}
    ],
    buzones: [
        {id: "SUG", nombre: "Sugerencia"},
        {id: "FEL", nombre: "Felicitación"},
        {id: "QUE", nombre: "Queja"},
    ],
    declaracionesCero: [
        {codigo: "F102A", nombre: "102A - Renta Naturales", pagina: "declaracionCero102A.html", objeto: "SRIApp.DeclaracionCero102A", icono: "images/estado_tributario.png"},
        {codigo: "F104AM", nombre: "104A - IVA Mensual", pagina: "declaracionCero104A.html", objeto: "SRIApp.DeclaracionCero104A", icono: "images/estado_tributario.png"},
        {codigo: "F104AS", nombre: "104A - IVA Semestral", pagina: "declaracionCero104A.html", objeto: "SRIApp.DeclaracionCero104A", icono: "images/estado_tributario.png"}
    ],
    provinciasCantones:[
    {
        "provincia":"AZUAY",
        "provinciaMapa":"AZUAY",
        "zona": 6,
        "correoBuzonDenuncia": "DDCZona6@sri.gob.ec",
        "cantones":[
            'CAMILO PONCE ENRIQUEZ',
            'CHORDELEG',
            'CUENCA',
            'EL PAN',
            'GIRON',
            'GUACHAPALA',
            'GUALACEO',
            'NABON',
            'OÑA',
            'PAUTE',
            'PUCARA',
            'SAN FERNANDO',
            'SANTA ISABEL',
            'SEVILLA DE ORO',
            'SIGSIG'
        ]
    },
        {
            "provincia":"BOLÍVAR",
            "provinciaMapa":"BOLÍVAR",
            "zona": 5,
            "correoBuzonDenuncia": "DDCZona5@sri.gob.ec",
            "cantones":[
                'CALUMA',
                'CHILLANES',
                'CHIMBO',
                'ECHEANDIA',
                'GUARANDA',
                'LAS NAVES',
                'SAN MIGUEL'
            ]
        },
        {
            "provincia":"CAÑAR",
            "provinciaMapa":"CAÑAR",
            "zona": 6,
            "correoBuzonDenuncia": "DDCZona6@sri.gob.ec",
            "cantones":[
                'AZOGUES',
                'BIBLIAN',
                'CAÑAR',
                'DELEG',
                'EL TAMBO',
                'LA TRONCAL',
                'SUSCAL'
            ]
        },
        {
            "provincia":"CARCHI",
            "provinciaMapa":"CARCHI",
            "zona": 1,
            "correoBuzonDenuncia": "DDCZona1@sri.gob.ec",
            "cantones":[
                'BOLIVAR',
                'ESPEJO',
                'MIRA',
                'MONTUFAR',
                'SAN PEDRO DE HUACA',
                'TULCAN'
            ]
        },
        {
            "provincia":"CHIMBORAZO",
            "provinciaMapa":"CHIMBORAZO",
            "zona": 3,
            "correoBuzonDenuncia": "DDCChimborazo@sri.gob.ec",
            "cantones":[
                'ALAUSI',
                'CHAMBO',
                'CHUNCHI',
                'COLTA',
                'CUMANDA',
                'GUAMOTE',
                'GUANO',
                'PALLATANGA',
                'PENIPE',
                'RIOBAMBA'
            ]
        },
        {
            "provincia":"COTOPAXI",
            "provinciaMapa":"COTOPAXI",
            "zona": 3,
            "correoBuzonDenuncia": "DDCZona3@sri.gob.ec",
            "cantones":[
                'LA MANA',
                'LATACUNGA',
                'PANGUA',
                'PUJILI',
                'SALCEDO',
                'SAQUISILI',
                'SIGCHOS'
            ]
        },
        {
            "provincia":"EL ORO",
            "provinciaMapa":"EL ORO",
            "zona": 7,
            "correoBuzonDenuncia": "DDCElOro@sri.gob.ec",
            "cantones":[
                'ARENILLAS',
                'ATAHUALPA',
                'BALSAS',
                'CHILLA',
                'EL GUABO',
                'HUAQUILLAS',
                'LAS LAJAS',
                'MACHALA',
                'MARCABELI',
                'PASAJE',
                'PIÑAS',
                'PORTOVELO',
                'SANTA ROSA',
                'ZARUMA'
            ]
        },
        {
            "provincia":"ESMERALDAS",
            "provinciaMapa":"ESMERALDAS",
            "zona": 1,
            "correoBuzonDenuncia": "DDCZona1@sri.gob.ec",
            "cantones":[
                'ATACAMES',
                'ELOY ALFARO',
                'ESMERALDAS',
                'MUISNE',
                'QUININDE',
                'RIO VERDE',
                'SAN LORENZO'
            ]
        },
        {
            "provincia":"GALÁPAGOS",
            "provinciaMapa":"ISLAS GALÁPAGOS",
            "zona": 5,
            "correoBuzonDenuncia": "DDCZona5@sri.gob.ec",
            "cantones":[
                'ISABELA',
                'SAN CRISTOBAL',
                'SANTA CRUZ'
            ]
        },
        {
            "provincia":"GUAYAS",
            "provinciaMapa":"GUAYAS",
            "zona": 8,
            "correoBuzonDenuncia": "DDCZona8@sri.gob.ec",
            "cantones":[
                'ALFREDO BAQUERIZO MORENO',
                'BALAO',
                'BALZAR',
                'COLIMES',
                'CORONEL MARCELINO MARIDUEÑA',
                'DAULE',
                'DURAN',
                'EL EMPALME',
                'EL TRIUNFO',
                'GENERAL ANTONIO ELIZALDE',
                'GUAYAQUIL',
                'ISIDRO AYORA',
                'LOMAS DE SARGENTILLO',
                'MILAGRO',
                'NARANJAL',
                'NARANJITO',
                'NOBOL (VICENTE PIEDRAHITA)',
                'PALESTINA',
                'PEDRO CARBO',
                'PLAYAS (GENERAL VILLAMIL)',
                'SALITRE',
                'SAMBORONDON',
                'SAN JACINTO DE YAGUACHI',
                'SANTA LUCIA',
                'SIMON BOLIVAR'
            ]
        },
        {
            "provincia": "IMBABURA",
            "provinciaMapa": "IMBABURA",
            "zona": 1,
            "correoBuzonDenuncia": "DDCZona1@sri.gob.ec",
            "cantones": [
                'ANTONIO ANTE',
                'COTACACHI',
                'IBARRA',
                'OTAVALO',
                'PIMAMPIRO',
                'SAN MIGUEL DE URCUQUI'
            ]
        },
        {
            "provincia":"LOJA",
            "provinciaMapa":"LOJA",
            "zona": 7,
            "correoBuzonDenuncia": "DDCZona7@sri.gob.ec",
            "cantones":[
                'CALVAS',
                'CATAMAYO',
                'CELICA',
                'CHAHUARPAMBA',
                'ESPINDOLA',
                'GONZANAMA',
                'LOJA',
                'MACARA',
                'OLMEDO',
                'PALTAS',
                'PINDAL',
                'PUYANGO',
                'QUILANGA',
                'SARAGURO',
                'SOZORANGA',
                'ZAPOTILLO'
            ]
        },
        {
            "provincia":"LOS RIOS",
            "provinciaMapa":"LOS RÍOS",
            "zona": 5,
            "correoBuzonDenuncia": "DDCZona5@sri.gob.ec",
            "cantones":[
                'BABA',
                'BABAHOYO',
                'BUENA FE',
                'MOCACHE',
                'MONTALVO',
                'PALENQUE',
                'PUEBLO VIEJO',
                'QUEVEDO',
                'QUINSALOMA',
                'URDANETA',
                'VALENCIA',
                'VENTANAS',
                'VINCES'
            ]
        },
        {
            "provincia":"MANABÍ",
            "provinciaMapa":"MANABÍ",
            "zona": 4,
            "correoBuzonDenuncia": "DDCZona4@sri.gob.ec",
            "cantones":[
                '24 DE MAYO',
                'BOLIVAR',
                'CHONE',
                'EL CARMEN',
                'FLAVIO ALFARO',
                'JAMA',
                'JARAMIJO',
                'JIPIJAPA',
                'JUNIN',
                'MANTA',
                'MONTECRISTI',
                'OLMEDO',
                'PAJAN',
                'PEDERNALES',
                'PICHINCHA',
                'PORTOVIEJO',
                'PUERTO LOPEZ',
                'ROCAFUERTE',
                'SAN VICENTE',
                'SANTA ANA',
                'SUCRE',
                'TOSAGUA'
            ]
        },
        {
            "provincia":"MORONA SANTIAGO",
            "provinciaMapa":"MORONA-SANTIAGO",
            "zona": 6,
            "correoBuzonDenuncia": "DDCZona6@sri.gob.ec",
            "cantones":[
                'GUALAQUIZA',
                'HUAMBOYA',
                'LIMON - INDANZA',
                'LOGROÑO',
                'MORONA',
                'PABLO SEXTO',
                'PALORA',
                'SAN JUAN BOSCO',
                'SANTIAGO',
                'SUCUA',
                'TAISHA',
                'TIWINTZA'
            ]
        },
        {
            "provincia":"NAPO",
            "provinciaMapa":"NAPO",
            "zona": 2,
            "correoBuzonDenuncia": "DDCZona2@sri.gob.ec",
            "cantones":[
                'ARCHIDONA',
                'CARLOS JULIO AROSEMENA TOLA',
                'EL CHACO',
                'QUIJOS',
                'TENA'
            ]
        },
        {
            "provincia":"ORELLANA",
            "provinciaMapa":"ORELLANA",
            "zona": 2,
            "correoBuzonDenuncia": "DDCZona2@sri.gob.ec",
            "cantones":[
                'AGUARICO',
                'FRANCISCO DE ORELLANA',
                'LA JOYA DE LOS SACHAS',
                'LORETO'
            ]
        },
        {
            "provincia":"PASTAZA",
            "provinciaMapa":"PASTAZA",
            "zona": 3,
            "correoBuzonDenuncia": "DDCZona3@sri.gob.ec",
            "cantones":[
                'ARAJUNO',
                'MERA',
                'PASTAZA',
                'SANTA CLARA'
            ]
        },
        {
            "provincia":"PICHINCHA",
            "provinciaMapa":"PICHINCHA",
            "zona": 9,
            "correoBuzonDenuncia": "DDCZona9@sri.gob.ec",
            "cantones":[
                'CAYAMBE',
                'MEJIA',
                'PEDRO MONCAYO',
                'PEDRO VICENTE MALDONADO',
                'PUERTO QUITO',
                'QUITO',
                'RUMIÑAHUI',
                'SAN MIGUEL DE LOS BANCOS'
            ]
        },
        {
            "provincia":"SANTA ELENA",
            "provinciaMapa":"SANTA ELENA",
            "zona": 5,
            "correoBuzonDenuncia": "DDCZona5@sri.gob.ec",
            "cantones":[
                'LA LIBERTAD',
                'SALINAS',
                'SANTA ELENA'
            ]
        },
        {
            "provincia":"SANTO DOMINGO DE LOS TSÁCHILAS",
            "provinciaMapa":"SANTO DOMINGO DE LOS TSÁCHILAS",
            "zona": 4,
            "correoBuzonDenuncia": "DDCZona4@sri.gob.ec",
            "cantones":[
                'LA CONCORDIA',
                'SANTO DOMINGO'
            ]
        },
        {
            "provincia":"SUCUMBÍOS",
            "provinciaMapa":"SUCUMBÍOS",
            "zona": 1,
            "correoBuzonDenuncia": "DDCZona1@sri.gob.ec",
            "cantones":[
                'CASCALES',
                'CUYABENO',
                'GONZALO PIZARRO',
                'LAGO AGRIO',
                'PUTUMAYO',
                'SHUSHUFINDI',
                'SUCUMBIOS'
            ]
        },
        {
            "provincia":"TUNGURAHUA",
            "provinciaMapa":"TUNGURAHUA",
            "zona": 3,
            "correoBuzonDenuncia": "DDCZona3@sri.gob.ec",
            "cantones":[
                'AMBATO',
                'BAÑOS DE AGUA SANTA',
                'CEVALLOS',
                'MOCHA',
                'PATATE',
                'QUERO',
                'SAN PEDRO DE PELILEO',
                'SANTIAGO DE PILLARO',
                'TISALEO'
            ]
        },
        {
            "provincia":"ZAMORA CHINCHIPE",
            "provinciaMapa":"ZAMORA-CHINCHIPE",
            "zona": 7,
            "correoBuzonDenuncia": "DDCZona7@sri.gob.ec",
            "cantones":[
                'CENTINELA DEL CONDOR',
                'CHINCHIPE',
                'EL PANGUI',
                'NANGARITZA',
                'PALANDA',
                'PAQUISHA',
                'YACUAMBI',
                'YANTZAZA',
                'ZAMORA'
            ]
        }
    ],
    agencias: [ //14-Ene-2015
        {
            "identificador": "207",
            "nombre": "VENTANILLA UNICA GUALACEO",
            "provincia": "AZUAY",
            "canton": "GUALACEO",
            "direccion": " AV. 3 DE NOVIEMBRE Y MANUEL ANTONIO REYES ESQUINA - COD. POSTAL 010403",
            "telefonos": "1700 774 774",
            "latitudMapa": -2.889948,
            "longitudMapa": -78.77995,
            "provinciaMapa": "AZUAY"
        },
        {
            "identificador": "23",
            "nombre": "AGENCIA CUENCA ",
            "provincia": "AZUAY",
            "canton": "CUENCA",
            "direccion": "AV. REMIGIO CRESPO TORAL 5-28 Y LORENZO PIEDRA - COD. POSTAL 010201",
            "telefonos": "(07)2887777",
            "latitudMapa": -2.902442,
            "longitudMapa": -79.014359,
            "provinciaMapa": "AZUAY"
        },
        {
            "identificador": "14753",
            "nombre": "AGENCIA GUARANDA",
            "provincia": "BOLÍVAR",
            "canton": "GUARANDA",
            "direccion": "GARCÍA MORENO Y 7 DE MAYO - COD. POSTAL 020104",
            "telefonos": "(03)2981747 (03)2980195",
            "latitudMapa": -1.591944,
            "longitudMapa": -79.001389,
            "provinciaMapa": "BOLÍVAR"
        },
        {
            "identificador": "14762",
            "nombre": "AGENCIA TULCÁN",
            "provincia": "CARCHI",
            "canton": "TULCÁN",
            "direccion": "AV. CORAL S/N ENTRE PANAMÁ Y VENEZUELA (FRENTE AL PARQUE AYORA) - COD. POSTAL 150104 ",
            "telefonos": "(06)2980307 (06)2983758",
            "latitudMapa": -0.8116359,
            "longitudMapa": -77.713393,
            "provinciaMapa": "CARCHI"
        },
        {
            "identificador": "231",
            "nombre": "AGENCIA LA TRONCAL",
            "provincia": "CAÑAR",
            "canton": "LA TRONCAL",
            "direccion": "AV. ALFONSO ANDRADE 837 Y HOMERO MONTERO - COD. POSTAL 030302",
            "telefonos": "(07)2423472 (07)2423473",
            "latitudMapa": -2.420156,
            "longitudMapa": -79.341871,
            "provinciaMapa": "CAÑAR"
        },
        {
            "identificador": "5100",
            "nombre": "AGENCIA AZOGUES",
            "provincia": "CAÑAR",
            "canton": "AZOGUES",
            "direccion": "BARTOLOME SERRANO 7-14 ENTRE BENIGNO MALO Y JULIO MARÍA MATOVELLE - COD. POSTAL 030102",
            "telefonos": "(07)2240124 (07)2240147",
            "latitudMapa": -2.737847,
            "longitudMapa": -78.847343,
            "provinciaMapa": "CAÑAR"
        },
        {
            "identificador": "15652",
            "nombre": "VENTANILLA UNICA CAÑAR",
            "provincia": "CAÑAR",
            "canton": "AZOGUES",
            "direccion": "SUCRE Y 5 DE JUNIO",
            "telefonos": "072236955",
            "latitudMapa": 0,
            "longitudMapa": 0,
            "provinciaMapa": "CAÑAR"
        },
        {
            "identificador": "39",
            "nombre": "AGENCIA RIOBAMBA",
            "provincia": "CHIMBORAZO",
            "canton": "RIOBAMBA",
            "direccion": "PRIMERA CONSTITUYENTE Y EUGENIO ESPEJO - COD. POSTAL 060103",
            "telefonos": "(03)2942429 (03)2942430",
            "latitudMapa": -1.672751,
            "longitudMapa": -78.648822,
            "provinciaMapa": "CHIMBORAZO"
        },
        {
            "identificador": "15500",
            "nombre": "AGENCIA RIOBAMBA NORTE ",
            "provincia": "CHIMBORAZO",
            "canton": "RIOBAMBA",
            "direccion": "AVENIDA DANIEL LEÓN BORJA Y PASAJE LUIS ALBERTO COSTALES EN EL INTERIOR DEL CENTRO DE ARTE Y CULTURA DEL I. MUNICIPIO DE RIOBAMBA - COD. POSTAL 060103",
            "telefonos": "(03)2968582 (03)2967650 (03)2963560",
            "latitudMapa": -1.666878,
            "longitudMapa": -78.658046,
            "provinciaMapa": "CHIMBORAZO"
        },
        {
            "identificador": "15653",
            "nombre": "VENTANILLA UNICA ALAUSI",
            "provincia": "CHIMBORAZO",
            "canton": "ALAUSÍ",
            "direccion": "AVDA. 5 DE JUNIO Y RICAURTE ESQUINA (GADM ALAUSI)- COD. POSTAL 060201",
            "telefonos": "032931-440 Ext 100",
            "latitudMapa": -2.201814,
            "longitudMapa": -78.847306,
            "provinciaMapa": "CHIMBORAZO"
        },
        {
            "identificador": "16",
            "nombre": "AGENCIA LATACUNGA ",
            "provincia": "COTOPAXI",
            "canton": "LATACUNGA",
            "direccion": "SÁNCHEZ DE ORELLANA 1568 Y PADRE SALCEDO - COD. POSTAL 050101",
            "telefonos": "(03)2810170",
            "latitudMapa": -0.933148,
            "longitudMapa": -78.614709,
            "provinciaMapa": "COTOPAXI"
        },
        {
            "identificador": "15200",
            "nombre": "AGENCIA LA MANÁ",
            "provincia": "COTOPAXI",
            "canton": "LA MANÁ",
            "direccion": "AV. 19 DE MAYO S/N Y LOS ÁLAMOS - COD. POSTAL 050202",
            "telefonos": "(03)2696334",
            "latitudMapa": -0.933362,
            "longitudMapa": -79.216651,
            "provinciaMapa": "COTOPAXI"
        },
        {
            "identificador": "26",
            "nombre": "AGENCIA SANTA ROSA",
            "provincia": "EL ORO",
            "canton": "SANTA ROSA",
            "direccion": "AVENIDA VEGA DÁVILA Y SUCRE - COD. POSTAL 070603",
            "telefonos": "(07)2944072",
            "latitudMapa": -3.4522222,
            "longitudMapa": -79.9616667,
            "provinciaMapa": "EL ORO"
        },
        {
            "identificador": "256",
            "nombre": "AGENCIA PIÑAS",
            "provincia": "EL ORO",
            "canton": "PIÑAS",
            "direccion": " AV. INDEPENDENCIA 3204 Y QUITO - COD. POSTAL 070402",
            "telefonos": "(07)2976821",
            "latitudMapa": -3.67924,
            "longitudMapa": -79.68504,
            "provinciaMapa": "EL ORO"
        },
        {
            "identificador": "19",
            "nombre": "AGENCIA MACHALA ",
            "provincia": "EL ORO",
            "canton": "MACHALA",
            "direccion": "AV. 25 DE JUNIO KM 1 1/2 VÍA A PASAJE - COD. POSTAL 070209",
            "telefonos": "(07)2985370",
            "latitudMapa": -3.27398,
            "longitudMapa": -79.94,
            "provinciaMapa": "EL ORO"
        },
        {
            "identificador": "252",
            "nombre": "VENTANILLA ÚNICA MUNICIPIO DE HUAQUILLAS",
            "provincia": "EL ORO",
            "canton": "HUAQUILLAS",
            "direccion": " AV. REPÚBLICA Y SUCRE - COD. POSTAL 070502",
            "telefonos": "(07)2511673",
            "latitudMapa": -3.480031,
            "longitudMapa": -80.239864,
            "provinciaMapa": "EL ORO"
        },
        {
            "identificador": "300",
            "nombre": "VENTANILLA ÚNICA QUININDÉ",
            "provincia": "ESMERALDAS",
            "canton": "QUININDÉ",
            "direccion": " AVENIDA 3 DE JULIO Y JIMMY ANCHICO - COD. POSTAL 130505",
            "telefonos": "1700 774 774",
            "latitudMapa": -0.333333,
            "longitudMapa": -79.466667,
            "provinciaMapa": "ESMERALDAS"
        },
        {
            "identificador": "14758",
            "nombre": "AGENCIA ESMERALDAS",
            "provincia": "ESMERALDAS",
            "canton": "ESMERALDAS",
            "direccion": "CALLE MEJÍA ENTRE OLMEDO Y SUCRE - COD. POSTAL 080104",
            "telefonos": "(06)2456075 (06)2453010",
            "latitudMapa": -0.959167,
            "longitudMapa": -79.653889,
            "provinciaMapa": "ESMERALDAS"
        },
        {
            "identificador": "259",
            "nombre": "VENTANILLA ÚNICA ATACAMES",
            "provincia": "ESMERALDAS",
            "canton": "ATACAMES",
            "direccion": "AV. LAS ACACIAS Y ROBERTO LUIS CERVANTES CAMARA DE TURISMO ATACAMES - COD. POSTAL 130804",
            "telefonos": "1700 774 774",
            "latitudMapa": -0.868402,
            "longitudMapa": -79.85271,
            "provinciaMapa": "ESMERALDAS"
        },
        {
            "identificador": "14760",
            "nombre": "AGENCIA PUERTO AYORA",
            "provincia": "GALÁPAGOS",
            "canton": "SANTA CRUZ",
            "direccion": "PUERTO AYORA - AVENIDA BALTRA Y SAN CRISTOBAL - COD. POSTAL 200101",
            "telefonos": "(05) 2526968 (05) 2527516",
            "latitudMapa": -0.742919,
            "longitudMapa": -90.31597,
            "provinciaMapa": "ISLAS GALÁPAGOS"
        },
        {
            "identificador": "14851",
            "nombre": "AGENCIA SAN CRISTOBAL",
            "provincia": "GALÁPAGOS",
            "canton": "SAN CRISTÓBAL",
            "direccion": "ALSACIO NORTHIA Y MANUEL J. COBOS, JUNTO A LA IGLESIA LA INMACULADA - COD. POSTAL 200102",
            "telefonos": "(05) 2520128 (05) 2520011",
            "latitudMapa": -0.903642,
            "longitudMapa": -89.611359,
            "provinciaMapa": "ISLAS GALÁPAGOS"
        },
        {
            "identificador": "284",
            "nombre": "VENTANILLA ÚNICA PLAYAS",
            "provincia": "GUAYAS",
            "canton": "PLAYAS (GENERAL VILLAMIL)",
            "direccion": " AV. 15 DE AGOSTO FRENTE A LA PLAZA CÍVICA (MUNICIPIO DE PLAYAS) - COD. POSTAL 092203",
            "telefonos": "1700 774 774",
            "latitudMapa": -2.635521,
            "longitudMapa": -80.391276,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "14759",
            "nombre": "AGENCIA MILAGRO",
            "provincia": "GUAYAS",
            "canton": "MILAGRO",
            "direccion": "JUAN MONTALVO Y BOLÍVAR - COD. POSTAL 091706",
            "telefonos": "(04)2975550-6197-6190 Ext 6626",
            "latitudMapa": -2.128337,
            "longitudMapa": -79.594579,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "10",
            "nombre": "AGENCIA PARQUE CALIFORNIA",
            "provincia": "GUAYAS",
            "canton": "GUAYAQUIL",
            "direccion": "KM. DOCE Y MEDIO VÍA A DAULE - PARQUE CALIFORNIA LOCAL 10-A - COD. POSTAL 090709",
            "telefonos": "(04)2685150 ext. 6201",
            "latitudMapa": -2.095175,
            "longitudMapa": -79.935837,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "43",
            "nombre": "AGENCIA CENTRO",
            "provincia": "GUAYAS",
            "canton": "GUAYAQUIL",
            "direccion": "9 DE OCTUBRE Y PICHINCHA - COD. POSTAL 090313",
            "telefonos": "(04)2569302 (04)2569105 (04)2569530",
            "latitudMapa": -2.192074,
            "longitudMapa": -79.880605,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "9",
            "nombre": "AGENCIA WTC ",
            "provincia": "GUAYAS",
            "canton": "GUAYAQUIL",
            "direccion": "AV. FRANCISCO DE ORELLANA Y JUSTINO CORNEJO (WTC.) - COD. POSTAL 090512",
            "telefonos": "(04)2685150",
            "latitudMapa": -216.287,
            "longitudMapa": -79.898114,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "34",
            "nombre": "AGENCIA CENTENARIO",
            "provincia": "GUAYAS",
            "canton": "GUAYAQUIL",
            "direccion": "ROSA BORJA DE ICAZA Y CHAMBERS (ESQUINA) - COD. POSTAL 090101",
            "telefonos": "(04)2440471-476(04)2440573 ext.6301",
            "latitudMapa": -2.216961,
            "longitudMapa": -79.888765,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "15651",
            "nombre": "AGENCIA GARZOTA",
            "provincia": "GUAYAS",
            "canton": "GUAYAQUIL",
            "direccion": "AV. GUILLERMO PAREJA ROLANDO, CC GARZOCENTRO 2000, BLOQUE 8 - LOCALES 801 - 806 - COD. POSTAL 090513",
            "telefonos": "(04) 2626918 Ext 6615",
            "latitudMapa": -2.144151,
            "longitudMapa": -79.892299,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "273",
            "nombre": "VENTANILLA ÚNICA MUNICIPIO DE DURÁN",
            "provincia": "GUAYAS",
            "canton": "DURÁN",
            "direccion": "CIUDADELA ABEL GILBERT III, BLOQUE C31 C32 - COD. POSTAL 092409",
            "telefonos": "(04)2552506 ext 206",
            "latitudMapa": -2.177542,
            "longitudMapa": -79.854341,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "272",
            "nombre": "VENTANILLA ÚNICA DE DAULE",
            "provincia": "GUAYAS",
            "canton": "DAULE",
            "direccion": "PADRE AGUIRRE Y SUCRE ESQUINA, JUNTO A LA BIBLIOTECA VIRTUAL, MUNICIPIO DE DAULE - COD. POSTAL 010104",
            "telefonos": "(04) 2798971",
            "latitudMapa": -1.864589,
            "longitudMapa": -79.982003,
            "provinciaMapa": "GUAYAS"
        },
        {
            "identificador": "292",
            "nombre": "VENTANILLA ÚNICA MUNICIPIO DE OTAVALO",
            "provincia": "IMBABURA",
            "canton": "OTAVALO",
            "direccion": "BOLÍVAR Y GARCÍA MORENO - COD. POSTAL 150201",
            "telefonos": "(06)2923223",
            "latitudMapa": -0.352035,
            "longitudMapa": -78.12903,
            "provinciaMapa": "IMBABURA"
        },
        {
            "identificador": "25",
            "nombre": "AGENCIA IBARRA",
            "provincia": "IMBABURA",
            "canton": "IBARRA",
            "direccion": "FLORES 6-59 ENTRE BOLÍVAR Y SUCRE - COD. POSTAL 150201",
            "telefonos": "(06)2955031 (06)2957045",
            "latitudMapa": -0.351131,
            "longitudMapa": -78.119231,
            "provinciaMapa": "IMBABURA"
        },
        {
            "identificador": "20",
            "nombre": "AGENCIA LOJA",
            "provincia": "LOJA",
            "canton": "LOJA",
            "direccion": "BERNARDO VALDIVIESO 8-54 ENTRE ROCAFUERTE Y 10 DE AGOSTO - COD. POSTAL 110102",
            "telefonos": "(07)2571012",
            "latitudMapa": -3.997413,
            "longitudMapa": -79.20118,
            "provinciaMapa": "LOJA"
        },
        {
            "identificador": "106",
            "nombre": "VENTANILLA ÚNICA CARIAMANGA",
            "provincia": "LOJA",
            "canton": "CALVAS",
            "direccion": "BERNARDO VALDIVIESO ENTRE BOLÍVAR Y DANIEL OJEDA NO. 02-20 - COD. POSTAL 110602",
            "telefonos": "1700 774 774",
            "latitudMapa": -4.329915,
            "longitudMapa": -79.556469,
            "provinciaMapa": "LOJA"
        },
        {
            "identificador": "42",
            "nombre": "AGENCIA QUEVEDO ",
            "provincia": "LOS RIOS",
            "canton": "QUEVEDO",
            "direccion": "CALLE BOLÍVAR Y CUARTA ESQ. (DIAGONAL AL BANCO DE MACHALA) - COD. POSTAL 120307",
            "telefonos": "(05)2750246 EXT 6751",
            "latitudMapa": -1.023557,
            "longitudMapa": -79.46578,
            "provinciaMapa": "LOS RÍOS"
        },
        {
            "identificador": "15550",
            "nombre": "VENTANILLA ÚNICA MUNICIPIO DE QUEVEDO",
            "provincia": "LOS RIOS",
            "canton": "QUEVEDO",
            "direccion": "CIUDADELA MUNICIPAL - AV. EDMUNDO WARD, MUNICIPIO DE QUEVEDO - COP. POSTAL 120310",
            "telefonos": "(05) 2797113",
            "latitudMapa": -1.010711,
            "longitudMapa": -79.464326,
            "provinciaMapa": "LOS RÍOS"
        },
        {
            "identificador": "8",
            "nombre": "AGENCIA BABAHOYO",
            "provincia": "LOS RIOS",
            "canton": "BABAHOYO",
            "direccion": "AV. ENRIQUE PONCE LUQUE 101 Y BY PASS - COD. POSTAL 120104",
            "telefonos": "(05)2730038(05)2731508-512 EXT 6503",
            "latitudMapa": -1.808147,
            "longitudMapa": -79.543521,
            "provinciaMapa": "LOS RÍOS"
        },
        {
            "identificador": "14800",
            "nombre": "AGENCIA BAHÍA",
            "provincia": "MANABÍ",
            "canton": "SUCRE",
            "direccion": "AV. MALECÓN ALBERTO F. SANTOS Y ANTE, (ESQUINA) - COD. POSTAL 131101",
            "telefonos": "(05)2692101 (05)2692102",
            "latitudMapa": -0.599098,
            "longitudMapa": -80.422664,
            "provinciaMapa": "MANABÍ"
        },
        {
            "identificador": "15400",
            "nombre": "AGENCIA PORTOVIEJO SERVICIOS TRIBUTARIOS",
            "provincia": "MANABÍ",
            "canton": "PORTOVIEJO",
            "direccion": "AVENIDA AMÉRICA ENTRE AVENIDA REALES TAMARINDOS Y CALLE TENIS CLUB - COD. POSTAL 130103",
            "telefonos": "(05)2633488 (05)2639559",
            "latitudMapa": -1.052394,
            "longitudMapa": -80.458188,
            "provinciaMapa": "MANABÍ"
        },
        {
            "identificador": "142",
            "nombre": "VENTANILLA ÚNICA PERDERNALES",
            "provincia": "MANABÍ",
            "canton": "PEDERNALES",
            "direccion": "CALLE ELOY ALFARO Y LÓPEZ CASTILLO, ANTIGUA OFICINA DEL DEPARTAMENTO DE TURISMO - COD. POSTAL 131003",
            "telefonos": "(05)2680410 (02)2681433 ",
            "latitudMapa": 0.071754,
            "longitudMapa": -80.054137,
            "provinciaMapa": "MANABÍ"
        },
        {
            "identificador": "1",
            "nombre": "AGENCIA MANTA",
            "provincia": "MANABÍ",
            "canton": "MANTA",
            "direccion": "AVENIDA 5, ENTRE CALLES 10 Y 11 - COD. POSTAL 130201",
            "telefonos": "(05)2621642 (05)2621644",
            "latitudMapa": -0.947721,
            "longitudMapa": -80.722733,
            "provinciaMapa": "MANABÍ"
        },
        {
            "identificador": "47",
            "nombre": "AGENCIA JIPIJAPA",
            "provincia": "MANABÍ",
            "canton": "JIPIJAPA",
            "direccion": "SANTISTEVAN 031 Y ROCAFUERTE - COD. POSTAL 130303 ",
            "telefonos": "(05)2602414 (05)2602417 (05)2602414",
            "latitudMapa": -1.350592,
            "longitudMapa": -80.578485,
            "provinciaMapa": "MANABÍ"
        },
        {
            "identificador": "134",
            "nombre": "VENTANILLA ÚNICA EL CARMEN",
            "provincia": "MANABÍ",
            "canton": "EL CARMEN",
            "direccion": "CALLE 4 DE DICIEMBRE ENTRE SALUSTIO GILER Y ELOY ALFARO (FRENTE A CRÉDITOS ROMARIO) - COD. POSTAL 130503",
            "telefonos": "(05)2660347",
            "latitudMapa": -0.269336,
            "longitudMapa": -79.464984,
            "provinciaMapa": "MANABÍ"
        },
        {
            "identificador": "14757",
            "nombre": "AGENCIA CHONE",
            "provincia": "MANABÍ",
            "canton": "CHONE",
            "direccion": "CALLE 7 DE AGOSTO Y COLÓN (ESQUINA). - COD. POSTAL 130701",
            "telefonos": "(05)2699740 (05)2699741",
            "latitudMapa": -0.699546,
            "longitudMapa": -80.092932,
            "provinciaMapa": "MANABÍ"
        },
        {
            "identificador": "14700",
            "nombre": "AGENCIA MACAS ",
            "provincia": "MORONA SANTIAGO",
            "canton": "MACAS",
            "direccion": "AV. 24 DE MAYO Y GABINO RIVADENEIRA, ESQUINA - COD. POSTAL 140101",
            "telefonos": "(07)2700138 (07)2701559",
            "latitudMapa": -2.30687,
            "longitudMapa": -78.116423,
            "provinciaMapa": "MORONA-SANTIAGO"
        },
        {
            "identificador": "28",
            "nombre": "AGENCIA TENA",
            "provincia": "NAPO",
            "canton": "TENA",
            "direccion": "AV. 15 DE NOVIEMBRE Y DÍAZ DE PINEDA - COD. POSTAL 150102",
            "telefonos": "(06)2886229 (06)2887987 (06)2887965",
            "latitudMapa": -0.997847,
            "longitudMapa": -77.822778,
            "provinciaMapa": "NAPO"
        },
        {
            "identificador": "15250",
            "nombre": "AGENCIA EL COCA",
            "provincia": "ORELLANA",
            "canton": "ORELLANA",
            "direccion": "AV. 9 DE OCTUBRE Y PUTUMAYO - COD. POSTAL 220201",
            "telefonos": "(06)2860666 (06)2860822 (06)2860890",
            "latitudMapa": -0.457215,
            "longitudMapa": -76.993357,
            "provinciaMapa": "ORELLANA"
        },
        {
            "identificador": "14650",
            "nombre": "AGENCIA PUYO ",
            "provincia": "PASTAZA",
            "canton": "PASTAZA",
            "direccion": "9 DE OCTUBRE Y CESLAO MARÍN ESQUINA - COD. POSTAL 160103",
            "telefonos": "(03)2885538 (03)2885300 (03)2885756",
            "latitudMapa": -1.486164,
            "longitudMapa": -77.997705,
            "provinciaMapa": "PASTAZA"
        },
        {
            "identificador": "13",
            "nombre": "AGENCIA SALINAS",
            "provincia": "PICHINCHA",
            "canton": "QUITO",
            "direccion": "SALINAS N17-203 Y SANTIAGO, EDIF. ALHAMBRA - COD. POSTAL 170411",
            "telefonos": "(02)2551149 (02)2545141 (02)2908578",
            "latitudMapa": -0.207723,
            "longitudMapa": -78.500748,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "11",
            "nombre": "AGENCIA VALLE DE LOS CHILLOS",
            "provincia": "PICHINCHA",
            "canton": "QUITO",
            "direccion": "AV. LUIS CORDERO 377 Y AV. GENERAL ENRÍQUEZ, LOCAL 1 - LG1 SUBSUELO 2 - COD. POSTAL 171104",
            "telefonos": "(02)2330956 (02)2330437",
            "latitudMapa": -0.323918,
            "longitudMapa": -78.448359,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "38",
            "nombre": "AGENCIA PÁEZ",
            "provincia": "PICHINCHA",
            "canton": "QUITO",
            "direccion": "PÁEZ 655 Y RAMIREZ DÁVALOS - COD. POSTAL 170517",
            "telefonos": "(02)2909333",
            "latitudMapa": -0.202543909696364,
            "longitudMapa": -78.4962147474289,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "5",
            "nombre": "AGENCIA NORTE",
            "provincia": "PICHINCHA",
            "canton": "QUITO",
            "direccion": "AV. GALO PLAZA LASSO N58-162 Y AV. LUIS TUFIÑO - COD. POSTAL 170530",
            "telefonos": "(02)2471282 (02)2476702 (02)2807508",
            "latitudMapa": -0.129518,
            "longitudMapa": -78.480835,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "35",
            "nombre": "AGENCIA QUICENTRO SUR",
            "provincia": "PICHINCHA",
            "canton": "QUITO",
            "direccion": "QUICENTRO SUR AV. MORÁN VALVERDE Y AV. QUITUMBE - COD. POSTAL 170705",
            "telefonos": "(02)3825705 (02)3825710 (02)3825715",
            "latitudMapa": -0.284914,
            "longitudMapa": -78.543062,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "33",
            "nombre": "AGENCIA VALLE DE TUMBACO",
            "provincia": "PICHINCHA",
            "canton": "QUITO",
            "direccion": "OSWALDO GUAYASAMÍN Y ARZOBISPO GONZÁLEZ SUÁREZ – C.C VENTURA MALL LOCALES 22A–22B–23–24-2- COD. POSTAL 170910",
            "telefonos": "(02)2379178/2378579/3540294/3540295",
            "latitudMapa": -0.211594,
            "longitudMapa": -78.415818,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "175",
            "nombre": "VENTANILLA ÚNICA PEDRO VICENTE MALDONADO",
            "provincia": "PICHINCHA",
            "canton": "PEDRO VICENTE MALDONADO",
            "direccion": "AV. PICHINCHA Y MANUEL CORDOVA GALARZA - COD. POSTAL 171202",
            "telefonos": "1700 774 774",
            "latitudMapa": 0.08371,
            "longitudMapa": -79.047902,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "15600",
            "nombre": "VENTANILLA ÚNICA CAYAMBE",
            "provincia": "PICHINCHA",
            "canton": "CAYAMBE",
            "direccion": "TERÁN 702 Y SUCRE FRENTE AL PARQUE CENTRAL, DENTRO DE LAS INSTALACIONES DEL MUNICIPIO - COD. POSTAL 171002",
            "telefonos": "1700 774 774",
            "latitudMapa": 0.041201,
            "longitudMapa": -78.142453,
            "provinciaMapa": "PICHINCHA"
        },
        {
            "identificador": "2",
            "nombre": "DIRECCION PROVINCIAL SANTA ELENA",
            "provincia": "SANTA ELENA",
            "canton": "LA LIBERTAD",
            "direccion": "AV. 9 DE OCTUBRE 451 Y JOSUE ROBLES BODERO - COD. POSTAL 240104",
            "telefonos": "(04)2782800 (04)2786400",
            "latitudMapa": -2.221664,
            "longitudMapa": -80.910079,
            "provinciaMapa": "SANTA ELENA"
        },
        {
            "identificador": "15",
            "nombre": "AGENCIA SANTO DOMINGO",
            "provincia": "SANTO DOMINGO DE LOS TSÁCHILAS",
            "canton": "SANTO DOMINGO",
            "direccion": "AV. QUITO 1486 Y LOS NARANJOS (FRENTE AL IESS) - COD. POSTAL 230102",
            "telefonos": "(02)2743407 (02)2743406",
            "latitudMapa": -0.248513,
            "longitudMapa": -79.156811,
            "provinciaMapa": "SANTO DOMINGO DE LOS TSÁCHILAS"
        },
        {
            "identificador": "31",
            "nombre": "AGENCIA NUEVA LOJA",
            "provincia": "SUCUMBÍOS",
            "canton": "LAGO AGRIO",
            "direccion": "GENERAL ELOY ALFARO 908 Y AV. DEL CHOFER - COD. POSTAL 210205",
            "telefonos": "(06)2832111 (06)2832165",
            "latitudMapa": -0.084331,
            "longitudMapa": -76.887897,
            "provinciaMapa": "SUCUMBÍOS"
        },
        {
            "identificador": "187",
            "nombre": "AGENCIA BAÑOS",
            "provincia": "TUNGURAHUA",
            "canton": "BAÑOS DE AGUA SANTA",
            "direccion": "MONTALVO S/N Y ELOY ALFARO - COD. POSTAL 180301",
            "telefonos": "(03)2741610 (03)2741605",
            "latitudMapa": -1.399687,
            "longitudMapa": -78.421691,
            "provinciaMapa": "TUNGURAHUA"
        },
        {
            "identificador": "14",
            "nombre": "AGENCIA AMBATO SUR",
            "provincia": "TUNGURAHUA",
            "canton": "AMBATO",
            "direccion": "AV. MANUELITA SÁENZ Y FRANCISCO DE GOYA - COD. POSTAL 180107",
            "telefonos": "(03)2413715 (03)2414602 (03)2412797",
            "latitudMapa": -1.224444,
            "longitudMapa": -78.619722,
            "provinciaMapa": "TUNGURAHUA"
        },
        {
            "identificador": "22",
            "nombre": "AGENCIA AMBATO ",
            "provincia": "TUNGURAHUA",
            "canton": "AMBATO",
            "direccion": "BOLÍVAR 841 ENTRE MARTÍNEZ Y LALAMA - COD. POSTAL 180103",
            "telefonos": "(03)2422240",
            "latitudMapa": -1.24049,
            "longitudMapa": -78.628057,
            "provinciaMapa": "TUNGURAHUA"
        },
        {
            "identificador": "3",
            "nombre": "AGENCIA ZAMORA ",
            "provincia": "ZAMORA CHINCHIPE",
            "canton": "ZAMORA",
            "direccion": "AV. DEL MAESTRO Y 24 DE MAYO - COD. POSTAL 190101",
            "telefonos": "(07)2607777",
            "latitudMapa": -4.066186,
            "longitudMapa": -78.955567,
            "provinciaMapa": "ZAMORA-CHINCHIPE"
        },
        {
            "identificador": "202",
            "nombre": "VENTANILLA ÚNICA YANTZAZA",
            "provincia": "ZAMORA CHINCHIPE",
            "canton": "YANZATZA",
            "direccion": "PRIMERO DE MAYO Y ZAMORA ESQUINA - COD. POSTAL 190401",
            "telefonos": "(07)2300027",
            "latitudMapa": -3.831565,
            "longitudMapa": -78.762295,
            "provinciaMapa": "ZAMORA-CHINCHIPE"
        }
    ]
};

