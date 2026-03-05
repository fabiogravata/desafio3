package com.fabiooliveira.desafiocap3.dto;

import java.time.Instant;

public class CustomError {

    public CustomError(Instant timestamp, Integer status, String error, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.path = path;
    }

    private Instant timestamp;
    private Integer status;
    private String error;
    private String path;

    public String getError() {
        return error;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public String getPath() {
        return path;
    }


}



