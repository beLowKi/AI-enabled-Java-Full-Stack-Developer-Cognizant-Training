
This is a popular framework for backend development in Java. It's an abstraction layer on top of the Servlet framework--handling dependency injection, loose coupling, and boilerplate code. It consists of several smaller modules:

- Spring Data
- Spring Web
- Spring Test
- and so on...

## Architecture

The Spring Container consists of these:

- DispatcherServlet (hidden from developer)
	- Single point of contact for outside communications
	- After intercepting request, sends it to the @Controller
- Controller
	- Handling the HTTP request
- Service
	- Contains business logic which utilizes Repositories
- Repository
	- Communicates with database

It creates Beans and manages their lifecycle as well.

## Appendix

| Term                       | Definition                                                                                                                                                                         |
| -------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| IoC (inversion of control) | An implementation of DI: instead of the app code being in charge of creating and managing objects, the Spring Container does all that through Beans.                               |
| [[Servlet]]                | An object that handles HTTP requests                                                                                                                                               |
| [[Bean]]                   | Spring object (idk why they're called Beans)                                                                                                                                       |
| DI (dependency injection)  | Design pattern of outsourcing an object's dependencies such that it's not creating them internally--something else needs to create and pass them as arguments to its construction. |
