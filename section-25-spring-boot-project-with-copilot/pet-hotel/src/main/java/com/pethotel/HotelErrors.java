package com.pethotel;

import java.sql.SQLException;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HotelErrors {
    @ExceptionHandler({
        RoomNotFoundException.class,
        UserNotFoundException.class,
        BookingNotFoundException.class
    })
    public ProblemDetail notFound(RuntimeException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler({
        OverlappingBookingException.class,
        EmailAlreadyUsedException.class
    })
    public ProblemDetail conflict(RuntimeException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail databaseConflict(DataIntegrityViolationException ex) {
        for (Throwable cause = ex; cause != null; cause = cause.getCause()) {
            if (cause instanceof SQLException sql
                && "23P01".equals(sql.getSQLState())
                && sql.getMessage() != null
                && sql.getMessage().contains("booking_no_overlap")) {
                return conflict(new OverlappingBookingException());
            }
        }
        throw ex;
    }

    @ExceptionHandler({
        SpeciesMismatchException.class,
        PastCheckInException.class,
        InvalidStayException.class
    })
    public ProblemDetail invalidStay(RuntimeException ex) {
        return ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST, ex.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail invalidFields(MethodArgumentNotValidException ex) {
        List<String> fields = ex.getBindingResult().getFieldErrors().stream()
            .map(error -> error.getField())
            .distinct()
            .sorted()
            .toList();
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST, "Invalid fields"
        );
        problem.setProperty("fields", fields);
        return problem;
    }
}
