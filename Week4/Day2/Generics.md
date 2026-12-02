
These allow classes/types to be parameters when defining classes are instantiating objects. For example:

~~~java
List<String> strList = new ArrayList<>();
~~~

creates a List that expects all its elements to match the String type. The \<\> and the "String" inside is a generic. That class is remembered by the list such that this code wouldn't compile:

~~~java
strList.add(123);
~~~

