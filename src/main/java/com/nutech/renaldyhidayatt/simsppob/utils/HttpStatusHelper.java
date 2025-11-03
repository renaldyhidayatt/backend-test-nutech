package com.nutech.renaldyhidayatt.simsppob.utils;

import org.springframework.http.HttpStatus;

public class HttpStatusHelper {
    public static HttpStatus resolve(Integer statusCode) {
        switch (statusCode) {
            case 0:
                return HttpStatus.OK;
            case 102:
                return HttpStatus.BAD_REQUEST;
            case 103:
            case 108:
                return HttpStatus.UNAUTHORIZED;
            case 404:
                return HttpStatus.NOT_FOUND;
            case 409:
                return HttpStatus.CONFLICT;
            case 500:
            default:
                return HttpStatus.INTERNAL_SERVER_ERROR;
        }
    }
}