package co.com.bancolombia.model.notification;
import lombok.*;

import java.math.BigInteger;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class OrderNotificationData {
    private BigInteger orderId;
    private String phoneNumber;
    private String pinNumber;
}
