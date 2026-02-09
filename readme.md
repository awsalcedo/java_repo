SRI MOVIL BACKEND
================================

Pasos para desplegar el proyecto:   

-   Descargar y compilar el proyecto SRI MOVIL
-   Deployar el proyecto SRI MOVIL

- 	Ingresar a la carpeta principal del proyecto y ejecutar
		mvn clean install 

 Modulos del proyecto
==================

movil-servicios-api
====================
Módulo que contiene los dto's con su respectivo archivo pom.xml de la configuración del servicio. Mismo que genera un JAR

movil-servicios-internet-ear
====================
Módulo que contiene a la parte de internet con su respectivo archivo pom.xml de la configuración del servicio.

movil-servicios-core
====================
Módulo que contiene la parte core con su respectivo archivo pom.xml de la configuración del servicio. Mismo que genera un artefacto EJB


movil-servicios-internet
====================
Módulo que contiene a la parte de inyernet con su respectivo archivo pom.xml de la configuración del servicio. Mismo que genera un artefacto WAR

movil-servicios-ws
====================
Módulo que contiene a la parte de los servicios rest con su respectivo archivo pom.xml de la configuración del servicio. Mismo que genera un artefacto JAR

Para ejecutar el proyecto.
==========================

Generar 
	mvn clean install


