package com.pm.patientservice.exception;

import org.apache.logging.log4j.message.Message;

public class EmailExistException extends RuntimeException{
    public EmailExistException(String message){
        super(message);
    }
}
