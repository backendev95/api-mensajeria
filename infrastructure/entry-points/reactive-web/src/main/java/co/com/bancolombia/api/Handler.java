package co.com.bancolombia.api;

import co.com.bancolombia.api.security.AuthenticatedUserResolver;
import co.com.bancolombia.model.notification.OrderNotificationData;
import co.com.bancolombia.usecase.NotificationUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private final NotificationUseCase notificationUseCase;

    public Mono<ServerResponse> sendMessageToClient(ServerRequest request) {
        return AuthenticatedUserResolver.from(request)
                .zipWith(request.bodyToMono(OrderNotificationData.class))
                .flatMap(tuple -> notificationUseCase
                        .notifyClient(
                                tuple.getT2(),
                                tuple.getT1()))
                .then(ServerResponse.ok().build());
    }


}
