package co.com.bancolombia.binstash;

import co.com.bancolombia.binstash.model.api.ObjectCache;
import co.com.bancolombia.model.Parameter;
import co.com.bancolombia.model.ParametersGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class RedisParametersGatewayImpl implements ParametersGateway {

    private final ObjectCache<Parameter> objectCache;

    @Override
    public Flux<String> retrieveProcessParametersKeys(String keyRegExp, int limit) {
        return objectCache.keys(keyRegExp, limit);
    }

    @Override
    public Mono<Parameter> retrieveProcessParameter(String key) {
        return objectCache.get(key, Parameter.class);
    }

    @Override
    public Mono<Void> loadProcessParameters(List<Parameter> parameters) {
        return Flux.fromIterable(parameters)
                .flatMap(param -> objectCache.save(param.getName(), param))
                .then();
    }
}
