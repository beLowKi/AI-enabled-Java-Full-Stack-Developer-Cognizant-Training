
These are the objects managed by the Spring Container. Each one has its own [lifeycle](#Bean Lifecyle), and they can be of different [scopes](#Scopes). Spring IoC (inversion of control) means these objects are never created by developer code through the "new" operator.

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

## Bean Lifecycle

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
