
Any class can extend a non-final class, but the "sealed" keyword lets a class or interface specify who can extend/implement it.

~~~java
// Can only be implemented by Circle, Rectangle, and Polygon
public sealed interface Shape permits Circle, Rectangle, Polygon {...};

// Unseals this class so it can be extended
public non-sealed abstract class Polygon implements Shape {...};

// Extends unsealed Polygon
public class Triangle extends Polygon {...};
~~~