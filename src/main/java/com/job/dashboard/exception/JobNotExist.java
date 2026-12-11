package com.job.dashboard.exception;

public class JobNotExist extends RuntimeException{
    public JobNotExist(String msg){
        super(msg);
    }
}
