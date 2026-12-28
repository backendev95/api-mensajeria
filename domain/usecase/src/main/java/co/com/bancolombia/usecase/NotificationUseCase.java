package co.com.bancolombia.usecase;

import co.com.bancolombia.model.auth.AuthenticatedUser;
import co.com.bancolombia.model.auth.RoleName;
import co.com.bancolombia.model.notification.OrderNotificationData;
import co.com.bancolombia.model.notification.gateways.OrderNotificationDataRepository;
import reactor.core.publisher.Mono;

public record NotificationUseCase(
        OrderNotificationDataRepository repository
) {

    public Mono<Void> notifyClient(OrderNotificationData orderNotificationData, AuthenticatedUser authenticatedUser) {
            return  authenticatedUser.role().equals(RoleName.EMPLOYEE)
                    ? repository.notifyOrderReady(orderNotificationData)
                    : Mono.empty();
    }
}
