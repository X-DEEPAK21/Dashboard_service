package com.job.dashboard.exception;

public class MaxApplicantReached extends RuntimeException{
    public MaxApplicantReached(String msg){
        super(msg);
    }
}
