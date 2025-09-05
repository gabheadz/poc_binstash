package co.com.bancolombia.api;

import co.com.bancolombia.model.Parameter;
import co.com.bancolombia.usecase.ParametersUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private  final ParametersUseCase useCase;

    public Mono<ServerResponse> getKeys(ServerRequest serverRequest) {
        String pattern = serverRequest.queryParam("pattern").orElse("*");
        return ServerResponse.ok().body(useCase.scanAllKeysInCache(pattern), Parameter.class);
    }

    public Mono<ServerResponse> getValue(ServerRequest serverRequest) {
        String key = serverRequest.queryParam("key").orElse("_");
        return useCase.getParameterFromCache(key)
                .defaultIfEmpty(new Parameter("_", "_"))
                .flatMap(parameter ->  ServerResponse.ok().bodyValue(parameter));
    }

    public Mono<ServerResponse> loadCache(ServerRequest serverRequest) {
        int q = Integer.parseInt(serverRequest.queryParam("num").orElse("10000"));
        return useCase.loadParametersInCache(q)
                .then(ServerResponse.ok().bodyValue(""));
    }
}
