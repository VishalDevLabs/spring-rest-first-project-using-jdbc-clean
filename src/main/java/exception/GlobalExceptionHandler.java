package exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler{
	@ExceptionHandler
public	ResponseEntity<EmployeeErrorResponse> globalExceptionHandle(Exception exc){
		
		EmployeeErrorResponse empErrorRes=new EmployeeErrorResponse();
		empErrorRes.setDate(new Date());
		empErrorRes.setErrorClass(exc.getClass().toString());
		empErrorRes.setErrorMessage(exc.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(empErrorRes);
		
	}

}
