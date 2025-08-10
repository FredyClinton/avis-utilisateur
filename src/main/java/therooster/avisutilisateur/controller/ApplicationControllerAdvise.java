package therooster.avisutilisateur.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Slf4j
@RestControllerAdvice
public class ApplicationControllerAdvise {

    @ExceptionHandler(value = {Exception.class})
    @ResponseStatus(UNAUTHORIZED)
    public ResponseEntity<Map<String, String>> exceptionHndlaer() {
        var errorMap = Map.of("erreur", "description");
        return ResponseEntity.status(UNAUTHORIZED).body(errorMap);
    }

    @ExceptionHandler(value = {BadCredentialsException.class})
    @ResponseStatus(UNAUTHORIZED)
    public ResponseEntity<ProblemDetail> badCredentialsExceptionHandler(BadCredentialsException e) {
        // var errorMap = Map.of("erreur", "description");
        log.error(e.getMessage(), e);
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(UNAUTHORIZED, "identifiant invalide");
        problemDetail.setProperty("erreur", "nous n'avons pas pu vous identifier");
        return ResponseEntity.status(UNAUTHORIZED).body(problemDetail);
    }

    ;
}
