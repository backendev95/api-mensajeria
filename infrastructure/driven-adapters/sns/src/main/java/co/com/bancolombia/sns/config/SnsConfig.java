package co.com.bancolombia.sns.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsAsyncClient;

import java.net.URI;

@Configuration
public class SnsConfig {
    @Bean
    public SnsAsyncClient snsClient(
            @Value("${aws.region}") String region,
            @Value("${aws.sns.endpoint}") String endpoint) {
        return SnsAsyncClient.builder()
                .region(Region.of(region))
                .endpointOverride(URI.create(endpoint))
                .build();
    }
}
