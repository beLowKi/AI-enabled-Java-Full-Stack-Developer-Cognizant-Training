
A Java-based framework built on top of the Spring Framework that simplifies the development of **standalone**, **production-ready** Spring applications with **minimal configuration** through:

- Auto-configuration
	- Less fussing with XML files
- Embedded servers
	- Think a web server; before, you'd have to setup Servlet manually
- Starter dependencies
	- A lot of dependencies are added automatically

## Spring MVC

Stands for Spring Model View Controller. It's a design pattern of splitting a web app into the 3 aforementioned components.

- Model: handles business logic and database communications
- View: User interface for data input and output
- Controller: Parses incoming requests and routes them to the correct business logic to process them


![[spring-mvc.png]]

Spring handles the Dispatcher Servlet and Handler Mapping automatically--allowing developers to focus on the unique business logic in Controllers, View Resolvers, and Views.

