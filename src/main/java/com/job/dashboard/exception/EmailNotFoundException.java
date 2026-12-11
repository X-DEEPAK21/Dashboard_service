package com.job.dashboard.exception;

public class EmailNotFoundException extends  RuntimeException{
    public EmailNotFoundException(String msg){
        super(msg);
    }
}
