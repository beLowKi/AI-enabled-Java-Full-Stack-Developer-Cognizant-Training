
Binds variables to a subclass after type checking with "instanceof" (Java 16+).

~~~java
// Object is bound to String 's' variable
if (obj instanceof String s) {
	return s.length();
	
// Instead bound to Integer 'i'
} else if (obj instanceof Integer i) {
	return i * 2;
}


// Previously - Java 8
if (obj instanceof String) {
	String s = (String) obj  // explicit cast required
}
~~~

