package ec.gob.sri.movil.core.cache;

/**
 * Created by Victor Valencia on 15/10/2015.
 */

import org.infinispan.commons.api.BasicCacheContainer;
import org.infinispan.configuration.cache.CacheMode;
import org.infinispan.configuration.cache.Configuration;
import org.infinispan.configuration.cache.ConfigurationBuilder;
import org.infinispan.configuration.global.GlobalConfiguration;
import org.infinispan.configuration.global.GlobalConfigurationBuilder;
import org.infinispan.manager.DefaultCacheManager;
import org.infinispan.manager.EmbeddedCacheManager;
import org.infinispan.transaction.LockingMode;
import org.infinispan.transaction.TransactionMode;
import org.infinispan.transaction.lookup.GenericTransactionManagerLookup;
import org.infinispan.util.concurrent.IsolationLevel;

import javax.enterprise.context.ApplicationScoped;
import java.util.concurrent.TimeUnit;


@ApplicationScoped
public class CacheContainerProvider {

    private EmbeddedCacheManager manager;

    public BasicCacheContainer movilCacheManager() {

        if (manager == null) {

            GlobalConfiguration globalConfiguration = new GlobalConfigurationBuilder()
                    .nonClusteredDefault()
                    .globalJmxStatistics().enable()
                    .allowDuplicateDomains(true).build();

            manager = new DefaultCacheManager(globalConfiguration);

            Configuration configurationTurnos = new ConfigurationBuilder()
                    .jmxStatistics().enable() //Enable JMX statistics
                    .clustering().cacheMode(CacheMode.LOCAL) //Set Cache mode to LOCAL - Data is not replicated.
                    .transaction().transactionMode(TransactionMode.TRANSACTIONAL).autoCommit(false) //Enable Transactional mode with autocommit false
                    .lockingMode(LockingMode.OPTIMISTIC).transactionManagerLookup(new GenericTransactionManagerLookup()) //uses GenericTransactionManagerLookup - This is a lookup class that locate transaction managers in the most  popular Java EE application servers. If no transaction manager can be found, it defaults on the dummy transaction manager.
                    .locking().isolationLevel(IsolationLevel.REPEATABLE_READ)
                    .build();
            manager.defineConfiguration("cacheCoutas",configurationTurnos);

            Configuration configurationAgenciasServicios = new ConfigurationBuilder()
                    .jmxStatistics().enable() //Enable JMX statistics
                    .clustering().cacheMode(CacheMode.LOCAL) //Set Cache mode to LOCAL - Data is not replicated.
                    .transaction().transactionMode(TransactionMode.TRANSACTIONAL).autoCommit(false) //Enable Transactional mode with autocommit false
                    .lockingMode(LockingMode.OPTIMISTIC).transactionManagerLookup(new GenericTransactionManagerLookup()) //uses GenericTransactionManagerLookup - This is a lookup class that locate transaction managers in the most  popular Java EE application servers. If no transaction manager can be found, it defaults on the dummy transaction manager.
                    .locking().isolationLevel(IsolationLevel.REPEATABLE_READ)
                    .build();
            manager.defineConfiguration("cacheAgenciasServicios",configurationAgenciasServicios);

            Configuration configurationParametros = new ConfigurationBuilder()
                    .jmxStatistics().enable() //Enable JMX statistics
                    .clustering().cacheMode(CacheMode.LOCAL) //Set Cache mode to LOCAL - Data is not replicated.
                    .transaction().transactionMode(TransactionMode.TRANSACTIONAL).autoCommit(false) //Enable Transactional mode with autocommit false
                    .lockingMode(LockingMode.OPTIMISTIC).transactionManagerLookup(new GenericTransactionManagerLookup()) //uses GenericTransactionManagerLookup - This is a lookup class that locate transaction managers in the most  popular Java EE application servers. If no transaction manager can be found, it defaults on the dummy transaction manager.
                    .locking().isolationLevel(IsolationLevel.REPEATABLE_READ)
                    .build();
            manager.defineConfiguration("cacheParametros",configurationParametros);

            Configuration configurationRolesUsuarios = new ConfigurationBuilder()
                    .jmxStatistics().enable() //Enable JMX statistics
                    .clustering().cacheMode(CacheMode.LOCAL) //Set Cache mode to LOCAL - Data is not replicated.
                    .transaction().transactionMode(TransactionMode.TRANSACTIONAL).autoCommit(false) //Enable Transactional mode with autocommit false
                    .lockingMode(LockingMode.OPTIMISTIC).transactionManagerLookup(new GenericTransactionManagerLookup()) //uses GenericTransactionManagerLookup - This is a lookup class that locate transaction managers in the most  popular Java EE application servers. If no transaction manager can be found, it defaults on the dummy transaction manager.
                    .expiration().lifespan(2, TimeUnit.HOURS)
                    .locking().isolationLevel(IsolationLevel.REPEATABLE_READ)
                    .build();
            manager.defineConfiguration("cacheRolesUsuarios",configurationRolesUsuarios);
        }

        return manager;
    }
}
