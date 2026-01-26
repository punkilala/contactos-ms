package com.contactos.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.contactos.enums.*;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlogalExceptionHandler {
		// ===== ERRORES VALIDACION =====
	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ErrorResponse> handleValidation(
	            MethodArgumentNotValidException ex,
	            HttpServletRequest request) {

	        String message = ex.getBindingResult()
	                .getFieldErrors()
	                .stream()
	                .map(err -> err.getField() + ": " + err.getDefaultMessage())
	                .findFirst()
	                .orElse("Error de validación");

	        ErrorResponse error = new ErrorResponse(
	                ErrorCodeEnum.VALIDACION_INPUT.getHttpStatus().value(),
	                ErrorCodeEnum.VALIDACION_INPUT.getCode(),
	                message,
	                request.getRequestURI(),
	                LocalDateTime.now()
	        );

	        log.warn("Error validación input path={} msg={}", request.getRequestURI(), message);

	        return ResponseEntity
	                .status(ErrorCodeEnum.VALIDACION_INPUT.getHttpStatus())
	                .body(error);
	 }
	 
	 // ===== ERRORES CONTROLADOS =====
	@ExceptionHandler(ContactosExpection.class)
    public ResponseEntity<ErrorResponse> handleBusiness(
            ContactosExpection ex,
            HttpServletRequest request){


        ErrorCodeEnum errorCode = ex.getErrorCode();

        ErrorResponse error = new ErrorResponse(
                errorCode.getHttpStatus().value(),
                errorCode.getCode(),
                ex.getMessage(),
                request.getRequestURI(),
                LocalDateTime.now()
        );
        
        //////////////////////////////
        //dejar error en cabeceras///
        ////////////////////////////
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Error-Code", errorCode.getCode());
        headers.add("X-Error-Message", ex.getMessage());


        log.warn(
                "Error negocio code={} path={} msg={}",
                errorCode.getCode(),
                request.getRequestURI(),
                ex.getMessage()
        );
        
        //enviar respuesta de error con encabezados http
        return ResponseEntity.status(errorCode.getHttpStatus()).headers(headers).body(error);

    }
	
	// ===== ERROR GENÉRICO =====
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(
        Exception ex,
        HttpServletRequest request){

        //Log solo aqui

        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                ErrorCodeEnum.ERROR_INTERNO.getCode(),
                "error interno del servicio",
                request.getRequestURI(),
                LocalDateTime.now()
        );

        log.error("Error procesando alumno", ex);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

}
