package ec.gob.sri.movil.core;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Created by Victor Valencia on 30/09/2015.
**/
 @Retention(RetentionPolicy.RUNTIME)
 @Target({ElementType.FIELD, ElementType.METHOD, ElementType.TYPE})
public @interface RestClientConf {

    String serverUrl();
    String usuario() default "[nobody]";
    String clave()   default "[blank]";
}
