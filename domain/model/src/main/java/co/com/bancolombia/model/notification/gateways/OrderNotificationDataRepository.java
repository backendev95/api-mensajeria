package co.com.bancolombia.model.notification.gateways;

import co.com.bancolombia.model.notification.OrderNotificationData;
import reactor.core.publisher.Mono;

public interface OrderNotificationDataRepository {
    Mono<Void> notifyOrderReady(OrderNotificationData orderNotificationData);
}
