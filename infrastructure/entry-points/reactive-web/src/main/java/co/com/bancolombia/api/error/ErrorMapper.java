package co.com.bancolombia.api.error;

import co.com.bancolombia.model.enums.ExceptionCodeEnum;
import co.com.bancolombia.model.exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

public final class ErrorMapper {
    private ErrorMapper() {}

    public static Mono<ServerResponse> toResponse(BusinessException exception) {
        return ServerResponse.status(toHttpStatus(exception.getCode()))
                .bodyValue(ErrorResponse.of(exception));
    }

    public static HttpStatus toHttpStatus(ExceptionCodeEnum code) {
        return switch (code) {

            case GENERAL_FIELD_REQUIRED,
                 GENERAL_INVALID_FIELD_VALUE,
                 GENERAL_INVALID_REQUEST -> HttpStatus.BAD_REQUEST;

            case AUTH_TOKEN_MISSING_INVALID_OR_EXPIRED ->
                    HttpStatus.UNAUTHORIZED;

            case AUTH_USER_NOT_AUTHORIZED -> HttpStatus.FORBIDDEN;

            case GENERAL_UNEXPECTED_ERROR ->
                    HttpStatus.INTERNAL_SERVER_ERROR;

        };
    }
}
