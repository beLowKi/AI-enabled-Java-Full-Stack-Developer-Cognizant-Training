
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

## Scopes

Beans have different scopes in which they're created.

| Scope       | Objects Created                           | Works In        |
| ----------- | ----------------------------------------- | --------------- |
| singleton   | One per container                         | Any application |
| prototype   | A new one each time the bean is requested | Any application |
| request     | One per HTTP request                      | Web only        |
| session     | One per user session                      | Web only        |
| application | One per web application                   | Web only        |
| websocket   | One per web socket connection             | Web only        |

## Spring Bean Lifecycle

1. Instantiation
	1. Spring creates the object
	2. Constructor is called, but fields and setters marked @Autowired are still null
2. Dependency Injection
	1. Spring fills fields and calls setters
3. Aware Interfaces (if implemented)
	1. BeanNameAware gives the bean its name
	2. ApplicationContextAware gives it the container
	3. Most app code don't need these 
4. BeanPostProcessor: Before Initialization
	1. Every BeanPostProcessor sees bean
	2. Spring uses one of these to call @PostConstruct methods
5. Initialization
	1. Spring calls afterPropertiesSet() and custom init method
6. BeanPostProcessor: After Initialization
	1. This is usually where Spring wraps a bean in a proxy
	2. e.g., @Transactional
7. Bean Ready for Use
	1. Container hands the finished bean to other beans and to getBean()
	2. Ready to be used by the app
8. Bean Destruction
	1. When container closes, Spring calls @PreDestroy, DisposableBean.destroy(), then any custom destroy methods

## Appendix

| Term                       | Definition                                                                                                                                                                         |
| -------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| IoC (inversion of control) | TBD                                                                                                                                                                                |
| Servlet                    | An object that handles HTTP requests                                                                                                                                               |
| Bean                       | Spring object (idk why they're called Beans)                                                                                                                                       |
| DI (dependency injection)  | Design pattern of outsourcing an object's dependencies such that it's not creating them internally--something else needs to create and pass them as arguments to its construction. |
|                            |                                                                                                                                                                                    |
