package pe.edu.upn.biomant.exception;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 public record ApiError(LocalDateTime timestamp,int status,String error,String message,Map<String,String> fields){}
 @ExceptionHandler(ResourceNotFoundException.class) ResponseEntity<ApiError> notFound(ResourceNotFoundException e){return make(HttpStatus.NOT_FOUND,e.getMessage(),Map.of());}
 @ExceptionHandler(ConflictException.class) ResponseEntity<ApiError> conflict(ConflictException e){return make(HttpStatus.CONFLICT,e.getMessage(),Map.of());}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ApiError> invalid(MethodArgumentNotValidException e){
  Map<String,String> f=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(x->f.put(x.getField(),x.getDefaultMessage()));
  return make(HttpStatus.BAD_REQUEST,"Revise los datos enviados.",f);
 }
 @ExceptionHandler(HttpMessageNotReadableException.class) ResponseEntity<ApiError> unreadable(HttpMessageNotReadableException e){return make(HttpStatus.BAD_REQUEST,"El formato o alguno de los valores enviados no es válido.",Map.of());}
 @ExceptionHandler(Exception.class) ResponseEntity<ApiError> unexpected(Exception e){return make(HttpStatus.INTERNAL_SERVER_ERROR,"Ocurrió un error interno al procesar la solicitud.",Map.of());}
 private ResponseEntity<ApiError> make(HttpStatus s,String m,Map<String,String> f){return ResponseEntity.status(s).body(new ApiError(LocalDateTime.now(),s.value(),s.getReasonPhrase(),m,f));}
}
