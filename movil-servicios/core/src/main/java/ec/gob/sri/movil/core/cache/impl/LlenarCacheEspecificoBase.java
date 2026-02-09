package ec.gob.sri.movil.core.cache.impl;

import ec.gob.sri.movil.core.cache.CacheContainerProvider;

import javax.annotation.Resource;
import javax.enterprise.context.spi.CreationalContext;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.inject.Inject;
import javax.transaction.UserTransaction;

/**
 * Created by vovm010815 on 20/10/2015.
 */
public class LlenarCacheEspecificoBase {

    @Inject
    protected BeanManager beanManager;

    @Resource
    protected UserTransaction userTransaction;

    protected CacheContainerProvider proveedor;


    @SuppressWarnings("unchecked")
    protected <T> T getContextualInstance(final BeanManager manager, final Class<T> type) {
        T result = null;
        Bean<T> bean = (Bean<T>) manager.resolve(manager.getBeans(type));
        if (bean != null) {
            CreationalContext<T> context = manager.createCreationalContext(bean);
            if (context != null) {
                result = (T) manager.getReference(bean, type, context);
            }
        }
        return result;
    }

}
