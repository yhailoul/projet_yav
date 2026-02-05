package fr.eni.projetyav.controllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.HashMap;
import java.util.Map;

//@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        Map<String, String> errorResponse = new HashMap<>();
        String message = ex.getMostSpecificCause().getMessage();

        if (message.contains("pseudo")) {
            errorResponse.put("error", "Ce pseudo est déjà utilisé");
        } else if (message.contains("email")) {
            errorResponse.put("error", "Cet email est déjà utilisé");
        } else {
            errorResponse.put("error", "Violation de contrainte d'intégrité");
        }

        return ResponseEntity.badRequest().body(errorResponse);
    }
}
