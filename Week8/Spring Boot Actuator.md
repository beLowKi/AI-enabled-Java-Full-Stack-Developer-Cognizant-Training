
This is a module of Spring Boot that helps devs monitor, manage, and understand the internal health and performance of a running Spring Boot application. For example:

- Is the app running?
- Is the database connected?
- How many API requests are being processed?
- How much memory is being used?
- How long is the app taking to respond?

This information is exposed through HTTP endpoints and sometimes JMX such as:

GET
http://localhost:8080/actuator/health

This modules requires the starter "spring-boot-starter-actuator", and it can be configured in "application.properties" to add more endpoints than "health".