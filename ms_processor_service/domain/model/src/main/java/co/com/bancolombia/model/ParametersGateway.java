package co.com.bancolombia.model;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface ParametersGateway {

    Flux<String> retrieveProcessParametersKeys(String keyRegExp, int limit);

    Mono<Parameter> retrieveProcessParameter(String key);

    Mono<Void> loadProcessParameters(List<Parameter> parameters);
}
