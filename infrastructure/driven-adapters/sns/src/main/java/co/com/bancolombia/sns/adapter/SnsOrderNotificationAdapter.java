package co.com.bancolombia.sns.adapter;

import co.com.bancolombia.model.notification.OrderNotificationData;
import co.com.bancolombia.model.notification.gateways.OrderNotificationDataRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sns.SnsAsyncClient;

@Slf4j
@Component
public class SnsOrderNotificationAdapter implements OrderNotificationDataRepository {
    private static final String COUNTRY_CODE = "+57";

    private final SnsAsyncClient client;
    private final String topicArn;
    private final boolean smsEnabled;

    public SnsOrderNotificationAdapter(
            SnsAsyncClient client,
            @Value("${aws.sns.topic-arn}") String topicArn,
            @Value("${aws.sns.sms-enabled:false}") boolean smsEnabled) {
        this.client = client;
        this.topicArn = topicArn;
        this.smsEnabled = smsEnabled;
    }

    @Override
    public Mono<Void> notifyOrderReady(OrderNotificationData orderNotificationData) {
        return Mono.fromFuture(() -> {
                    String phone = toE164(orderNotificationData.getPhoneNumber());
                    String text = "Tu pedido %s está listo. PIN: %s"
                            .formatted(orderNotificationData.getOrderId(), orderNotificationData.getPinNumber());

                    return client.publish(request -> {
                        if (smsEnabled) {
                            request.phoneNumber(phone).message(text);
                        } else {
                            request.topicArn(topicArn).message("[SMS a " + phone + "] " + text);
                        }
                    });
                })
                .doOnSuccess(response -> {
                    assert response != null;
                    log.info("Notificación del pedido {} enviada: {}",
                            orderNotificationData.getOrderId(), response.messageId());
                })
                .doOnError(error -> log.error("No se pudo notificar el pedido {}",
                        orderNotificationData.getOrderId(), error))
                .then();
    }

    private String toE164(String phoneNumber) {
        return phoneNumber.startsWith("+") ? phoneNumber : COUNTRY_CODE + phoneNumber;
    }

}
