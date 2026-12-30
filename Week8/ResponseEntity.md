
This is a class provided by Spring that represents the complete HTTP response returned by a REST API:

- Status Code
- Headers
- Body

It accepts a generic for the type of data returned in the body. For example:

```java
ResponseEntity<User>
```

expects the body to contain keys and values matching a User object.