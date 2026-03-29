package productapi.exception;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String,Object> handleStudentNotFound(StudentNotFoundException ex){

        Map<String,Object> error = new HashMap<>();

        error.put("timestamp", new Date());
        error.put("message", ex.getMessage());
        error.put("statusCode", 404);

        return error;
    }

    @ExceptionHandler(InvalidInputException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String,Object> handleInvalidInput(InvalidInputException ex){

        Map<String,Object> error = new HashMap<>();

        error.put("timestamp", new Date());
        error.put("message", ex.getMessage());
        error.put("statusCode", 400);

        return error;
    }
}