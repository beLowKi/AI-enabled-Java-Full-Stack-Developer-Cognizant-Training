
One central place in a Spring app which catches errors from all controllers and turns them into proper responses. It is, like everything else in Spring, done through annotations.

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleNotFound( ResourceNotFoundException ex ) {
		...
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
			.body(ex.getMessage())
	}
	
}
```

This will intercept all 404 exceptions and return the given response.