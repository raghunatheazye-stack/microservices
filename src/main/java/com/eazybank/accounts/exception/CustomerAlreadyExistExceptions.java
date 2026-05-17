package com.eazybank.accounts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CustomerAlreadyExistExceptions extends RuntimeException {

    public CustomerAlreadyExistExceptions(String message) {
        super(message); // invoke the constructor of RuntimeException class to set the error message
    }

}
