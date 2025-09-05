package co.com.bancolombia.usecase;

import co.com.bancolombia.model.Parameter;
import co.com.bancolombia.model.ParametersGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ParametersUseCase {

    final ParametersGateway parametersGateway;

    public Flux<String> scanAllKeysInCache(String keyRegExp) {
        return parametersGateway.retrieveProcessParametersKeys(keyRegExp, -1);
    }

    public Mono<Parameter> getParameterFromCache(String key) {
        return parametersGateway.retrieveProcessParameter(key);
    }

    public Mono<Void> loadParametersInCache(int size) {
        return Flux.range(0, size)
            .map(i -> {
                String uuid = java.util.UUID.randomUUID().toString();
                return new Parameter(uuid, "value:" + i);
            })
            .buffer(100)
            .flatMap(parametersGateway::loadProcessParameters)
            .then();
    }
}
