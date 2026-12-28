package co.com.bancolombia.model.auth;

import lombok.Builder;

import java.math.BigInteger;

@Builder(toBuilder = true)
public record AuthenticatedUser(BigInteger id, String email, String role) {
}
