package therooster.avisutilisateur.controller;


import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import therooster.avisutilisateur.exception.TokenNotFoundException;

import java.util.Map;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Slf4j
@RestControllerAdvice
public class ApplicationControllerAdvise {


    @ExceptionHandler(value = {BadCredentialsException.class})
    @ResponseStatus(UNAUTHORIZED)
    public ResponseEntity<ProblemDetail> badCredentialsExceptionHandler(final BadCredentialsException e) {
        // var errorMap = Map.of("erreur", "description");
        ApplicationControllerAdvise.log.error(e.getMessage());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(UNAUTHORIZED, "identifiant invalide");
        problemDetail.setProperty("erreur", "nous n'avons pas pu vous identifier");
        return ResponseEntity.status(UNAUTHORIZED).body(problemDetail);
    }

    @ExceptionHandler(value = {SignatureException.class})
    @ResponseStatus(UNAUTHORIZED)
    public ResponseEntity<ProblemDetail> signatureException(SignatureException e) {
        // var errorMap = Map.of("erreur", "description");
        ApplicationControllerAdvise.log.error(e.getMessage(), e);
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(UNAUTHORIZED, "votre token est invalide");
        problemDetail.setProperty("token", "mauvaise signature");
        return ResponseEntity.status(UNAUTHORIZED).body(problemDetail);
    }

    @ExceptionHandler(value = {TokenNotFoundException.class})
    @ResponseStatus(UNAUTHORIZED)
    public ResponseEntity<ProblemDetail> tokenNotFound(TokenNotFoundException e) {
        // var errorMap = Map.of("erreur", "description");
        //ApplicationControllerAdvise.log.error(e.getMessage(), e);
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(UNAUTHORIZED, "xxx token not found");
        // problemDetail.setProperty("token", "mauvaise signature");
        return ResponseEntity.status(UNAUTHORIZED).body(problemDetail);
    }

    @ExceptionHandler(value = {Exception.class})
    @ResponseStatus(UNAUTHORIZED)
    public ResponseEntity<Map<String, String>> exceptionHndlaer(Exception e) {
        var errorMap = Map.of("erreur", e.getMessage());
        return ResponseEntity.status(UNAUTHORIZED).body(errorMap);
    }


    @ExceptionHandler(value = {MalformedJwtException.class})
    @ResponseStatus(UNAUTHORIZED)
    public ResponseEntity<ProblemDetail> jsonMalformedJwtException(MalformedJwtException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(UNAUTHORIZED, "xxx token mal formed");
        return ResponseEntity.status(UNAUTHORIZED).body(problemDetail);
    }


    @ExceptionHandler(value = {EntityNotFoundException.class})
    @ResponseStatus(NOT_FOUND)
    public ResponseEntity<?> entityNotFound(EntityNotFoundException e) {
        var errorMap = Map.of("error", e.getMessage());
        return ResponseEntity.status(NOT_FOUND).body(errorMap);
    }


}
