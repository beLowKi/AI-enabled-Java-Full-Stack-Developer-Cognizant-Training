
Java 16+ feature that packages the usual class structure: private fields, all-args constructor, getter-setter, overriding equals and hashCode, etc. Reduces "boilerplate" code.

- Getter - Setter
- Immutable => private final fields
- equals and hashCode
- toString
- Implicitly final class

### Allowed

- Static fields and methods
- instance methods
- extra constructors
- Implementing interfaces
- nested and local records

### Not Allowed

- Extra instance fields
- extending another class
- setters (fields are final)
- abstract or non-final records
- shallow immutability only: copy mutable lists

## Compact Constructor

Doesn't have arguments but can add catches like "if X < 0 throw IllegalArgumentException".

~~~java

public record Employee(int id, String name, double salary) {
	public Employee {
		if (salary < 0) {
			throw new IllegalArgumentException("Salary must be at least 0");
		}
	}
}

~~~
