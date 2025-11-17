package com.progfilthi.filthitask.globalExceptionHandler;

public class ResourceNotFound extends RuntimeException {
    public ResourceNotFound(String message) {
        super(message);
    }
}
