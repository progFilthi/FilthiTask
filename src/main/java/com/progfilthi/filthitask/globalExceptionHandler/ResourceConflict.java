package com.progfilthi.filthitask.globalExceptionHandler;

public class ResourceConflict extends RuntimeException {
    public ResourceConflict(String message) {
        super(message);
    }
}
