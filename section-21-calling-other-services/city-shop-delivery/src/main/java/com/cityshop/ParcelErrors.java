package com.cityshop;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

@RestControllerAdvice
public class ParcelErrors {
    @ExceptionHandler(ResourceAccessException.class)
    ProblemDetail timeout() {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.GATEWAY_TIMEOUT,
                "The parcel service took too long. Please try again.");
    }

    @ExceptionHandler(HttpServerErrorException.class)
    ProblemDetail serverError() {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_GATEWAY,
                "The parcel service is unavailable. Please try again.");
    }

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    ProblemDetail notFound() {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                "We do not deliver to this pin.");
    }
}
