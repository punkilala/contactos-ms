package com.contactos.enums;

import org.springframework.http.HttpStatus;

public enum ErrorCodeEnum {
    CONTACTO_NO_ENCONTRADO("01", HttpStatus.NOT_FOUND),
    VALOR_DUPLICADO("02", HttpStatus.CONFLICT),
    VALIDACION_INPUT("VAL-KO", HttpStatus.BAD_REQUEST),
    ERROR_INTERNO("GEN-500", HttpStatus.INTERNAL_SERVER_ERROR);

    private final String code;
    private final HttpStatus status;

    ErrorCodeEnum(String code, HttpStatus httpStatus) {
        this.code = code;
        this.status = httpStatus;
    }

    public String getCode() {
        return code;
    }
    public HttpStatus getHttpStatus(){
        return status;
    }
}
