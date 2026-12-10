package tn.esprit.autoloc.web.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Erreur 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> erreurs = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                erreurs.put(
                        error.getField(),
                        error.getDefaultMessage()
                )
        );

        return ResponseEntity.badRequest().body(erreurs);
    }

    // Erreur 404
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleNotFound(
            EntityNotFoundException ex) {

        return ResponseEntity.status(404).body(ex.getMessage());
    }

    // Erreur 409
    @ExceptionHandler(DuplicateImmatriculationException.class)
    public ResponseEntity<String> handleDuplicate(
            DuplicateImmatriculationException ex) {

        return ResponseEntity.status(409).body(ex.getMessage());
    }
}