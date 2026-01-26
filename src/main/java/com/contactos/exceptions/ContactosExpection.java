package com.contactos.exceptions;


import com.contactos.enums.ErrorCodeEnum;

public class ContactosExpection extends RuntimeException {
	private static final long serialVersionUID = 1L;
	
	private final ErrorCodeEnum errorCode;
	
	public ContactosExpection (ErrorCodeEnum errorCode, String message) {
		 super(message);
		 this.errorCode = errorCode;
	}
	
	public ErrorCodeEnum getErrorCode() {
        return errorCode;
    }
	

}