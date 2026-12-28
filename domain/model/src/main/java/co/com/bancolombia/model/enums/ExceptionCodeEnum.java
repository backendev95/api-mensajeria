package co.com.bancolombia.model.enums;

import lombok.Getter;

@Getter
public enum ExceptionCodeEnum {

    AUTH_TOKEN_MISSING_INVALID_OR_EXPIRED("Token ausente, inválido o expirado."),
    AUTH_USER_NOT_AUTHORIZED("No tiene permisos para realizar esta acción."),


    GENERAL_INVALID_FIELD_VALUE("El '%s' es inválido."),
    GENERAL_FIELD_REQUIRED("El campo es obligatorio."),
    GENERAL_INVALID_REQUEST("La petición no es válida."),
    GENERAL_UNEXPECTED_ERROR("Ocurrió un error inesperado.");


    private final String code;
    private final String description;


    ExceptionCodeEnum(String description) {
        this.code = this.name();
        this.description = description;
    }

    public String formatMessage(Object... args) {
        return args == null || args.length == 0
                ? description
                : String.format(description, args);
    }

}
