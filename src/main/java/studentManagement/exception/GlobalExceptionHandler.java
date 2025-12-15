package studentManagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{

	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<String>studentNotFoundException(StudentNotFoundException exception){
		String message=exception.getMessage();
		return new ResponseEntity<String>(message,HttpStatus.NOT_FOUND);
	}

}
