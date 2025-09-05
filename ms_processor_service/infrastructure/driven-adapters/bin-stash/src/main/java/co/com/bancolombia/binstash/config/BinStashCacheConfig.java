package co.com.bancolombia.binstash.config;


import co.com.bancolombia.binstash.CentralizedCacheFactory;
import co.com.bancolombia.binstash.RedisParametersGatewayImpl;
import co.com.bancolombia.binstash.model.api.ObjectCache;
import co.com.bancolombia.model.Parameter;
import co.com.bancolombia.model.ParametersGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BinStashCacheConfig {

    @Bean
    public ObjectCache<Parameter> objectCache(CentralizedCacheFactory centralizedCacheFactory) {
        return centralizedCacheFactory.newObjectCache();
    }

    @Bean
    public ParametersGateway parametersGateway(ObjectCache<Parameter> objectCache) {
        return new RedisParametersGatewayImpl(objectCache);
    }

}